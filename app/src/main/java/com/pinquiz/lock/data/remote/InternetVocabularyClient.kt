package com.pinquiz.lock.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * Lấy dữ liệu bổ sung từ Internet:
 * - Phiên âm IPA chuẩn từ Free Dictionary API (dictionaryapi.dev)
 * - Từ đồng nghĩa / gần nghĩa từ Datamuse API (api.datamuse.com) để tạo đáp án nhiễu khó hơn
 */
class InternetVocabularyClient {

    suspend fun fetchPhonetic(englishWord: String): String? = withContext(Dispatchers.IO) {
        runCatching {
            val encoded = URLEncoder.encode(englishWord.trim().lowercase(), "UTF-8")
            val json = httpGet("https://api.dictionaryapi.dev/api/v2/entries/en/$encoded")
            val root = JSONArray(json)
            if (root.length() == 0) return@runCatching null

            val firstEntry = root.getJSONObject(0)
            val direct = firstEntry.optString("phonetic")
            if (direct.isNotBlank()) return@runCatching direct

            val phonetics = firstEntry.optJSONArray("phonetics") ?: return@runCatching null
            for (i in 0 until phonetics.length()) {
                val text = phonetics.getJSONObject(i).optString("text")
                if (text.isNotBlank()) return@runCatching text
            }
            null
        }.getOrNull()
    }

    suspend fun fetchSimilarWords(englishWord: String, maxCount: Int = 3): List<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                val encoded = URLEncoder.encode(englishWord.trim().lowercase(), "UTF-8")
                val json = httpGet("https://api.datamuse.com/words?ml=$encoded&max=${maxCount + 4}")
                val array = JSONArray(json)
                val out = mutableListOf<String>()
                for (i in 0 until array.length()) {
                    val word = array.getJSONObject(i).optString("word")
                    if (word.isNotBlank() && !word.equals(englishWord, ignoreCase = true) && !word.contains(" ")) {
                        out.add(word)
                    }
                    if (out.size >= maxCount) break
                }
                out
            }.getOrDefault(emptyList())
        }

    private fun httpGet(urlString: String): String {
        val connection = (URL(urlString).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 4500
            readTimeout = 4500
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = connection.responseCode
            if (code !in 200..299) {
                error("HTTP $code")
            }
            connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }
}
