package com.chemai.learn.chem.content.curriculum

import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.chem.content.CurriculumData
import com.chemai.learn.domain.curriculum.PrerequisiteResolver
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 6.2-A regression suite for the curriculum mapping and prerequisite
 * integrity work (audit findings F-01, F-02 and F-04).
 *
 * It locks in the four invariants the stage asked for:
 *  - every one of the 120 syllabus topics has an explicit, stable identity and
 *    can never silently collapse to the generic "intro" content key;
 *  - every prerequisite reference is a real topic and the graph is acyclic, with
 *    foundation topics before the advanced topics that build on them;
 *  - the learning path always places prerequisites before their target;
 *  - no existing curriculum or lesson-body content was lost.
 */
class TopicPrerequisiteRegressionTest {

    private fun topicNamed(title: String): ChemTopic =
        CurriculumCatalog.topics.first { it.title == title }

    /** Standard three-colour DFS cycle check over a directed graph. */
    private fun hasCycle(graph: Map<String, List<String>>): Boolean {
        val state = HashMap<String, Int>() // 0 unseen, 1 on-stack, 2 done
        fun visit(node: String): Boolean {
            when (state[node]) {
                1 -> return true
                2 -> return false
            }
            state[node] = 1
            graph[node].orEmpty().forEach { if (visit(it)) return true }
            state[node] = 2
            return false
        }
        return graph.keys.any { visit(it) }
    }

    // ------------------------------------------------------------------
    // F-01 — curriculum mapping
    // ------------------------------------------------------------------

    @Test
    fun syllabusHasExactly120Topics() {
        assertEquals(120, CurriculumCatalog.topics.size)
    }

    @Test
    fun everySyllabusTopicIsExplicitlyMappedAndNeverFallsBack() {
        CurriculumCatalog.topics.forEach { topic ->
            assertTrue(
                "'${topic.title}' must be an explicitly mapped syllabus topic",
                CurriculumMapper.isSyllabusTopic(topic.title)
            )
            assertEquals(
                "the content key for '${topic.title}' must come from its explicit mapping",
                CurriculumMapper.syllabusKeyFor(topic.title),
                topic.contentKey
            )
        }
    }

    @Test
    fun everyTopicContentKeyResolvesToALessonTemplate() {
        CurriculumCatalog.topics.forEach { topic ->
            assertTrue(
                "content key '${topic.contentKey}' must map to a lesson template",
                LessonTemplates.all.containsKey(topic.contentKey)
            )
        }
    }

    @Test
    fun onlyGenuineIntroTopicsUseTheIntroContentKey() {
        val introTitles = CurriculumCatalog.topics
            .filter { it.contentKey == CurriculumMapper.FALLBACK_KEY }
            .map { it.title }
            .toSet()
        assertEquals(
            "only the genuinely introductory topics may share the intro key",
            setOf("Introduction to Chemistry", "Physical and Chemical Changes"),
            introTitles
        )
    }

    /**
     * The exact 45 topics the Stage 6.1 audit reported as collapsing to "intro"
     * (level, term, title). Each must now be explicitly mapped and, apart from
     * the genuine introduction, must no longer resolve to the generic key.
     */
    @Test
    fun the45AffectedTopicsNoLongerCollapseToIntro() {
        assertEquals(45, affectedTopics.size)
        affectedTopics.forEach { (level, term, title) ->
            assertTrue("'$title' must be explicitly mapped", CurriculumMapper.isSyllabusTopic(title))
            val topic = CurriculumCatalog.topics.first {
                it.level == level && it.term == term && it.title == title
            }
            assertEquals(
                "'$title' must use its explicit key",
                CurriculumMapper.syllabusKeyFor(title),
                topic.contentKey
            )
            if (title != "Introduction to Chemistry") {
                assertNotEquals(
                    "'$title' must not collapse to the generic intro key",
                    CurriculumMapper.FALLBACK_KEY,
                    topic.contentKey
                )
            }
        }
    }

    // ------------------------------------------------------------------
    // Stable, unique topic identity
    // ------------------------------------------------------------------

    @Test
    fun everyTopicHasAStableUniqueIdentity() {
        val ids = CurriculumCatalog.topics.map { it.id }
        assertEquals(120, ids.size)
        assertEquals("topic ids must be unique", ids.size, ids.toSet().size)
        CurriculumCatalog.topics.forEach { topic ->
            assertTrue("topic id must not be blank", topic.id.isNotBlank())
            assertEquals(topic, CurriculumCatalog.topicById(topic.id))
        }
    }

