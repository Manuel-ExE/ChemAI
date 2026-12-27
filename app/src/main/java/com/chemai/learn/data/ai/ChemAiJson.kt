package com.chemai.learn.data.ai

import org.json.JSONArray
import org.json.JSONObject

/**
 * Serialisation for the preserved ChemAI Worker contract. Kept in a pure object
 * (no Android dependencies) so it can be unit-tested on the JVM.
 */
object ChemAiJson {

    fun encodeRequest(request: ChemAiChatRequest): JSONObject {
        val json = JSONObject()
        json.put("message", request.message)
        json.put("mode", request.mode)

        val history = JSONArray()
        request.history.forEach { item ->
            history.put(
                JSONObject()
                    .put("role", item.role)
                    .put("content", item.content)
            )
        }
        json.put("history", history)

        request.attachment?.let { att ->
            json.put(
                "attachment",
                JSONObject()
                    .put("name", att.name)
                    .put("mime", att.mime)
                    .put("dataUrl", att.dataUrl)
            )
        }
        request.studentLevel?.let { json.put("studentLevel", it) }
        request.topic?.let { json.put("topic", it) }
        return json
    }

    fun parseResponse(rawBody: String): ChemAiChatResponse {
        // The Worker may return a bare error string on some failures.
        val obj = runCatching { JSONObject(rawBody) }.getOrNull()
            ?: return ChemAiChatResponse(error = rawBody.ifBlank { "Empty response" })

        fun str(key: String): String? = obj.optString(key).takeIf { it.isNotBlank() && it != "null" }

        return ChemAiChatResponse(
            reply = str("reply"),
            answer = str("answer"),
            imageDataUrl = str("imageDataUrl"),
            model = str("model"),
            mode = str("mode"),
            error = str("error"),
            details = str("details"),
            stage = str("stage")
        )
    }
}
