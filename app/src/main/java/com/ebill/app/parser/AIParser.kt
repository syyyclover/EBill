package com.ebill.app.parser

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object AIParser {

    private const val API_KEY  = "sk-79fa09e0bbf6454b9eda1e44c94ed0f2"
    private const val BASE_URL = "https://api.deepseek.com"

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    // ── 支付关键词前置过滤（避免无关通知消耗 tokens）─────────────────────────
    private val PAYMENT_HINTS = listOf(
        "¥", "￥", "元", "支付", "付款", "收款", "到账",
        "消费", "扣款", "扣费", "退款", "转账", "缴费"
    )

    fun looksLikePayment(text: String): Boolean =
        PAYMENT_HINTS.any { text.contains(it) }

    // ── 通知兜底解析 ─────────────────────────────────────────────────────────
    suspend fun parse(packageName: String, title: String, content: String): ParsedBill? =
        withContext(Dispatchers.IO) {
            val prompt = """
                分析以下手机支付通知，提取支付信息。
                应用包名: $packageName
                通知标题: $title
                通知内容: $content

                只返回 JSON 对象（无其他文字）：
                {"amount": 25.5, "type": "expense", "source": "wechat"}

                - amount: 金额数字，无法识别时为 null
                - type: "income"（收入/退款）或 "expense"（支出/付款）
                - source: "wechat"、"alipay" 或 "other"
            """.trimIndent()

            callApi(prompt) { json ->
                val amount = json.optDouble("amount", -1.0)
                val type   = json.optString("type", "")
                val source = json.optString("source", "other")
                if (amount > 0 && type in listOf("income", "expense"))
                    ParsedBill(amount, type, source, "$title $content")
                else null
            }
        }

    // ── 语音一句话记账解析 ────────────────────────────────────────────────────
    suspend fun parseFromVoice(spokenText: String): ParsedBill? =
        withContext(Dispatchers.IO) {
            val prompt = """
                用户说了一句话来记录一笔账："$spokenText"

                请提取支付信息，只返回 JSON 对象（无其他文字）：
                {"amount": 35.0, "type": "expense", "source": "other", "note": "买咖啡"}

                - amount: 金额数字，无法判断时为 null
                - type: "income" 或 "expense"
                - source: "wechat"、"alipay" 或 "other"
                - note: 用最简短的词描述这笔消费，严格控制在 6 个字以内；无法提炼时为空字符串
            """.trimIndent()

            callApi(prompt) { json ->
                val amount = json.optDouble("amount", -1.0)
                val type   = json.optString("type", "")
                val source = json.optString("source", "other")
                val note   = json.optString("note", "").take(6)
                if (amount > 0 && type in listOf("income", "expense"))
                    ParsedBill(amount, type, source, spokenText, note)
                else null
            }
        }

    // ── 通用 API 调用 ─────────────────────────────────────────────────────────
    private fun <T> callApi(prompt: String, transform: (JSONObject) -> T?): T? {
        return try {
            val body = JSONObject().apply {
                put("model", "deepseek-chat")
                put("messages", JSONArray().put(
                    JSONObject().apply { put("role", "user"); put("content", prompt) }
                ))
                put("temperature", 0.1)
                put("max_tokens", 100)
            }.toString()

            val request = Request.Builder()
                .url("$BASE_URL/v1/chat/completions")
                .addHeader("Authorization", "Bearer $API_KEY")
                .addHeader("Content-Type", "application/json")
                .post(body.toRequestBody("application/json".toMediaType()))
                .build()

            val responseText = client.newCall(request).execute().use { it.body?.string() }
                ?: return null

            val content = JSONObject(responseText)
                .getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")
                .trim()
                .removePrefix("```json").removePrefix("```").removeSuffix("```").trim()

            transform(JSONObject(content))
        } catch (e: Exception) {
            null
        }
    }
}
