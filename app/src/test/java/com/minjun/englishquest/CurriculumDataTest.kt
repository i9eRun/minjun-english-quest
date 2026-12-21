package com.minjun.englishquest

import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.data.StudyGuideData
import com.minjun.englishquest.model.VoiceAccent
import com.minjun.englishquest.model.VoicePreset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumDataTest {

    @Test
    fun curriculumHasAll30UniqueDaysInOrder() {
        assertEquals(30, CurriculumData.allDays.size)
        assertEquals((1..30).toList(), CurriculumData.allDays.map { it.day })
    }

    @Test
    fun everyDayHasAlternatingAAndBDialogueLines() {
        for (lesson in CurriculumData.allDays) {
            assertTrue("Day ${lesson.day} should have at least 6 lines", lesson.lines.size >= 6)
            assertTrue("Day ${lesson.day} title not blank", lesson.title.isNotBlank())
            val speakers = lesson.lines.map { it.speaker }
            assertTrue("Day ${lesson.day} should contain A", "A" in speakers)
            assertTrue("Day ${lesson.day} should contain B", "B" in speakers)
            lesson.lines.forEach { line ->
                assertTrue(line.english.isNotBlank())
                assertTrue(line.korean.isNotBlank())
                assertTrue(line.pronunciationHint.isNotBlank())
            }
        }
    }

    @Test
    fun studyGuideCoversAll30DaysWithVocabAndGrammar() {
        assertEquals(30, StudyGuideData.allGuides.size)
        assertEquals((1..30).toList(), StudyGuideData.allGuides.map { it.day })
        for (guide in StudyGuideData.allGuides) {
            assertTrue("Day ${guide.day} vocab count", guide.keyWords.size >= 5)
            assertTrue("Day ${guide.day} grammar count", guide.grammarPoints.size >= 2)
            assertTrue("Day ${guide.day} tip not blank", guide.studyTip.isNotBlank())
            guide.keyWords.forEach { v ->
                assertTrue(v.word.isNotBlank())
                assertTrue(v.meaning.isNotBlank())
                assertTrue(v.pronunciation.isNotBlank())
            }
            guide.grammarPoints.forEach { g ->
                assertTrue(g.pattern.isNotBlank())
                assertTrue(g.explanation.isNotBlank())
                assertTrue(g.exampleEn.isNotBlank())
                assertTrue(g.exampleKo.isNotBlank())
            }
        }
    }

    @Test
    fun voicePresetsAndAccentsHaveValidRanges() {
        assertTrue(VoiceAccent.entries.size >= 4)
        assertTrue(VoicePreset.entries.size >= 5)
        for (preset in VoicePreset.entries) {
            assertTrue(preset.speechRate in 0.60f..1.25f)
            assertTrue(preset.speechPitch in 0.70f..1.35f)
        }
    }
}
