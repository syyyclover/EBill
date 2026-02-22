package com.ebill.app.parser

data class ParsedBill(
    val amount: Double,
    val type: String,       // "income" | "expense"
    val source: String,     // "wechat" | "alipay" | "other"
    val description: String = "",
    val note: String = ""   // AI语音解析自动生成的备注（≤6字）
)
