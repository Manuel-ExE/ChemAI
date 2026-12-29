package com.chemai.learn.data.ai

/**
 * Data model for the ChemAI Cloudflare Worker contract.
 *
 * This deliberately mirrors the EXISTING, deployed Worker contract so the
 * integration is preserved exactly:
 *   POST {endpoint}
 *   { "message", "mode": "chat"|"image", "history": [{role,content}],
 *     "attachment": {name,mime,dataUrl}, "studentLevel", "topic" }
 *   -> { "name", "reply", "answer", "model" }
 *   -> { "name", "mode":"image", "imageDataUrl", "reply", "model" }
 *   -> { "error", "details", "stage" }
 *
 * Nothing here changes the deployed Worker, its models or its auth behaviour.
 */
data class ChemAiHistoryItem(
    val role: String,     // "user" | "assistant"
    val content: String
)

data class ChemAiAttachment(
    val name: String,
    val mime: String,     // e.g. "image/jpeg"
    val dataUrl: String   // "data:image/jpeg;base64,..."
)

data class ChemAiChatRequest(
    val message: String,
    val mode: String = MODE_CHAT,                         // "chat" for tutoring/vision, "image" to generate
    val history: List<ChemAiHistoryItem> = emptyList(),
    val attachment: ChemAiAttachment? = null,
    val studentLevel: String? = null,
    val topic: String? = null
) {
    companion object {
        const val MODE_CHAT = "chat"
        const val MODE_IMAGE = "image"
    }
}

data class ChemAiChatResponse(
    val reply: String? = null,
    val answer: String? = null,
    val imageDataUrl: String? = null,
    val model: String? = null,
    val mode: String? = null,
    val error: String? = null,
    val details: String? = null,
    val stage: String? = null
) {
    /** The Worker returns the tutor text in `answer`, falling back to `reply`. */
    val text: String? get() = answer ?: reply

    val isError: Boolean get() = error != null
}