    @Test
    fun topicIdentityIsDistinctFromSharedContentKeys() {
        val ids = CurriculumCatalog.topics.map { it.id }.toSet()
        val keys = CurriculumCatalog.topics.map { it.contentKey }.toSet()
        assertEquals("there must be one identity per topic", 120, ids.size)
        assertTrue(
            "content keys are conceptual and shared; there must be fewer of them than topics",
            keys.size < ids.size
        )
    }

    // ------------------------------------------------------------------
    // F-02 — prerequisites
    // ------------------------------------------------------------------

    @Test
    fun allPrerequisiteReferencesResolveToRealTopics() {
        CurriculumCatalog.topics.forEach { topic ->
            assertEquals(
                "every prerequisite of '${topic.title}' must resolve to a real topic",
                topic.prerequisites.size,
                CurriculumCatalog.prerequisitesOf(topic).size
            )
            topic.prerequisites.forEach { id ->
                assertNotNull("prerequisite '$id' of '${topic.title}' must be a real topic",
                    CurriculumCatalog.topicById(id))
            }
        }
    }

    @Test
    fun noCircularPrerequisiteDependencies() {
        val graph = CurriculumCatalog.prerequisiteGraphForResolver()
        assertFalse("the prerequisite graph must be acyclic", hasCycle(graph))
        graph.values.flatten().forEach { id ->
            assertNotNull("every prerequisite edge must target a real topic", CurriculumCatalog.topicById(id))
        }
    }

    @Test
    fun learningPathsPlaceEveryPrerequisiteBeforeItsTarget() {
        val graph = CurriculumCatalog.prerequisiteGraphForResolver()
        graph.keys.forEach { target ->
            val path = PrerequisiteResolver.learningPath(target, graph)
            assertEquals("the target must end its own learning path", target, path.last())
            assertEquals("a learning path must not repeat a topic", path.size, path.toSet().size)
            PrerequisiteResolver.allPrerequisites(target, graph).forEach { prereq ->
                assertTrue(
                    "'$prereq' must precede '$target' on its learning path",
                    path.indexOf(prereq) < path.indexOf(target)
                )
            }
        }
    }

    @Test
    fun advancedTopicsCarryAcademicallyJustifiedPrerequisites() {
        val expectations = mapOf(
            "Redox Reactions" to listOf("Atomic Structure", "Chemical Bonding"),
            "Corrosion and Rusting" to listOf("Redox Reactions", "Metals and Non-metals: Properties"),
            "Metal Reactivity Series" to listOf("Metals and Non-metals: Properties", "Redox Reactions"),
            "Industrial Chemistry" to listOf("Chemical Equilibrium", "Chemical Reactions and Rate"),
            "Heat of Neutralisation" to listOf("Titration", "Bases and Salts"),
            "Concentration of Solutions" to listOf("Mole Concept and Avogadro Constant", "Separation Techniques"),
            "Qualitative Analysis" to listOf("Acids", "Bases and Salts", "Chemical Combination"),
            "Percentage Yield and Atom Economy" to listOf("Chemical Calculations", "Mole Concept and Avogadro Constant"),
            "Practical Chemistry" to listOf("Titration", "Qualitative Analysis")
        )
        expectations.forEach { (title, expected) ->
            val actual = CurriculumCatalog.prerequisitesOf(topicNamed(title)).map { it.title }
            expected.forEach { dependency ->
                assertTrue(
                    "'$title' should require '$dependency', but its prerequisites were $actual",
                    dependency in actual
                )
            }
        }
    }

    @Test
    fun foundationTopicsHaveNoPrerequisites() {
        listOf("Introduction to Chemistry", "Particulate Nature of Matter").forEach { title ->
            assertTrue(
                "'$title' is a foundation topic and must have no prerequisites",
                CurriculumCatalog.prerequisitesOf(topicNamed(title)).isEmpty()
            )
        }
    }

    // ------------------------------------------------------------------
    // Content preservation
    // ------------------------------------------------------------------

    @Test
    fun topicSpecificLessonBodiesRemainAccessible() {
        assertEquals("one topic-specific lesson per syllabus topic", 120, TopicLessons.size)
        CurriculumCatalog.topics.forEach { topic ->
            assertNotNull("missing lesson body for ${topic.title}", TopicLessons.forTopic(topic))
            assertNotNull(CurriculumCatalog.lesson(topic.id))
        }
    }

