package com.chemai.learn.data.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies that the ChemAI request/response mapping still matches the deployed
 * Cloudflare Worker contract. These are pure JVM tests (org.json), so they run
 * without an emulator.
 */
class ChemAiJsonTest {

    @Test
    fun encodeRequest_includesModeMessageAndHistory() {
        val request = ChemAiChatRequest(
            message = "Balance H2 + O2",
            history = listOf(
                ChemAiHistoryItem("user", "hi"),
                ChemAiHistoryItem("assistant", "hello")
            )
        )

        val json = ChemAiJson.encodeRequest(request)

        assertEquals("Balance H2 + O2", json.getString("message"))
        assertEquals("chat", json.getString("mode"))
        val history = json.getJSONArray("history")
        assertEquals(2, history.length())
        assertEquals("user", history.getJSONObject(0).getString("role"))
        assertEquals("hello", history.getJSONObject(1).getString("content"))
        assertFalse(json.has("attachment"))
    }

    @Test
    fun encodeRequest_includesAttachmentForVision() {
        val request = ChemAiChatRequest(
            message = "Read this",
            attachment = ChemAiAttachment(
                name = "photo.jpg",
                mime = "image/jpeg",
                dataUrl = "data:image/jpeg;base64,AAAA"
            )
        )

        val attachment = ChemAiJson.encodeRequest(request).getJSONObject("attachment")

        assertEquals("photo.jpg", attachment.getString("name"))
        assertEquals("image/jpeg", attachment.getString("mime"))
        assertTrue(attachment.getString("dataUrl").startsWith("data:image/jpeg;base64,"))
    }

    @Test
    fun encodeRequest_usesImageModeForGeneration() {
        val json = ChemAiJson.encodeRequest(
            ChemAiChatRequest(message = "a beaker of blue liquid", mode = ChemAiChatRequest.MODE_IMAGE)
        )

        assertEquals("image", json.getString("mode"))
    }

    @Test
    fun parseResponse_readsAnswerModelAndFlagsNoError() {
        val response = ChemAiJson.parseResponse(
            """{"name":"ChemAI","reply":"2H2 + O2 -> 2H2O","answer":"2H2 + O2 -> 2H2O","model":"@cf/zai-org/glm-4.7-flash"}"""
        )

        assertEquals("2H2 + O2 -> 2H2O", response.answer)
        assertEquals("2H2 + O2 -> 2H2O", response.text)
        assertEquals("@cf/zai-org/glm-4.7-flash", response.model)
        assertFalse(response.isError)
    }

    @Test
    fun parseResponse_fallsBackToReplyWhenAnswerMissing() {
        val response = ChemAiJson.parseResponse("""{"reply":"only reply"}""")

        assertEquals("only reply", response.text)
    }

    @Test
    fun parseResponse_readsGeneratedImage() {
        val response = ChemAiJson.parseResponse(
            """{"name":"ChemAI","mode":"image","imageDataUrl":"data:image/png;base64,AAAA","reply":"Generated image for: a beaker","model":"@cf/black-forest-labs/flux-2-klein-4b"}"""
        )

        assertEquals("image", response.mode)
        assertTrue(response.imageDataUrl!!.startsWith("data:image/png;base64,"))
        assertEquals("@cf/black-forest-labs/flux-2-klein-4b", response.model)
    }

    @Test
    fun parseResponse_surfacesWorkerError() {
        val response = ChemAiJson.parseResponse(
            """{"error":"Message is too long.","stage":"text-model"}"""
        )

        assertTrue(response.isError)
        assertEquals("Message is too long.", response.error)
        assertEquals("text-model", response.stage)
    }

    @Test
    fun parseResponse_handlesNonJsonBody() {
        val response = ChemAiJson.parseResponse("Bad Gateway")

        assertTrue(response.isError)
        assertEquals("Bad Gateway", response.error)
    }

    @Test
    fun parseResponse_handlesBlankBody() {
        val response = ChemAiJson.parseResponse("")

        assertTrue(response.isError)
    }
}
