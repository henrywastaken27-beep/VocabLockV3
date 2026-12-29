package com.pinquiz.lock.data

import android.content.Context
import android.net.Uri
import com.pinquiz.lock.data.local.DefaultVocabularyBank
import com.pinquiz.lock.data.local.ExcelQuizParser
import com.pinquiz.lock.data.model.CefrLevel
import com.pinquiz.lock.data.model.DataSourceType
import com.pinquiz.lock.data.model.QuizOption
import com.pinquiz.lock.data.model.QuizQuestion
import com.pinquiz.lock.data.model.TranslationDirection
import com.pinquiz.lock.data.model.VocabEntry
import com.pinquiz.lock.data.remote.InternetVocabularyClient
import java.util.UUID

class QuizRepository(context: Context) {
    private val excelParser = ExcelQuizParser(context)
    private val internetClient = InternetVocabularyClient()
    private val phoneticCache = mutableMapOf<String, String>()

    suspend fun loadExcelQuestions(uri: Uri): Result<List<QuizQuestion>> = excelParser.parse(uri)

    /**
     * Tạo câu hỏi từ nguồn Internet + CEFR (có fallback sang bộ từ CEFR tích hợp sẵn
     * nếu điện thoại tạm thời không có mạng).
     */
    suspend fun generateCefrQuestion(
        level: CefrLevel,
        direction: TranslationDirection
    ): QuizQuestion {
        val candidates = DefaultVocabularyBank.entries.filter { it.level == level }
            .ifEmpty { DefaultVocabularyBank.entries }
        val entry = candidates.random()

        val effectiveDirection = when (direction) {
            TranslationDirection.MIXED -> if (listOf(true, false).random()) {
                TranslationDirection.EN_TO_VI
            } else {
                TranslationDirection.VI_TO_EN
            }
            else -> direction
        }

        val resolvedPhonetic = phoneticCache[entry.english]
            ?: internetClient.fetchPhonetic(entry.english)?.also { phoneticCache[entry.english] = it }
            ?: entry.phonetic

        return when (effectiveDirection) {
            TranslationDirection.EN_TO_VI -> buildEnToViQuestion(entry, resolvedPhonetic)
            else -> buildViToEnQuestion(entry, resolvedPhonetic)
        }
    }

    private fun buildEnToViQuestion(entry: VocabEntry, phonetic: String): QuizQuestion {
        val distractors = entry.similarVietnamese.take(3)
        val options = buildList {
            add(QuizOption(id = "ok", text = entry.vietnamese, isCorrect = true))
            distractors.forEachIndexed { idx, vi ->
                add(QuizOption(id = "d_$idx", text = vi, isCorrect = false))
            }
        }.shuffled()

        return QuizQuestion(
            id = UUID.randomUUID().toString(),
            prompt = entry.english,
            promptPhonetic = phonetic,
            direction = TranslationDirection.EN_TO_VI,
            level = entry.level,
            partOfSpeech = entry.partOfSpeech,
            options = options,
            source = DataSourceType.INTERNET
        )
    }

    private suspend fun buildViToEnQuestion(entry: VocabEntry, phonetic: String): QuizQuestion {
        val remoteSimilar = internetClient.fetchSimilarWords(entry.english, maxCount = 3)
        val distractors = (entry.similarEnglish + remoteSimilar)
            .distinctBy { it.lowercase() }
            .filterNot { it.equals(entry.english, ignoreCase = true) }
            .take(3)

        val options = buildList {
            add(
                QuizOption(
                    id = "ok",
                    text = entry.english,
                    phonetic = phonetic,
                    isCorrect = true
                )
            )
            distractors.forEachIndexed { idx, en ->
                val knownPhonetic = phoneticCache[en]
                    ?: DefaultVocabularyBank.entries.firstOrNull {
                        it.english.equals(en, ignoreCase = true)
                    }?.phonetic
                    ?: internetClient.fetchPhonetic(en)?.also { phoneticCache[en] = it }

                add(
                    QuizOption(
                        id = "d_$idx",
                        text = en,
                        phonetic = knownPhonetic,
                        isCorrect = false
                    )
                )
            }
        }.shuffled()

        return QuizQuestion(
            id = UUID.randomUUID().toString(),
            prompt = entry.vietnamese,
            promptPhonetic = null,
            direction = TranslationDirection.VI_TO_EN,
            level = entry.level,
            partOfSpeech = entry.partOfSpeech,
            options = options,
            source = DataSourceType.INTERNET
        )
    }
}
