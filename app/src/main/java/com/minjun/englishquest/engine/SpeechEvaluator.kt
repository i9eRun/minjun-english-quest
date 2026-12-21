package com.minjun.englishquest.engine

import com.minjun.englishquest.model.EvaluationResult
import com.minjun.englishquest.model.WordMatchResult
import kotlin.math.max
import kotlin.math.min

/**
 * 초등학교 4학년 어린이의 영어 발음을 격려하고 정확히 채점하기 위한 관대한 스피킹 평가 엔진.
 * - 축약형(I'm <-> I am, what's <-> what is 등) 정규화
 * - 숫자/단어(3 <-> three, 10 <-> ten 등) 정규화
 * - 동음이의어 및 1글자 오차 허용(Levenshtein)
 */
object SpeechEvaluator {

    private val contractions = mapOf(
        "i'm" to "i am",
        "what's" to "what is",
        "it's" to "it is",
        "let's" to "let us",
        "don't" to "do not",
        "can't" to "cannot",
        "cant" to "cannot",
        "how's" to "how is",
        "you're" to "you are",
        "that's" to "that is",
        "here's" to "here is",
        "she's" to "she is",
        "he's" to "he is",
        "there's" to "there is",
        "i'll" to "i will",
        "o'clock" to "oclock"
    )

    private val numberMap = mapOf(
        "0" to "zero", "1" to "one", "2" to "two", "3" to "three", "4" to "four",
        "5" to "five", "6" to "six", "7" to "seven", "8" to "eight", "9" to "nine",
        "10" to "ten", "11" to "eleven", "12" to "twelve", "4th" to "fourth",
        "okay" to "ok", "bye" to "goodbye", "hi" to "hi", "high" to "hi"
    )

    private val homophones = mapOf(
        "to" to setOf("too", "two", "to"),
        "too" to setOf("too", "two", "to"),
        "two" to setOf("too", "two", "to"),
        "for" to setOf("for", "four"),
        "four" to setOf("for", "four"),
        "see" to setOf("see", "sea"),
        "no" to setOf("no", "know"),
        "know" to setOf("no", "know"),
        "blue" to setOf("blue", "blew"),
        "red" to setOf("red", "read"),
        "sun" to setOf("sun", "son"),
        "son" to setOf("sun", "son"),
        "hi" to setOf("hi", "high"),
        "ok" to setOf("ok", "okay"),
        "okay" to setOf("ok", "okay"),
        "minjun" to setOf("minjun", "minjoon", "minjun's", "min", "june", "jun"),
        "roblox" to setOf("roblox", "roadblocks", "robux", "robots", "blocks"),
        "brawl" to setOf("brawl", "ball", "bro", "broad", "crawl"),
        "brawler" to setOf("brawler", "roller", "brother", "crawler"),
        "gg" to setOf("gg", "g", "gee", "jejee", "good"),
        "bulgogi" to setOf("bulgogi", "bulgoki", "pulgogi"),
        "tteokbokki" to setOf("tteokbokki", "tokbokki", "topokki", "dukbokki")
    )

    fun evaluate(expectedSentence: String, recognizedCandidates: List<String>): EvaluationResult {
        val validCandidates = recognizedCandidates.filter { it.isNotBlank() }
        if (validCandidates.isEmpty()) {
            val words = expectedSentence.split(Regex("\\s+")).filter { it.isNotBlank() }
            return EvaluationResult(
                score = 0,
                passed = false,
                recognizedText = "",
                wordResults = words.map { WordMatchResult(it, false) },
                feedbackKo = "목소리가 잘 안 들렸어요. 마이크 가까이에서 또박또박 말해볼까요?"
            )
        }

        // 여러 음성 인식 후보 중 가장 높은 점수를 주는 후보 선택 (어린이 친화 채점)
        return validCandidates
            .map { evaluateSingle(expectedSentence, it) }
            .maxByOrNull { it.score }!!
    }

    fun evaluateSingle(expectedSentence: String, recognizedText: String): EvaluationResult {
        val displayWords = expectedSentence.split(Regex("\\s+")).filter { it.isNotBlank() }
        val recognizedTokens = normalizeToTokens(recognizedText)

        if (displayWords.isEmpty()) {
            return EvaluationResult(100, true, recognizedText, emptyList(), "완벽해요!")
        }

        val wordResults = displayWords.map { rawWord ->
            val expectedTokens = normalizeToTokens(rawWord)
            val matched = expectedTokens.isEmpty() || expectedTokens.all { expToken ->
                recognizedTokens.any { recToken -> tokensMatch(expToken, recToken) }
            }
            WordMatchResult(originalWord = rawWord, matched = matched)
        }

        val matchedCount = wordResults.count { it.matched }
        val score = ((matchedCount.toDouble() / wordResults.size) * 100).toInt().coerceIn(0, 100)
        val passed = score >= 65

        val feedback = when {
            score >= 95 -> "완벽한 원어민 발음이에요! 최고야 민준아! 🌟"
            score >= 80 -> "정말 잘 말했어요! 아주 멋져요! 👏"
            score >= 65 -> "통과! 잘했어요, 다음 문장으로 가볼까요? 👍"
            score >= 40 -> "조금만 더! 주황색 단어를 천천히 다시 말해볼까요? 💪"
            else -> "다시 한번 도전해 봐요! 듣기 버튼을 누르고 따라해 보세요 🎧"
        }

        return EvaluationResult(
            score = score,
            passed = passed,
            recognizedText = recognizedText,
            wordResults = wordResults,
            feedbackKo = feedback
        )
    }

    fun normalizeToTokens(text: String): List<String> {
        var cleaned = text.lowercase()
            .replace("’", "'")
            .replace("-", " ")
            .replace(Regex("[^a-z0-9'\\s]"), " ")
            .trim()

        // 축약형 확장
        val rawTokens = cleaned.split(Regex("\\s+")).filter { it.isNotBlank() }
        val expanded = mutableListOf<String>()
        for (token in rawTokens) {
            val replacement = contractions[token]
            if (replacement != null) {
                expanded.addAll(replacement.split(" "))
            } else {
                val stripped = token.replace("'", "")
                val mapped = numberMap[stripped] ?: stripped
                if (mapped.isNotBlank()) expanded.add(mapped)
            }
        }
        return expanded
    }

    private fun tokensMatch(expected: String, actual: String): Boolean {
        if (expected == actual) return true
        val group = homophones[expected]
        if (group != null && actual in group) return true

        // 4글자 이상 단어는 1글자 철자/발음 오차 허용, 7글자 이상은 2글자 허용
        val maxLen = max(expected.length, actual.length)
        val dist = levenshtein(expected, actual)
        return when {
            maxLen >= 7 -> dist <= 2
            maxLen >= 4 -> dist <= 1
            else -> false
        }
    }

    private fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length

        var prev = IntArray(b.length + 1) { it }
        var curr = IntArray(b.length + 1)

        for (i in 1..a.length) {
            curr[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                curr[j] = min(
                    min(curr[j - 1] + 1, prev[j] + 1),
                    prev[j - 1] + cost
                )
            }
            val tmp = prev
            prev = curr
            curr = tmp
        }
        return prev[b.length]
    }
}
