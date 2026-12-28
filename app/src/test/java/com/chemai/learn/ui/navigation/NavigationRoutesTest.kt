package com.chemai.learn.ui.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Navigation-contract tests. These assert the route table that the NavHost
 * relies on: unique bottom-bar routes, a stable start route, and lesson/quiz
 * patterns that are parameterised by the shared topic-id argument and kept out
 * of the bottom bar. They run on the JVM with no Android runtime.
 */
class NavigationRoutesTest {

    @Test
    fun bottomBarRoutesAreUniqueAndStable() {
        val routes = ChemDestination.entries.map { it.route }
        assertEquals(routes.size, routes.toSet().size)
        assertTrue(routes.containsAll(listOf("home", "learn", "balance", "practice", "progress")))
    }

    @Test
    fun startRouteIsHome() {
        assertEquals(ChemDestination.Home.route, ChemDestination.startRoute)
        assertTrue(ChemDestination.bottomBarRoutes.contains(ChemDestination.startRoute))
    }

    @Test
    fun everyBottomBarDestinationHasLabelAndIcon() {
        ChemDestination.entries.forEach { dest ->
            assertTrue("$dest needs a label", dest.labelRes != 0)
            assertTrue("$dest needs an icon", dest.iconRes != 0)
        }
    }

    @Test
    fun lessonAndQuizPatternsShareTheTopicIdArgument() {
        assertTrue(ChemRoutes.LESSON_PATTERN.contains("{${ChemRoutes.ARG_TOPIC_ID}}"))
        assertTrue(ChemRoutes.QUIZ_PATTERN.contains("{${ChemRoutes.ARG_TOPIC_ID}}"))
    }

    @Test
    fun featureRoutesAreNotPartOfTheBottomBar() {
        val bottom = ChemDestination.bottomBarRoutes.toSet()
        listOf(
            ChemRoutes.TUTOR,
            ChemRoutes.CALCULATOR,
            ChemRoutes.CURRICULUM,
            ChemRoutes.REVIEW,
            ChemRoutes.LESSON_PATTERN,
            ChemRoutes.QUIZ_PATTERN,
            ChemRoutes.LEARN_TOOL_PATTERN
        ).forEach { route ->
            assertFalse("'$route' must not collide with a bottom-bar route", bottom.contains(route))
        }
    }

    @Test
    fun learnToolRoutesEmbedTheToolArgument() {
        assertEquals("learn/tool/notes", ChemRoutes.learnTool(ChemRoutes.TOOL_NOTES))
        assertTrue(ChemRoutes.LEARN_TOOL_PATTERN.startsWith("learn/tool/"))
    }

    @Test
    fun stageFiveExamRoutesAreParameterisedAndOutsideTheBottomBar() {
        assertTrue(ChemRoutes.EXAM_SESSION_PATTERN.contains("{${ChemRoutes.ARG_BOARD}}"))
        assertEquals("exam/session/JAMB", ChemRoutes.examSession("JAMB"))

        val bottom = ChemDestination.bottomBarRoutes.toSet()
        listOf(
            ChemRoutes.EXAM_HUB,
            ChemRoutes.EXAM_PREP,
            ChemRoutes.EXAM_SESSION_PATTERN,
            ChemRoutes.PRACTICAL,
            ChemRoutes.REVISION,
            ChemRoutes.PRACTICE_HUB
        ).forEach { route ->
            assertFalse("'$route' must not collide with a bottom-bar route", bottom.contains(route))
        }
    }
}
