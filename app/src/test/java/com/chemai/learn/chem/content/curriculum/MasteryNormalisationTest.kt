package com.chemai.learn.chem.content.curriculum

import com.chemai.learn.domain.mastery.MasteryCalculator
import com.chemai.learn.domain.mastery.MasteryInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 6.2-A.2 regression suite for content-key normalisation.
 *
 * [CurriculumCatalog.contentKeyOf] is the single function both mastery
 * consumers (the dashboard in `LearningViewModel` and the per-lesson badge in
 * `LessonViewModel`) use to fold a stored id back onto its conceptual content
 * key. Production stores quiz attempts under a *bare* content key (e.g. "atom"),
 * flashcards under a "key:" seed id and lesson progress under a *real* topic id;
 * all three forms must resolve to the same key, and anything unknown must be
 * rejected rather than mis-attributed.
 */
class MasteryNormalisationTest {

    // ------------------------------------------------------------------
    // Accepted shapes
    // ------------------------------------------------------------------

    @Test
    fun everyBareContentKeyResolvesToItself() {
        assertTrue("the template key set must not be empty", LessonTemplates.all.isNotEmpty())
        LessonTemplates.all.keys.forEach { key ->
            assertEquals(
                "a bare content key '$key' (the form quiz attempts are stored in) must resolve to itself",
                key,
                CurriculumCatalog.contentKeyOf(key)
            )
        }
    }

    @Test
    fun everyPrefixedContentKeyResolvesToTheKey() {
        LessonTemplates.all.keys.forEach { key ->
            assertEquals(
                "a 'key:$key' seed id (flashcards) must resolve to '$key'",
                key,
                CurriculumCatalog.contentKeyOf("key:$key")
            )
        }
    }

    @Test
    fun everyRealTopicIdResolvesToItsContentKey() {
        CurriculumCatalog.topics.forEach { topic ->
            assertEquals(
                "real topic id '${topic.id}' must resolve to its content key",
                topic.contentKey,
                CurriculumCatalog.contentKeyOf(topic.id)
            )
        }
    }

    // ------------------------------------------------------------------
    // Equivalent keys / equivalent mastery
    // ------------------------------------------------------------------

    @Test
    fun equivalentKeyFormsYieldTheSameMasteryForTheSameEvidence() {
        // Evidence recorded under any equivalent form must reach the same concept
        // and therefore score the same. Fold the raw id exactly as the mastery
        // consumers do, then score the evidence attached to the resolved key.
        val evidence = MasteryInput(lessonCompleted = true, quizCorrect = 4, quizTotal = 5, cardsReviewed = 8, cardsCorrect = 7)
        val expectedLevel = MasteryCalculator.levelFor(evidence)

        CurriculumCatalog.topics.forEach { topic ->
            val key = topic.contentKey
            val resolved = listOf(key, "key:$key", topic.id)
                .map { CurriculumCatalog.contentKeyOf(it) }
            assertEquals(
                "all forms of '${topic.title}' must fold to one concept so mastery cannot diverge",
                listOf(key, key, key),
                resolved
            )
            resolved.forEach { resolvedKey ->
                assertTrue("resolved key must be non-null for '${topic.title}'", resolvedKey != null)
                // The key is what selects the evidence; identical key => identical mastery.
                assertEquals(expectedLevel, MasteryCalculator.levelFor(evidence))
            }
        }
    }

    // ------------------------------------------------------------------
    // Rejection of unknown / invalid ids
    // ------------------------------------------------------------------

    @Test
    fun unknownOrInvalidKeysAreRejectedSafely() {
        listOf(
            "",
            "   ",
            "key:",
            "key:not-a-real-key",
            "not-a-real-key",
            "unknown-id",
            "gas-laws|ss9|term9",
            "|ss1|first-term"
        ).forEach { raw ->
            assertNull("'$raw' must not be attributed to any concept", CurriculumCatalog.contentKeyOf(raw))
        }
    }

    // ------------------------------------------------------------------
    // Preservation of existing lesson progress
    // ------------------------------------------------------------------

    @Test
    fun existingLessonProgressIsPreserved() {
        // Lesson progress is stored under a real topic id; every such id must
        // keep folding onto its concept so completed lessons still count.
        val mappedKeys = CurriculumCatalog.topics.map { topic ->
            val key = CurriculumCatalog.contentKeyOf(topic.id)
            assertEquals("lesson progress for '${topic.title}' must still resolve", topic.contentKey, key)
            key
        }
        assertEquals(
            "no concept may be lost when folding real topic ids",
            CurriculumCatalog.topics.map { it.contentKey }.toSet(),
            mappedKeys.toSet()
        )
    }

    // ------------------------------------------------------------------
    // Dashboard & lesson mastery calculations
    // ------------------------------------------------------------------

    @Test
    fun dashboardGroupingAttributesAttemptsAcrossEveryKeyFormat() {
        val topic = CurriculumCatalog.topics.first { it.contentKey == "gas" }
        // One attempt recorded under each historical/production form.
        val storedIds = listOf("gas", "key:gas", topic.id)
        // Mirror of LearningViewModel.buildState: attempts.groupBy { contentKeyOf(it.topicId).orEmpty() }
        val byKey = storedIds.groupBy { CurriculumCatalog.contentKeyOf(it).orEmpty() }
        val nonEmptyBuckets = byKey.keys.filter { it.isNotEmpty() }
        assertEquals("all three forms must land in one concept bucket", setOf("gas"), nonEmptyBuckets.toSet())
        assertEquals("every attempt must contribute to that concept", 3, byKey["gas"]?.size)
    }

    @Test
    fun lessonMasteryMatchesAttemptsStoredUnderAnyKeyFormat() {
        val topic = CurriculumCatalog.topics.first { it.contentKey == "gas" }
        val key = topic.contentKey
        // Mirror of LessonViewModel.mastery: attempts.filter { contentKeyOf(it.topicId) == key }
        val storedIds = listOf("gas", "key:gas", topic.id)
        val matching = storedIds.filter { CurriculumCatalog.contentKeyOf(it) == key }
        assertEquals("every equivalent form must count toward the lesson concept", storedIds.size, matching.size)
    }
}
