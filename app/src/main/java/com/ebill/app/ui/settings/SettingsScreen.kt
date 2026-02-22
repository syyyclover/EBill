package com.ebill.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ebill.app.utils.isNotificationServiceEnabled

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = viewModel(),
    onRequestPermission: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // 每次页面可见时刷新权限状态
    var permissionGranted by remember { mutableStateOf(isNotificationServiceEnabled(context)) }
    LaunchedEffect(Unit) {
        permissionGranted = isNotificationServiceEnabled(context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        SettingsHeader()

        // ── 权限卡片 ──────────────────────────────────────────────────────
        if (!permissionGranted) {
            PermissionBanner(onGrant = onRequestPermission)
        } else {
            PermissionGrantedBadge()
        }

        Spacer(Modifier.height(16.dp))

        // ── 外观 ──────────────────────────────────────────────────────────
        SettingsSection("外观") {
            SettingsSwitchItem(
                icon = if (uiState.isDarkTheme) Icons.Filled.DarkMode else Icons.Outlined.LightMode,
                title = "深色模式",
                subtitle = if (uiState.isDarkTheme) "已开启" else "已关闭",
                checked = uiState.isDarkTheme,
                onCheckedChange = viewModel::setDarkTheme
            )
        }

        Spacer(Modifier.height(12.dp))

        // ── 智能记录 ─────────────────────────────────────────────────────
        SettingsSection("智能记录") {
            SettingsSwitchItem(
                icon = Icons.Outlined.AutoFixHigh,
                title = "AI 兜底解析",
                subtitle = "遇到正则无法识别的通知时，调用 DeepSeek 大模型分析（需联网）",
                checked = uiState.isAiEnabled,
                onCheckedChange = viewModel::setAiEnabled
            )
        }

        Spacer(Modifier.height(12.dp))

        // ── 关于 ──────────────────────────────────────────────────────────
        SettingsSection("关于") {
            SettingsInfoItem(
                icon = Icons.Outlined.Shield,
                title = "隐私说明",
                subtitle = "所有账单数据仅存储在本地，绝不上传任何服务器"
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            )
            SettingsInfoItem(
                icon = Icons.Outlined.Info,
                title = "版本",
                subtitle = "EBill v1.0.0"
            )
        }

        Spacer(Modifier.height(32.dp))
    }
}

// ─── Header ────────────────────────────────────────────────────────────────

@Composable
private fun SettingsHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.06f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            "设置",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// ─── Permission Banner ──────────────────────────────────────────────────────

@Composable
private fun PermissionBanner(onGrant: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.NotificationsOff,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onErrorContainer
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "需要通知监听权限",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                "EBill 需要读取微信、支付宝等 App 的支付通知，才能自动记录账单。您的数据仅存储在本地，绝不上传。",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
            )
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onGrant,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("前往开启权限")
            }
        }
    }
}

@Composable
private fun PermissionGrantedBadge() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(
                color = Color(0xFF4CAF50).copy(alpha = 0.10f),
                shape = RoundedCornerShape(14.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Filled.CheckCircle, contentDescription = null,
            tint = Color(0xFF43A047), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(10.dp))
        Text(
            "通知监听已开启，正在自动记录账单",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF2E7D32)
        )
    }
}

// ─── Section Container ───────────────────────────────────────────────────────

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Text(
            title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(1.dp)
        ) {
            Column { content() }
        }
    }
}

// ─── Setting Items ───────────────────────────────────────────────────────────

@Composable
private fun SettingsSwitchItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingsInfoItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
    }
}