    @Test
    fun noExistingCurriculumContentIsLost() {
        val expected = buildList {
            ChemistryContent.curriculum.forEach { level ->
                level.terms.forEach { (term, titles) ->
                    titles.forEach { add(Triple(level.level, term, it)) }
                    CurriculumData.extraTopics[level.level]?.get(term).orEmpty()
                        .forEach { add(Triple(level.level, term, it)) }
                }
            }
        }
        assertEquals("the source syllabus must still describe 120 topics", 120, expected.size)
        val actual = CurriculumCatalog.topics.map { Triple(it.level, it.term, it.title) }.toSet()
        assertTrue("no curriculum content may be lost", actual.containsAll(expected))
    }

    // ------------------------------------------------------------------
    // F-04 — unreachable bonding2 is now connected
    // ------------------------------------------------------------------

    @Test
    fun bonding2IsReachableFromASyllabusTopic() {
        assertEquals("Allotropes of Carbon", topicNamed("Allotropes of Carbon").title)
        assertEquals("bonding2", topicNamed("Allotropes of Carbon").contentKey)
        assertTrue("the bonding2 template must exist", LessonTemplates.all.containsKey("bonding2"))
    }

    private companion object {
        /** The 45 topics reported by the audit as resolving to the generic "intro" key. */
        val affectedTopics: List<Triple<String, String, String>> = listOf(
            Triple("SS1", "First Term", "Introduction to Chemistry"),
            Triple("SS1", "First Term", "Revision and Examination"),
            Triple("SS1", "First Term", "Mixtures and Pure Substances"),
            Triple("SS1", "Second Term", "Solubility and Crystallization"),
            Triple("SS1", "Second Term", "Revision and Examination"),
            Triple("SS1", "Second Term", "Concentration of Solutions"),
            Triple("SS1", "Third Term", "Crude Oil and Natural Gas"),
            Triple("SS1", "Third Term", "Revision and Examination"),
            Triple("SS1", "Third Term", "Air Composition and Pollution"),
            Triple("SS1", "Third Term", "Metals and Non-metals: Properties"),
            Triple("SS1", "Third Term", "Recycling and Waste Management"),
            Triple("SS2", "First Term", "Redox Reactions"),
            Triple("SS2", "First Term", "Corrosion and Rusting"),
            Triple("SS2", "First Term", "Solubility"),
            Triple("SS2", "First Term", "Revision and Examination"),
            Triple("SS2", "First Term", "Oxidation Numbers and Redox Balancing"),
            Triple("SS2", "First Term", "Metal Reactivity Series"),
            Triple("SS2", "Second Term", "Nitrogen and its Compounds"),
            Triple("SS2", "Second Term", "Renewable Energy and Recycling"),
            Triple("SS2", "Second Term", "Industrial Chemistry"),
            Triple("SS2", "Second Term", "Revision and Examination"),
            Triple("SS2", "Second Term", "Ammonia and the Haber Process"),
            Triple("SS2", "Second Term", "Sulfur Dioxide and Environmental Effects"),
            Triple("SS2", "Third Term", "Heat of Neutralisation"),
            Triple("SS2", "Third Term", "Qualitative Analysis"),
            Triple("SS2", "Third Term", "Practical Chemistry"),
            Triple("SS2", "Third Term", "Revision and Examination"),
            Triple("SS2", "Third Term", "Qualitative Analysis: Common Ions"),
            Triple("SS2", "Third Term", "Energy Changes in Reactions"),
            Triple("SS3", "First Term", "Environmental Chemistry"),
            Triple("SS3", "First Term", "Industrial Chemistry"),
            Triple("SS3", "First Term", "Revision and Examination"),
            Triple("SS3", "First Term", "Addition and Substitution Reactions"),
            Triple("SS3", "First Term", "Crude Oil Fractions and Uses"),
            Triple("SS3", "Second Term", "Chemical Calculations"),
            Triple("SS3", "Second Term", "Practical Chemistry"),
            Triple("SS3", "Second Term", "Qualitative Analysis"),
            Triple("SS3", "Second Term", "Revision and Examination"),
            Triple("SS3", "Second Term", "Percentage Yield and Atom Economy"),
            Triple("SS3", "Third Term", "Comprehensive WAEC/NECO Chemistry Revision"),
            Triple("SS3", "Third Term", "Practical Chemistry Revision"),
            Triple("SS3", "Third Term", "Mock Examination"),
            Triple("SS3", "Third Term", "WAEC-style Structured Calculations"),
            Triple("SS3", "Third Term", "Practical Planning and Variables"),
            Triple("SS3", "Third Term", "Timed Exam Technique")
        )
    }
}
