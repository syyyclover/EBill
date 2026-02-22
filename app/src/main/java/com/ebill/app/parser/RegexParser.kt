package com.ebill.app.parser

/**
 * 本地正则解析器（主力，v1.1.0 重写）
 *
 * 策略：
 * 1. 提取金额（¥/￥符号 或 数字+元）
 * 2. 根据上下文关键词判断收/支类型
 * 3. 根据包名/关键词判断来源
 *
 * 相比 v1.0 纯结构匹配，此方案对不同格式的通知鲁棒性更强。
 */
object RegexParser {

    // ── 金额提取 ────────────────────────────────────────────────────────────
    // 优先匹配 ¥/￥ 后面的数字，其次匹配 数字+元
    private val AMOUNT_PATTERNS = listOf(
        Regex("""[¥￥]\s*(\d{1,6}(?:\.\d{1,2})?)"""),   // ¥10.00 / ￥10
        Regex("""(\d{1,6}(?:\.\d{1,2})?)\s*元"""),        // 10.00元 / 10元
    )

    // ── 支出关键词 ───────────────────────────────────────────────────────────
    private val EXPENSE_KEYWORDS = listOf(
        "付款", "支付", "消费", "扣款", "扣费", "代扣",
        "还款", "购买", "缴费", "转账", "转出", "已扣",
        "付出", "出账"
    )

    // ── 收入关键词 ───────────────────────────────────────────────────────────
    private val INCOME_KEYWORDS = listOf(
        "收款", "到账", "收到", "退款", "退还",
        "返还", "返现", "入账", "转入", "充值成功",
        "已收", "到款"
    )

    /**
     * @return ParsedBill，解析失败时返回 null（交由 AI 兜底）
     */
    fun parse(packageName: String, title: String, content: String): ParsedBill? {
        val text = "$title $content"

        // 1. 提取金额
        val amount = extractAmount(text) ?: return null

        // 2. 判断来源
        val source = detectSource(packageName, text)

        // 3. 判断收/支类型（优先检查更具体的关键词）
        val hasExpense = EXPENSE_KEYWORDS.any { text.contains(it) }
        val hasIncome  = INCOME_KEYWORDS.any { text.contains(it) }

        val type = when {
            hasIncome && !hasExpense -> "income"
            hasExpense               -> "expense"
            // 兜底：微信/支付宝通知默认为支出（绝大多数场景）
            source != "other"        -> "expense"
            else                     -> return null
        }

        return ParsedBill(amount = amount, type = type, source = source, description = text)
    }

    private fun extractAmount(text: String): Double? {
        for (pattern in AMOUNT_PATTERNS) {
            val value = pattern.find(text)
                ?.groupValues?.getOrNull(1)
                ?.toDoubleOrNull()
            if (value != null && value > 0.0 && value < 1_000_000.0) return value
        }
        return null
    }

    private fun detectSource(packageName: String, text: String): String = when {
        packageName.contains("tencent.mm", ignoreCase = true) ||
            text.contains("微信")  -> "wechat"
        packageName.contains("alipay", ignoreCase = true) ||
            text.contains("支付宝") -> "alipay"
        else                        -> "other"
    }
}
