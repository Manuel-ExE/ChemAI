package com.chemai.learn.chem.content.curriculum

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the structured SS1–SS3 curriculum: classes, terms, topics, prerequisites,
 * lesson bodies and the id-normalisation used to combine progress across a
 * lesson, its quiz and its flashcards.
 */
class CurriculumCatalogTest {

    @Test
    fun curriculumIsOrganisedIntoAllThreeClasses() {
        assertTrue(CurriculumCatalog.levels.containsAll(listOf("SS1", "SS2", "SS3")))
    }

    @Test
    fun everyClassHasThreeTerms() {
        CurriculumCatalog.levels.forEach { level ->
            val terms = CurriculumCatalog.termsFor(level)
            assertTrue("$level should have three terms", terms.size == 3)
        }
    }

    @Test
    fun topicsCarryRealContentKeysAndPrerequisites() {
        assertTrue(CurriculumCatalog.topics.isNotEmpty())
        CurriculumCatalog.topics.forEach { topic ->
            assertTrue(
                "content key '${topic.contentKey}' must map to a lesson template",
                LessonTemplates.all.containsKey(topic.contentKey)
            )
            assertTrue("topic id must be present", topic.id.isNotBlank())
        }
    }

    @Test
    fun topicsForFiltersByClassAndTerm() {
        val level = "SS1"
        val term = CurriculumCatalog.termsFor(level).first()
        val topics = CurriculumCatalog.topicsFor(level, term)
        assertTrue(topics.all { it.level == level && it.term == term })
    }

    @Test
    fun lessonResolvesFromARealTopicId() {
        val topic = CurriculumCatalog.topics.first()
        val lesson = CurriculumCatalog.lesson(topic.id)
        assertNotNull(lesson)
        requireNotNull(lesson)
        assertEquals(topic.id, lesson.topic.id)
        assertTrue(lesson.detailedExplanation.isNotBlank())
        assertTrue(lesson.objectives.isNotEmpty())
        assertTrue(lesson.summary.isNotBlank())
        assertTrue(lesson.practice.isNotEmpty())
    }

    @Test
    fun lessonAlsoResolvesFromASyntheticPrerequisiteId() {
        val lesson = CurriculumCatalog.lesson("key:atom")
        assertNotNull(lesson)
        requireNotNull(lesson)
        assertEquals("atom", lesson.topic.contentKey)
        assertTrue(lesson.detailedExplanation.isNotBlank())
    }

    @Test
    fun unknownTopicResolvesToNull() {
        assertNull(CurriculumCatalog.lesson("does-not-exist"))
        assertNull(CurriculumCatalog.resolveTopic("nonsense|ss9|term9"))
    }

    @Test
    fun contentKeyNormalisationCombinesRealAndSyntheticIds() {
        val topic = CurriculumCatalog.topics.first()
        assertEquals(topic.contentKey, CurriculumCatalog.contentKeyOf(topic.id))
        assertEquals("atom", CurriculumCatalog.contentKeyOf("key:atom"))
        assertNull(CurriculumCatalog.contentKeyOf("unknown-id"))
    }

    @Test
    fun prerequisitesOfATopicResolveToRealLessons() {
        CurriculumCatalog.topics.forEach { topic ->
            CurriculumCatalog.prerequisitesOf(topic).forEach { prereq ->
                assertTrue(prereq.title.isNotBlank())
                if (prereq.id.startsWith("key:")) {
                    assertEquals(prereq.contentKey, prereq.id.removePrefix("key:"))
                }
            }
        }
    }

    @Test
    fun diagnosticIsDrawnFromPrerequisitePractice() {
        val topic = CurriculumCatalog.topics.first { it.prerequisites.isNotEmpty() }
        val diagnostic = CurriculumCatalog.diagnosticFor(topic)
        assertTrue(diagnostic.isNotEmpty())
    }

    @Test
    fun mapperAssignsSensibleKeys() {
        assertEquals("gas", CurriculumMapper.contentKeyFor("Gas Laws"))
        assertEquals("mole", CurriculumMapper.contentKeyFor("Stoichiometry and the mole"))
        assertEquals("bonding", CurriculumMapper.contentKeyFor("Chemical Bonding"))
        assertEquals("periodic", CurriculumMapper.contentKeyFor("The Periodic Table"))
    }
}
