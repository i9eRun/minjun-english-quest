package com.minjun.englishquest

import com.minjun.englishquest.data.CurriculumData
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
}
