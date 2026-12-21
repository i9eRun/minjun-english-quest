package com.minjun.englishquest

import com.minjun.englishquest.engine.SpeechEvaluator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeechEvaluatorTest {

    @Test
    fun exactMatchScores100AndPasses() {
        val result = SpeechEvaluator.evaluate(
            expectedSentence = "Hi! I am great, thank you.",
            recognizedCandidates = listOf("hi i am great thank you")
        )
        assertEquals(100, result.score)
        assertTrue(result.passed)
    }

    @Test
    fun contractionAndNumberNormalizationWorks() {
        val result = SpeechEvaluator.evaluate(
            expectedSentence = "I am ten years old.",
            recognizedCandidates = listOf("I'm 10 years old")
        )
        assertEquals(100, result.score)
        assertTrue(result.passed)
    }

    @Test
    fun picksBestCandidateAmongMultipleSttHypotheses() {
        val result = SpeechEvaluator.evaluate(
            expectedSentence = "Nice to meet you, Minjun.",
            recognizedCandidates = listOf(
                "night meat",
                "nice two meet you minjoon"
            )
        )
        assertTrue(result.passed)
        assertEquals(100, result.score)
    }

    @Test
    fun emptyCandidatesFailsGracefully() {
        val result = SpeechEvaluator.evaluate("Hello!", emptyList())
        assertEquals(0, result.score)
        assertFalse(result.passed)
    }

    @Test
    fun wrongSentenceFails() {
        val result = SpeechEvaluator.evaluate(
            expectedSentence = "I want a cheese burger, please.",
            recognizedCandidates = listOf("good morning teacher")
        )
        assertFalse(result.passed)
    }
}
