package com.ebill.app.utils

import android.content.ComponentName
import android.content.Context
import android.provider.Settings
import com.ebill.app.service.BillNotificationService

fun isNotificationServiceEnabled(context: Context): Boolean {
    val cn = ComponentName(context, BillNotificationService::class.java)
    val flat = Settings.Secure.getString(
        context.contentResolver,
        "enabled_notification_listeners"
    )
    return flat?.contains(cn.flattenToString()) == true
}
