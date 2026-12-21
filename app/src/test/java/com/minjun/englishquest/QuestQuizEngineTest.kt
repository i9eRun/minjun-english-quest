package com.minjun.englishquest

import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.data.StudyGuideData
import com.minjun.englishquest.engine.QuestQuizEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class QuestQuizEngineTest {

    @Test
    fun typingQuizAcceptsNormalizedSpellingAndRejectsWrongWord() {
        assertTrue(QuestQuizEngine.isTypingCorrect("crown", "  CROWN "))
        assertTrue(QuestQuizEngine.isTypingCorrect("wake up", "wake   up"))
        assertTrue(QuestQuizEngine.isTypingCorrect("Friday", "friday"))
        assertFalse(QuestQuizEngine.isTypingCorrect("sword", "shield"))
    }

    @Test
    fun all150VocabWordsAreCleanSingleAnswersForTypingQuiz() {
        for (guide in StudyGuideData.allGuides) {
            for (v in guide.keyWords) {
                assertFalse("Day ${guide.day} word '${v.word}' should not contain '/'", v.word.contains("/"))
                assertTrue(QuestQuizEngine.isTypingCorrect(v.word, v.word.lowercase()))
                assertTrue(QuestQuizEngine.buildWordMaskHint(v.word, 1).isNotBlank())
            }
        }
    }

    @Test
    fun scrambleQuestionsShuffleDifferentlyAndValidateOrder() {
        val day1 = CurriculumData.getDay(1)
        val questions = QuestQuizEngine.buildScrambleQuestions(day1.lines, Random(42))
        assertEquals(4, questions.size)

        for (q in questions) {
            assertTrue(q.correctWords.size >= 3)
            assertEquals(q.correctWords.size, q.shuffledTokens.size)
            assertNotEquals(q.correctWords, q.shuffledTokens.map { it.text })

            // 올바른 순서로 재배치하면 통과
            val orderedTokens = q.correctWords.map { word ->
                q.shuffledTokens.first { it.text == word }
            }
            assertTrue(QuestQuizEngine.isScrambleOrderCorrect(q.correctWords, orderedTokens))
            assertFalse(QuestQuizEngine.isScrambleOrderCorrect(q.correctWords, q.shuffledTokens))
        }
    }
}
