package com.chemai.learn.chem.content.curriculum

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the Stage 5 expanded curriculum: there must be exactly one genuinely
 * topic-specific lesson for every syllabus topic (120 of them), each carrying
 * every required teaching section, and no two lessons may be duplicated
 * templates of one another.
 */
class CurriculumCoverageTest {

    @Test
    fun registryHasExactlyOneLessonPerSyllabusTopic() {
        assertEquals("the syllabus has 120 topics", 120, CurriculumCatalog.topics.size)
        assertEquals(
            "one topic-specific lesson per syllabus topic",
            CurriculumCatalog.topics.size,
            TopicLessons.size
        )
    }

    @Test
    fun everyTopicResolvesToItsOwnTopicSpecificLesson() {
        CurriculumCatalog.topics.forEach { topic ->
            val template = TopicLessons.forTopic(topic)
            assertNotNull(
                "missing lesson for ${topic.level} | ${topic.term} | ${topic.title}",
                template
            )
            requireNotNull(template)
            assertTrue(
                "${topic.title} must supply a topic-specific introduction",
                !template.introduction.isNullOrBlank()
            )
            assertTrue(
                "${topic.title} must supply a topic-specific explanation",
                !template.detailedExplanation.isNullOrBlank()
            )
        }
    }

    @Test
    fun everyLessonCarriesAllRequiredSections() {
        TopicLessons.all.forEach { (key, lesson) ->
            assertTrue("$key needs subtopics", lesson.subtopics.isNotEmpty())
            assertTrue("$key needs objectives", lesson.objectives.isNotEmpty())
            assertTrue("$key needs definitions", lesson.definitions.isNotEmpty())
            assertTrue("$key needs a worked example", lesson.workedExamples.isNotEmpty())
            assertTrue("$key needs misconceptions", lesson.misconceptions.isNotEmpty())
            assertTrue("$key needs examination tips", lesson.examTips.isNotEmpty())
            assertTrue("$key needs practice questions", lesson.practice.isNotEmpty())

            lesson.definitions.forEach { (term, meaning) ->
                assertTrue("$key definition term", term.isNotBlank())
                assertTrue("$key definition meaning", meaning.isNotBlank())
            }
            lesson.workedExamples.forEach { example ->
                assertTrue("$key worked example problem", example.problem.isNotBlank())
                assertTrue("$key worked example steps", example.steps.isNotEmpty())
            }
            lesson.practice.forEach { question ->
                assertTrue("$key practice prompt", question.prompt.isNotBlank())
                assertTrue("$key practice options", question.options.size >= 2)
                assertTrue(
                    "$key practice correct index must be valid",
                    question.correctIndex in question.options.indices
                )
                assertTrue("$key practice explanation", question.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun lessonsAreDistinctAndNotDuplicatedTemplates() {
        val signatures = TopicLessons.all.values.map { lesson ->
            listOf(
                lesson.introduction.orEmpty(),
                lesson.detailedExplanation.orEmpty(),
                lesson.objectives.joinToString("|"),
                lesson.subtopics.joinToString("|")
            ).joinToString("~")
        }
        assertEquals(
            "every lesson must have unique content, not a copied template",
            signatures.size,
            signatures.toSet().size
        )
    }

    @Test
    fun assembledLessonViewIsFullyPopulatedForOfflineStudy() {
        CurriculumCatalog.topics.forEach { topic ->
            val view = CurriculumCatalog.lesson(topic.id)
            assertNotNull(view)
            requireNotNull(view)
            assertTrue("${topic.title} introduction", view.introduction.isNotBlank())
            assertTrue("${topic.title} explanation", view.detailedExplanation.isNotBlank())
            assertTrue("${topic.title} definitions", view.definitions.isNotEmpty())
            assertTrue("${topic.title} practice", view.practice.isNotEmpty())
            assertTrue("${topic.title} summary", view.summary.isNotBlank())
        }
    }
}
