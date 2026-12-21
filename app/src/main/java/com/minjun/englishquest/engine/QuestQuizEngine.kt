package com.minjun.englishquest.engine

import com.minjun.englishquest.model.DialogueLine
import com.minjun.englishquest.model.ScrambleQuestion
import com.minjun.englishquest.model.ScrambleWordToken
import kotlin.random.Random

/**
 * 3단계(한글 뜻 보고 영어 단어 타이핑 시험) 및
 * 4단계(뒤섞인 영어 단어 블록 올바른 문장 배열하기) 미니게임 엔진.
 */
object QuestQuizEngine {

    fun normalizeTyping(input: String): String =
        input.trim()
            .lowercase()
            .replace("’", "'")
            .replace(Regex("\\s+"), " ")

    fun isTypingCorrect(expectedWord: String, userInput: String): Boolean {
        val exp = normalizeTyping(expectedWord)
        val act = normalizeTyping(userInput)
        if (exp.isEmpty() || act.isEmpty()) return false
        if (exp == act) return true
        // 아포스트로피 생략 허용 (예: "let's" vs "lets")
        return exp.replace("'", "") == act.replace("'", "")
    }

    /**
     * 힌트 레벨에 따라 단어 마스킹 문자열 생성 (0: 전체 밑줄, 1: 첫 글자 공개, 2: 절반 공개)
     */
    fun buildWordMaskHint(word: String, revealLevel: Int): String {
        val clean = word.trim()
        return buildString {
            var letterIdx = 0
            for (ch in clean) {
                if (ch == ' ') {
                    append("   ")
                } else if (!ch.isLetter()) {
                    append(ch)
                } else {
                    val show = when {
                        revealLevel <= 0 -> false
                        revealLevel == 1 -> letterIdx == 0
                        else -> letterIdx == 0 || letterIdx % 2 == 0
                    }
                    append(if (show) ch else '_')
                    append(' ')
                    letterIdx++
                }
            }
        }.trim()
    }

    /**
     * 다이얼로그에서 4단계 문장 배열 문제(4문장)를 생성하고 단어를 뒤섞음.
     */
    fun buildScrambleQuestions(
        lines: List<DialogueLine>,
        random: Random = Random.Default
    ): List<ScrambleQuestion> {
        val selected = lines.take(4)
        return selected.map { line ->
            val words = tokenizeSentenceForScramble(line.english)
            val shuffled = shuffleGuaranteeDifferent(words, random)
            ScrambleQuestion(
                originalEnglish = line.english,
                korean = line.korean,
                correctWords = words,
                shuffledTokens = shuffled.mapIndexed { idx, w -> ScrambleWordToken(id = idx, text = w) }
            )
        }
    }

    fun tokenizeSentenceForScramble(sentence: String): List<String> {
        return sentence
            .replace(Regex("[.,!?]+"), "")
            .trim()
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }
    }

    fun isScrambleOrderCorrect(
        correctWords: List<String>,
        selectedTokens: List<ScrambleWordToken>
    ): Boolean {
        if (correctWords.size != selectedTokens.size) return false
        return correctWords.zip(selectedTokens).all { (expected, token) ->
            expected.equals(token.text, ignoreCase = true)
        }
    }

    private fun shuffleGuaranteeDifferent(words: List<String>, random: Random): List<String> {
        if (words.size <= 1) return words
        var attempt = words.shuffled(random)
        var tries = 0
        while (attempt == words && tries < 10) {
            attempt = words.shuffled(random)
            tries++
        }
        if (attempt == words) {
            attempt = words.reversed()
        }
        return attempt
    }
}
