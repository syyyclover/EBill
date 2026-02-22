package com.ebill.app.ui.statistics

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ebill.app.data.db.TransactionEntity
import com.ebill.app.ui.theme.AlipayBlue
import com.ebill.app.ui.theme.ExpenseRed
import com.ebill.app.ui.theme.IncomeGreen
import com.ebill.app.ui.theme.WechatGreen
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun StatisticsScreen(viewModel: StatisticsViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        StatsHeader(period = uiState.period)
        PeriodSelector(selected = uiState.period, onSelect = viewModel::setPeriod)
        SummaryBanner(
            income = uiState.totalIncome,
            expense = uiState.totalExpense,
            period = uiState.period
        )

        if (uiState.isLoading) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (uiState.transactions.isEmpty()) {
            StatsEmptyState(modifier = Modifier.weight(1f))
        } else {
            TransactionsList(transactions = uiState.transactions, modifier = Modifier.weight(1f))
        }
    }
}

// ─── Header ────────────────────────────────────────────────────────────────

@Composable
private fun StatsHeader(period: StatsPeriod) {
    val label = remember(period) {
        if (period == StatsPeriod.MONTH)
            SimpleDateFormat("yyyy年M月", Locale.CHINESE).format(Date())
        else
            SimpleDateFormat("yyyy年", Locale.CHINESE).format(Date())
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.08f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Column {
            Text(
                "账单统计",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Text(
                label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
            )
        }
    }
}

// ─── Period Selector ────────────────────────────────────────────────────────

@Composable
private fun PeriodSelector(selected: StatsPeriod, onSelect: (StatsPeriod) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                RoundedCornerShape(14.dp)
            )
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        PeriodTab("本月", selected == StatsPeriod.MONTH, { onSelect(StatsPeriod.MONTH) }, Modifier.weight(1f))
        PeriodTab("本年", selected == StatsPeriod.YEAR, { onSelect(StatsPeriod.YEAR) }, Modifier.weight(1f))
    }
}

@Composable
private fun PeriodTab(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    val bg by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.surface else Color.Transparent,
        animationSpec = tween(200),
        label = "tab_bg"
    )
    val textColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
        animationSpec = tween(200),
        label = "tab_text"
    )

    Box(
        modifier = modifier
            .background(bg, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 9.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = textColor
        )
    }
}

// ─── Summary Banner ─────────────────────────────────────────────────────────

@Composable
private fun SummaryBanner(income: Double, expense: Double, period: StatsPeriod) {
    val net = income - expense
    val periodLabel = if (period == StatsPeriod.MONTH) "本月" else "本年"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(
                "${periodLabel}净余",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.75f)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "¥ ${String.format("%.2f", net)}",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.height(18.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("收入", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.65f))
                    Text(
                        "+¥${String.format("%.2f", income)}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFB9F6CA)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("支出", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.65f))
                    Text(
                        "-¥${String.format("%.2f", expense)}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFFFCDD2)
                    )
                }
            }
        }
    }
}

// ─── Transactions List ───────────────────────────────────────────────────────

@Composable
private fun TransactionsList(
    transactions: List<TransactionEntity>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                "明细",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
            )
        }
        items(transactions, key = { it.id }) { tx ->
            StatTransactionCard(tx)
        }
        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun StatTransactionCard(tx: TransactionEntity) {
    val dateTime = remember(tx.timestamp) {
        SimpleDateFormat("M/d  HH:mm", Locale.getDefault()).format(Date(tx.timestamp))
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(statSourceColor(tx.source).copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(statSourceIcon(tx.source), contentDescription = null,
                    tint = statSourceColor(tx.source), modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(statSourceName(tx.source),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface)
                if (tx.note.isNotBlank()) {
                    Text(tx.note,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.75f))
                }
                Text(dateTime,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f))
            }
            Text(
                "${if (tx.type == "expense") "-" else "+"}¥${String.format("%.2f", tx.amount)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (tx.type == "expense") ExpenseRed else IncomeGreen
            )
        }
    }
}

@Composable
private fun StatsEmptyState(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.BarChart, contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f))
            Spacer(Modifier.height(16.dp))
            Text("暂无账单数据",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.35f))
        }
    }
}

private fun statSourceColor(source: String): Color = when (source) {
    "wechat" -> WechatGreen
    "alipay" -> AlipayBlue
    else     -> Color(0xFF9E9E9E)
}
private fun statSourceIcon(source: String): ImageVector = when (source) {
    "wechat" -> Icons.Filled.Chat
    "alipay" -> Icons.Filled.AccountBalance
    else     -> Icons.Filled.Payments
}
private fun statSourceName(source: String): String = when (source) {
    "wechat" -> "微信支付"
    "alipay" -> "支付宝"
    else     -> "其他支付"
}
