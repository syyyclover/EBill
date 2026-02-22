package com.ebill.app.service

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.ebill.app.data.db.AppDatabase
import com.ebill.app.data.db.TransactionEntity
import com.ebill.app.data.repository.TransactionRepository
import com.ebill.app.parser.AIParser
import com.ebill.app.parser.RegexParser
import com.ebill.app.utils.PreferencesManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BillNotificationService : NotificationListenerService() {

    private val job = SupervisorJob()
    private val scope = CoroutineScope(Dispatchers.IO + job)

    private lateinit var repository: TransactionRepository
    private lateinit var prefs: PreferencesManager

    private val targetPackages = setOf(
        "com.tencent.mm",
        "com.eg.android.AlipayGphone",
        "com.unionpay",
        "com.icbc",
        "com.ccb.android",
        "com.cmb.android",
        "com.pingan.bank",
        "com.cmbchina.ccd",
    )

    override fun onCreate() {
        super.onCreate()
        repository = TransactionRepository(AppDatabase.getDatabase(applicationContext))
        prefs = PreferencesManager(applicationContext)
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val pkg = sbn.packageName
        val extras = sbn.notification?.extras ?: return

        // 提取通知所有文字字段，拼接成完整文本
        val title    = extras.getString(Notification.EXTRA_TITLE) ?: ""
        val titleBig = extras.getString(Notification.EXTRA_TITLE_BIG) ?: ""
        val text     = extras.getString(Notification.EXTRA_TEXT) ?: ""
        val bigText  = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString() ?: ""
        val subText  = extras.getString(Notification.EXTRA_SUB_TEXT) ?: ""
        val ticker   = sbn.notification?.tickerText?.toString() ?: ""

        val fullText = listOf(title, titleBig, text, bigText, subText, ticker)
            .filter { it.isNotBlank() }.joinToString(" ")

        if (fullText.isBlank()) return

        val isTargetApp = targetPackages.contains(pkg)

        // 非目标 App 且不含支付关键词，直接丢弃
        if (!isTargetApp && !AIParser.looksLikePayment(fullText)) return

        // 目标 App 但不含任何支付关键词，也丢弃（避免所有微信/支付宝通知都处理）
        if (isTargetApp && !AIParser.looksLikePayment(fullText)) return

        scope.launch { processNotification(pkg, title.ifBlank { titleBig }, text.ifBlank { bigText }) }
    }

    private suspend fun processNotification(pkg: String, title: String, content: String) {
        // 优先正则解析
        var bill = RegexParser.parse(pkg, title, content)
        var parsedBy = "regex"

        // 正则失败 + AI 已开启 + 内容确实含支付信息 → 调用 AI
        if (bill == null && prefs.isAiEnabled.first()) {
            val fullText = "$title $content"
            if (AIParser.looksLikePayment(fullText)) {
                bill = AIParser.parse(pkg, title, content)
                parsedBy = "ai"
            }
        }

        bill?.let {
            repository.insertTransaction(
                TransactionEntity(
                    amount   = it.amount,
                    type     = it.type,
                    source   = it.source,
                    note     = "",   // 通知记录备注默认为空
                    rawText  = "$title $content".take(500),
                    parsedBy = parsedBy
                )
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        job.cancel()
    }
}
