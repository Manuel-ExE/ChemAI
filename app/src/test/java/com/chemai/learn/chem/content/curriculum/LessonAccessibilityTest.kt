package com.chemai.learn.chem.content.curriculum

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 6.2-A.1 regression suite for lesson accessibility.
 *
 * It locks in the exact path the UI uses to open a lesson
 * (`ChemRoutes.lesson(topicId)` → `LessonViewModel` → `CurriculumCatalog.lesson`)
 * for all 120 syllabus topics:
 *  - every topic opens its OWN Stage 5 lesson (not a neighbour's);
 *  - a shared conceptual content key never overrides a topic-specific body;
 *  - all 120 lessons stay reachable through the curriculum listing the UI walks;
 *  - every prerequisite link navigates to the correct topic.
 */
class LessonAccessibilityTest {

    @Test
    fun everySyllabusTopicOpensItsOwnLessonViaTheUiLoadingPath() {
        assertEquals(120, CurriculumCatalog.topics.size)
        CurriculumCatalog.topics.forEach { topic ->
            val view = CurriculumCatalog.lesson(topic.id)
            assertNotNull("no lesson opens for '${topic.title}'", view)
            requireNotNull(view)
            assertEquals(
                "opening '${topic.title}' must load that very topic",
                topic.id,
                view.topic.id
            )
            assertTrue("${topic.title} introduction", view.introduction.isNotBlank())
            assertTrue("${topic.title} explanation", view.detailedExplanation.isNotBlank())
        }
    }

    @Test
    fun assembledLessonBodyIsTheTopicSpecificLessonNotTheSharedKeyTemplate() {
        CurriculumCatalog.topics.forEach { topic ->
            val topicSpecific = TopicLessons.forTopic(topic)
            assertNotNull("missing topic-specific lesson for '${topic.title}'", topicSpecific)
            requireNotNull(topicSpecific)
            val view = CurriculumCatalog.lesson(topic.id)
            requireNotNull(view)
            assertEquals(
                "'${topic.title}' must serve its own body, not the shared " +
                    "'${topic.contentKey}' template",
                topicSpecific.detailedExplanation,
                view.detailedExplanation
            )
        }
    }

    @Test
    fun sharedContentKeysKeepDistinctTopicSpecificBodies() {
        val sharedKeys = CurriculumCatalog.topics.groupBy { it.contentKey }.filter { it.value.size > 1 }
        assertTrue("expected several intentionally shared conceptual keys", sharedKeys.isNotEmpty())
        sharedKeys.forEach { (key, topics) ->
            val bodies = topics.map { topic ->
                val view = CurriculumCatalog.lesson(topic.id)
                requireNotNull(view)
                view.detailedExplanation
            }
            assertEquals(
                "topics sharing content key '$key' must still open distinct lesson bodies",
                bodies.size,
                bodies.toSet().size
            )
        }
    }

    @Test
    fun all120LessonsAreReachableThroughTheCurriculumListingTheUiWalks() {
        val listed = CurriculumCatalog.levels.flatMap { level ->
            CurriculumCatalog.termsFor(level).flatMap { term ->
                CurriculumCatalog.topicsFor(level, term)
            }
        }
        assertEquals("the SS1–SS3 × term listing must expose every topic", 120, listed.size)
        assertEquals("no topic may be listed twice", 120, listed.map { it.id }.toSet().size)
        assertEquals(
            "the UI listing must cover exactly the 120 syllabus topics",
            CurriculumCatalog.topics.map { it.id }.toSet(),
            listed.map { it.id }.toSet()
        )
    }

    @Test
    fun everyPrerequisiteLinkNavigatesToTheCorrectTopic() {
        var linksChecked = 0
        CurriculumCatalog.topics.forEach { topic ->
            val view = CurriculumCatalog.lesson(topic.id)
            requireNotNull(view)
            view.prerequisites.forEach { prereq ->
                linksChecked++
                assertNotEquals("a topic must not list itself as a prerequisite", topic.id, prereq.id)
                val target = CurriculumCatalog.lesson(prereq.id)
                assertNotNull(
                    "prerequisite '${prereq.id}' of '${topic.title}' must open a lesson",
                    target
                )
                requireNotNull(target)
                assertEquals(
                    "the prerequisite link from '${topic.title}' must open '${prereq.title}'",
                    prereq.title,
                    target.topic.title
                )
            }
        }
        assertTrue("expected prerequisite links across the syllabus", linksChecked > 0)
    }
}
