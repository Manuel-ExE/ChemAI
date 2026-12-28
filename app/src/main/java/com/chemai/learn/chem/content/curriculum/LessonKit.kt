package com.chemai.learn.chem.content.curriculum

/**
 * Small authoring helpers shared by the topic-specific lesson files
 * (TopicLessonsSS1T1 ... TopicLessonsSS3T3). They keep each lesson entry short
 * and consistent while producing exactly the same data classes the rest of the
 * app already consumes.
 */

/** Shorthand for a multiple-choice practice / exam-style question. */
internal fun pq(prompt: String, options: List<String>, correct: Int, explanation: String) =
    PracticeQuestion(prompt, options, correct, explanation)

/** Shorthand for a step-by-step worked example. */
internal fun we(title: String, problem: String, steps: List<String>) =
    WorkedExample(title, problem, steps)
