package com.chemai.learn.chem.content.curriculum

/**
 * The 120 genuinely topic-specific lessons of the SS1–SS3 curriculum, one entry
 * per syllabus topic. Keys are stable strings of the form
 * `"<LEVEL>|<Term>|<Title>"` (e.g. `"SS2|First Term|Electrolysis"`), which map
 * 1:1 onto [ChemTopic.level], [ChemTopic.term] and [ChemTopic.title].
 *
 * Unlike the shared conceptual templates in [LessonTemplates] (which several
 * topics of the same idea reuse), every entry here carries its own subtopics,
 * objectives, definitions, formulas, worked examples, misconceptions, exam
 * tips, practice items and original introduction / explanation, so no two
 * lessons are duplicated templates.
 */
object TopicLessons {

    /** Builds the stable registry key for a syllabus topic. */
    fun key(level: String, term: String, title: String): String = "$level|$term|$title"

    val all: Map<String, LessonTemplate> =
        TopicLessonsSS1T1.all +
            TopicLessonsSS1T2.all +
            TopicLessonsSS1T3.all +
            TopicLessonsSS2T1.all +
            TopicLessonsSS2T2.all +
            TopicLessonsSS2T3.all +
            TopicLessonsSS3T1.all +
            TopicLessonsSS3T2.all +
            TopicLessonsSS3T3.all

    fun forTopic(topic: ChemTopic): LessonTemplate? =
        all[key(topic.level, topic.term, topic.title)]

    val size: Int get() = all.size
}
