package com.chemai.learn.chem.content.curriculum

/** A flashcard seed derived from the curriculum (definition or formula). */
data class FlashcardSeed(
    val cardId: String,
    val topicId: String,
    val front: String,
    val back: String
)

/**
 * Builds the offline flashcard deck from the curriculum templates. Every
 * definition becomes a "define" card and every formula becomes a recall card,
 * so the deck stays in step with the lesson content.
 */
object FlashcardFactory {

    fun all(): List<FlashcardSeed> = buildList {
        LessonTemplates.all.forEach { (key, template) ->
            val topicId = "key:$key"
            template.definitions.forEachIndexed { index, (term, definition) ->
                add(FlashcardSeed("key:$key:D$index", topicId, "Define: $term", definition))
            }
            template.formulas.forEachIndexed { index, (name, formula) ->
                add(FlashcardSeed("key:$key:F$index", topicId, "Formula: $name", formula))
            }
        }
    }
}
