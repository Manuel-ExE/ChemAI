package com.chemai.learn.data.ai

import com.chemai.learn.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

/**
 * Thin client for the preserved ChemAI Cloudflare Worker.
 *
 * IMPORTANT: this class does NOT change the provider, models, endpoint shape or
 * authentication behaviour. The endpoint comes from BuildConfig (default: the
 * existing deployed Worker) and can be overridden at build time.
 *
 * Uses HttpURLConnection (no OkHttp) to keep the APK lightweight.
 */
class ChemAiClient(
    private val endpoint: String = BuildConfig.CHEMAI_ENDPOINT
) {

    suspend fun ask(request: ChemAiChatRequest): Result<ChemAiChatResponse> =
        withContext(Dispatchers.IO) {
            runCatching {
                val conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = CONNECT_TIMEOUT_MS
                    readTimeout = READ_TIMEOUT_MS
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                    setRequestProperty("Accept", "application/json")
                }
                try {
                    val payload = ChemAiJson.encodeRequest(request).toString()
                        .toByteArray(Charsets.UTF_8)
                    conn.outputStream.use { it.write(payload) }

                    val code = conn.responseCode
                    val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                    val body = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()

                    val parsed = ChemAiJson.parseResponse(body)
                    if (code !in 200..299 && !parsed.isError) {
                        throw IOException("ChemAI service error (HTTP $code)")
                    }
                    parsed
                } finally {
                    conn.disconnect()
                }
            }
        }

    private companion object {
        const val CONNECT_TIMEOUT_MS = 30_000
        const val READ_TIMEOUT_MS = 60_000
    }
}
