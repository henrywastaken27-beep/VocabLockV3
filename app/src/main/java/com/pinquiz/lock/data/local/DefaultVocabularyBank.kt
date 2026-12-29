package com.pinquiz.lock.data.local

import com.pinquiz.lock.data.model.CefrLevel
import com.pinquiz.lock.data.model.VocabEntry

/**
 * Bộ từ vựng CEFR tích hợp sẵn dùng khi mất mạng hoặc làm dữ liệu đối chiếu
 * khi lấy từ vựng từ Internet. Các đáp án nhiễu được chọn tương đồng về nghĩa/từ loại.
 */
object DefaultVocabularyBank {
    val entries: List<VocabEntry> = listOf(
        // A1
        VocabEntry(
            english = "borrow",
            phonetic = "/ˈbɒr.əʊ/",
            vietnamese = "mượn",
            level = CefrLevel.A1,
            partOfSpeech = "động từ",
            similarEnglish = listOf("lend", "rent", "return"),
            similarVietnamese = listOf("cho mượn", "thuê", "trả lại")
        ),
        VocabEntry(
            english = "remember",
            phonetic = "/rɪˈmem.bər/",
            vietnamese = "nhớ lại",
            level = CefrLevel.A1,
            partOfSpeech = "động từ",
            similarEnglish = listOf("remind", "recall", "forget"),
            similarVietnamese = listOf("nhắc nhở", "quên mất", "nhận ra")
        ),
        VocabEntry(
            english = "quiet",
            phonetic = "/ˈkwaɪ.ət/",
            vietnamese = "yên tĩnh",
            level = CefrLevel.A1,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("quite", "silent", "calm"),
            similarVietnamese = listOf("khá là", "bình tĩnh", "lặng lẽ")
        ),
        // A2
        VocabEntry(
            english = "advice",
            phonetic = "/ədˈvaɪs/",
            vietnamese = "lời khuyên",
            level = CefrLevel.A2,
            partOfSpeech = "danh từ",
            similarEnglish = listOf("advise", "suggestion", "device"),
            similarVietnamese = listOf("khuyên bảo", "thiết bị", "gợi ý")
        ),
        VocabEntry(
            english = "journey",
            phonetic = "/ˈdʒɜː.ni/",
            vietnamese = "chuyến hành trình",
            level = CefrLevel.A2,
            partOfSpeech = "danh từ",
            similarEnglish = listOf("journal", "voyage", "trip"),
            similarVietnamese = listOf("nhật ký", "chuyến tham quan", "kỳ nghỉ")
        ),
        VocabEntry(
            english = "afford",
            phonetic = "/əˈfɔːd/",
            vietnamese = "đủ khả năng chi trả",
            level = CefrLevel.A2,
            partOfSpeech = "động từ",
            similarEnglish = listOf("effort", "offer", "spend"),
            similarVietnamese = listOf("nỗ lực", "đề nghị", "tiết kiệm")
        ),
        // B1
        VocabEntry(
            english = "sensible",
            phonetic = "/ˈsen.sə.bəl/",
            vietnamese = "hợp lý, biết điều",
            level = CefrLevel.B1,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("sensitive", "sensory", "reasonable"),
            similarVietnamese = listOf("nhạy cảm", "cảm giác", "nghiêm túc")
        ),
        VocabEntry(
            english = "prevent",
            phonetic = "/prɪˈvent/",
            vietnamese = "ngăn ngừa",
            level = CefrLevel.B1,
            partOfSpeech = "động từ",
            similarEnglish = listOf("protect", "avoid", "preserve"),
            similarVietnamese = listOf("bảo vệ", "né tránh", "bảo tồn")
        ),
        VocabEntry(
            english = "reliable",
            phonetic = "/rɪˈlaɪ.ə.bəl/",
            vietnamese = "đáng tin cậy",
            level = CefrLevel.B1,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("relevant", "realistic", "responsible"),
            similarVietnamese = listOf("có liên quan", "thực tế", "có trách nhiệm")
        ),
        // B2
        VocabEntry(
            english = "adapt",
            phonetic = "/əˈdæpt/",
            vietnamese = "thích nghi",
            level = CefrLevel.B2,
            partOfSpeech = "động từ",
            similarEnglish = listOf("adopt", "adept", "adjust"),
            similarVietnamese = listOf("nhận nuôi", "thành thạo", "áp dụng")
        ),
        VocabEntry(
            english = "complement",
            phonetic = "/ˈkɒm.plɪ.ment/",
            vietnamese = "bổ sung cho nhau",
            level = CefrLevel.B2,
            partOfSpeech = "động từ",
            similarEnglish = listOf("compliment", "supplement", "complete"),
            similarVietnamese = listOf("khen ngợi", "hoàn thành", "thay thế")
        ),
        VocabEntry(
            english = "reluctant",
            phonetic = "/rɪˈlʌk.tənt/",
            vietnamese = "miễn cưỡng",
            level = CefrLevel.B2,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("redundant", "resistant", "hesitant"),
            similarVietnamese = listOf("dư thừa", "do dự", "kiên quyết")
        ),
        // C1
        VocabEntry(
            english = "ambiguous",
            phonetic = "/æmˈbɪɡ.ju.əs/",
            vietnamese = "mơ hồ, đa nghĩa",
            level = CefrLevel.C1,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("ambitious", "anxious", "vague"),
            similarVietnamese = listOf("tham vọng", "bối rối", "tùy tiện")
        ),
        VocabEntry(
            english = "alleviate",
            phonetic = "/əˈliː.vi.eɪt/",
            vietnamese = "làm dịu bớt, giảm nhẹ",
            level = CefrLevel.C1,
            partOfSpeech = "động từ",
            similarEnglish = listOf("aggravate", "eliminate", "elevate"),
            similarVietnamese = listOf("làm trầm trọng", "loại bỏ", "nâng cao")
        ),
        VocabEntry(
            english = "imply",
            phonetic = "/ɪmˈplaɪ/",
            vietnamese = "ngụ ý, ám chỉ",
            level = CefrLevel.C1,
            partOfSpeech = "động từ",
            similarEnglish = listOf("infer", "apply", "comply"),
            similarVietnamese = listOf("suy luận", "áp dụng", "tuân thủ")
        ),
        // C2
        VocabEntry(
            english = "disinterested",
            phonetic = "/dɪˈsɪn.trə.stɪd/",
            vietnamese = "vô tư, không thiên vị",
            level = CefrLevel.C2,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("uninterested", "indifferent", "detached"),
            similarVietnamese = listOf("không hứng thú", "thờ ơ", "tách biệt")
        ),
        VocabEntry(
            english = "perspicacious",
            phonetic = "/ˌpɜː.spɪˈkeɪ.ʃəs/",
            vietnamese = "sắc sảo, tinh tường",
            level = CefrLevel.C2,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("perspicuous", "perceptive", "cautious"),
            similarVietnamese = listOf("rõ ràng, dễ hiểu", "thận trọng", "tỉ mỉ")
        ),
        VocabEntry(
            english = "ubiquitous",
            phonetic = "/juːˈbɪk.wɪ.təs/",
            vietnamese = "có mặt khắp nơi",
            level = CefrLevel.C2,
            partOfSpeech = "tính từ",
            similarEnglish = listOf("ambiguous", "omnipresent", "obscure"),
            similarVietnamese = listOf("hiếm gặp", "mơ hồ", "phổ biến")
        )
    )
}
