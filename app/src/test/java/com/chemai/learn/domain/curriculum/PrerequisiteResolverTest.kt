package com.chemai.learn.domain.curriculum

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PrerequisiteResolverTest {

    // atomic structure -> electron configuration -> periodic trends -> bonding
    private val graph = mapOf(
        "atomic" to emptyList<String>(),
        "config" to listOf("atomic"),
        "trends" to listOf("config"),
        "bonding" to listOf("trends"),
        "mole" to listOf("atomic", "trends")
    )

    @Test
    fun directPrerequisitesAreTheDeclaredParents() {
        assertEquals(listOf("trends"), PrerequisiteResolver.directPrerequisites("bonding", graph))
        assertEquals(listOf("atomic", "trends"), PrerequisiteResolver.directPrerequisites("mole", graph))
        assertEquals(emptyList<String>(), PrerequisiteResolver.directPrerequisites("atomic", graph))
    }

    @Test
    fun transitivePrerequisitesWalkTheWholeChain() {
        assertEquals(
            listOf("trends", "config", "atomic"),
            PrerequisiteResolver.allPrerequisites("bonding", graph)
        )
    }

    @Test
    fun learningPathOrdersPrerequisitesFirst() {
        val path = PrerequisiteResolver.learningPath("bonding", graph)
        // the target must come last, and every prerequisite before it
        assertEquals("bonding", path.last())
        assertTrue(path.indexOf("atomic") < path.indexOf("config"))
        assertTrue(path.indexOf("config") < path.indexOf("trends"))
        assertTrue(path.indexOf("trends") < path.indexOf("bonding"))
    }

    @Test
    fun cyclesDoNotHangTheResolver() {
        val cyclic = mapOf(
            "a" to listOf("b"),
            "b" to listOf("a")
        )
        // Should terminate and simply exclude the target from its own set.
        val all = PrerequisiteResolver.allPrerequisites("a", cyclic)
        assertTrue(all.contains("b"))
        assertTrue(!all.contains("a"))
    }

    @Test
    fun realCurriculumGraphResolvesEveryPrerequisite() {
        val realGraph = CurriculumCatalog.prerequisiteGraphForResolver()
        realGraph.keys.forEach { key ->
            PrerequisiteResolver.allPrerequisites(key, realGraph).forEach { prereq ->
                assertTrue(
                    "prerequisite '$prereq' of '$key' must itself be a known key",
                    realGraph.containsKey(prereq)
                )
            }
        }
    }
}
