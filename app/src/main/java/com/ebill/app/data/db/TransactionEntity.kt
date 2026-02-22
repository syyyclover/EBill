package com.ebill.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val type: String,           // "income" | "expense"
    val source: String,         // "wechat" | "alipay" | "other"
    val description: String = "",
    val note: String = "",      // 用户备注（≤6字），通知自动记录默认为空
    val rawText: String = "",
    val parsedBy: String = "regex", // "regex" | "ai" | "manual" | "voice"
    val timestamp: Long = System.currentTimeMillis()
)
