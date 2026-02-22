package com.ebill.app.ui.home

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.IntOffset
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
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onRequestPermission: () -> Unit
) {
    val uiState      by viewModel.uiState.collectAsStateWithLifecycle()
    val voiceState   by viewModel.voiceState.collectAsStateWithLifecycle()

    // 对话框显示状态
    var showAddSheet     by remember { mutableStateOf(false) }
    var editingTx        by remember { mutableStateOf<TransactionEntity?>(null) }

    // 语音识别 launcher
    val speechLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val text = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull() ?: ""
            if (text.isNotBlank()) viewModel.processVoiceText(text)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HomeHeader(
            onAddClick   = { showAddSheet = true },
            onVoiceClick = {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-CN")
                    putExtra(RecognizerIntent.EXTRA_PROMPT, "说出支付信息，例如：买了杯咖啡花了35块")
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                }
                speechLauncher.launch(intent)
            }
        )

        SummarySection(income = uiState.todayIncome, expense = uiState.todayExpense)

        when {
            uiState.isLoading -> Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            uiState.todayTransactions.isEmpty() ->
                EmptyState(modifier = Modifier.weight(1f))

            else -> TransactionsList(
                transactions = uiState.todayTransactions,
                onEdit   = { editingTx = it },
                onDelete = viewModel::deleteTransaction,
                modifier = Modifier.weight(1f)
            )
        }
    }

    // ── 手动添加 BottomSheet ──────────────────────────────────────────────────
    if (showAddSheet) {
        AddEditBottomSheet(
            transaction = null,
            onDismiss   = { showAddSheet = false },
            onSave      = { amount, type, source, note ->
                viewModel.addTransaction(amount, type, source, note)
                showAddSheet = false
            }
        )
    }

    // ── 编辑 BottomSheet ──────────────────────────────────────────────────────
    editingTx?.let { tx ->
        AddEditBottomSheet(
            transaction = tx,
            onDismiss   = { editingTx = null },
            onSave      = { amount, type, source, note ->
                viewModel.updateTransaction(tx.copy(amount = amount, type = type, source = source, note = note))
                editingTx = null
            },
            onDelete = {
                viewModel.deleteTransaction(tx)
                editingTx = null
            }
        )
    }

    // ── 语音结果对话框 ────────────────────────────────────────────────────────
    when (val vs = voiceState) {
        is VoiceState.Processing -> VoiceProcessingDialog(spokenText = vs.spokenText)
        is VoiceState.Parsed     -> VoiceResultDialog(
            state      = vs,
            onConfirm  = { amount, type, source, note ->
                viewModel.confirmVoiceBill(amount, type, source, note, vs.spokenText)
            },
            onDismiss  = viewModel::dismissVoiceDialog
        )
        is VoiceState.Error      -> VoiceErrorDialog(
            spokenText = vs.spokenText,
            onDismiss  = viewModel::dismissVoiceDialog
        )
        else -> {}
    }
}

// ─── Header ──────────────────────────────────────────────────────────────────

@Composable
private fun HomeHeader(onAddClick: () -> Unit, onVoiceClick: () -> Unit) {
    val dateStr = remember {
        SimpleDateFormat("M月d日  EEEE", Locale.CHINESE).format(Date())
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        Column(modifier = Modifier.align(Alignment.CenterStart)) {
            Text(
                "今日账单",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Text(
                dateStr,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f)
            )
        }
        // 右上角：语音 + 手动添加
        Row(
            modifier = Modifier.align(Alignment.TopEnd),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(onClick = onVoiceClick) {
                Icon(
                    Icons.Filled.Mic,
                    contentDescription = "语音记账",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = onAddClick) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.Add,
                        contentDescription = "手动添加",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

// ─── Summary ──────────────────────────────────────────────────────────────────

@Composable
private fun SummarySection(income: Double, expense: Double) {
    val net = income - expense

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AmountCard("收入", income, IncomeGreen, Icons.Filled.TrendingUp, Modifier.weight(1f))
        AmountCard("支出", expense, ExpenseRed, Icons.Filled.TrendingDown, Modifier.weight(1f))
    }

    if (income > 0 || expense > 0) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                .padding(horizontal = 20.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("净余", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                Spacer(Modifier.width(10.dp))
                Text(
                    "¥ ${String.format("%.2f", net)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (net >= 0) IncomeGreen else ExpenseRed
                )
            }
        }
    }
    Spacer(Modifier.height(4.dp))
}

@Composable
private fun AmountCard(
    label: String, amount: Double, color: Color,
    icon: ImageVector, modifier: Modifier = Modifier
) {
    val animated by animateFloatAsState(amount.toFloat(),
        spring(Spring.DampingRatioMediumBouncy), label = "amt")

    Card(
        modifier = modifier.padding(vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.10f)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(label, style = MaterialTheme.typography.labelMedium, color = color)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "¥ ${String.format("%.2f", animated)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

// ─── Empty State ──────────────────────────────────────────────────────────────

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Outlined.ReceiptLong, null,
                modifier = Modifier.size(72.dp),
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f))
            Spacer(Modifier.height(16.dp))
            Text("今日暂无账单", style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.35f))
            Spacer(Modifier.height(6.dp))
            Text("收到支付通知后将自动记录", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.25f))
        }
    }
}

// ─── Transaction List ─────────────────────────────────────────────────────────

@Composable
private fun TransactionsList(
    transactions: List<TransactionEntity>,
    onEdit: (TransactionEntity) -> Unit,
    onDelete: (TransactionEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("明细", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp))
        }
        items(transactions, key = { it.id }) { tx ->
            SwipeRevealItem(
                transaction = tx,
                onEdit   = { onEdit(tx) },
                onDelete = { onDelete(tx) }
            )
        }
        item { Spacer(Modifier.height(8.dp)) }
    }
}

// ─── Swipe Reveal (编辑 + 删除) ───────────────────────────────────────────────

@Composable
private fun SwipeRevealItem(
    transaction: TransactionEntity,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val revealWidthDp = 120.dp
    var rawOffsetX by remember { mutableFloatStateOf(0f) }
    val animatedOffset by animateFloatAsState(
        targetValue = rawOffsetX,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
        label = "swipe"
    )

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val revealPx = with(androidx.compose.ui.platform.LocalDensity.current) { revealWidthDp.toPx() }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clipToBounds()
        ) {
            // ── 背景：编辑 + 删除按钮 ──
            Row(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .width(revealWidthDp)
                    .padding(start = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 编辑
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .background(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                            RoundedCornerShape(14.dp)
                        )
                        .clickable { rawOffsetX = 0f; onEdit() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Edit, "编辑",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp))
                }
                // 删除
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .background(ExpenseRed.copy(alpha = 0.15f), RoundedCornerShape(14.dp))
                        .clickable { rawOffsetX = 0f; onDelete() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Delete, "删除",
                        tint = ExpenseRed,
                        modifier = Modifier.size(20.dp))
                }
            }

            // ── 前景：交易卡片 ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset { IntOffset(animatedOffset.roundToInt(), 0) }
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onDragEnd = {
                                rawOffsetX = if (rawOffsetX < -revealPx * 0.35f) -revealPx else 0f
                            },
                            onHorizontalDrag = { _, delta ->
                                rawOffsetX = (rawOffsetX + delta).coerceIn(-revealPx, 0f)
                            }
                        )
                    }
            ) {
                TransactionCard(tx = transaction)
            }
        }
    }
}

// ─── Transaction Card ─────────────────────────────────────────────────────────

@Composable
private fun TransactionCard(tx: TransactionEntity) {
    val time = remember(tx.timestamp) {
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(tx.timestamp))
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 来源图标
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(sourceColor(tx.source).copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(sourceIcon(tx.source), null,
                    tint = sourceColor(tx.source),
                    modifier = Modifier.size(22.dp))
            }

            Spacer(Modifier.width(14.dp))

            // 中间：来源名 + 备注（若有） + 时间
            Column(Modifier.weight(1f)) {
                Text(
                    sourceName(tx.source),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (tx.note.isNotBlank()) {
                    Text(
                        tx.note,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.75f)
                    )
                }
                Text(
                    time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }

            // 右侧：金额 + 来源标签
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "${if (tx.type == "expense") "-" else "+"}¥${String.format("%.2f", tx.amount)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (tx.type == "expense") ExpenseRed else IncomeGreen
                )
                if (tx.parsedBy == "ai" || tx.parsedBy == "voice") {
                    Text(
                        if (tx.parsedBy == "voice") "语音" else "AI",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

// ─── Add / Edit BottomSheet ───────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddEditBottomSheet(
    transaction: TransactionEntity?,
    onDismiss: () -> Unit,
    onSave: (amount: Double, type: String, source: String, note: String) -> Unit,
    onDelete: (() -> Unit)? = null
) {
    val isEdit = transaction != null

    var amountText by remember { mutableStateOf(transaction?.amount?.let { "%.2f".format(it) } ?: "") }
    var type       by remember { mutableStateOf(transaction?.type ?: "expense") }
    var source     by remember { mutableStateOf(transaction?.source ?: "other") }
    var note       by remember { mutableStateOf(transaction?.note ?: "") }
    var amountError by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            // 标题
            Text(
                if (isEdit) "编辑账单" else "添加账单",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // 金额输入
            OutlinedTextField(
                value = amountText,
                onValueChange = { amountText = it; amountError = false },
                label = { Text("金额") },
                leadingIcon = { Text("¥", style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 12.dp)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = amountError,
                supportingText = if (amountError) { { Text("请输入有效金额") } } else null,
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // 收支类型
            Text("类型", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("expense" to "支出", "income" to "收入").forEach { (v, label) ->
                    val selected = type == v
                    val color = if (v == "expense") ExpenseRed else IncomeGreen
                    FilterChip(
                        selected = selected,
                        onClick = { type = v },
                        label = { Text(label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = color.copy(alpha = 0.15f),
                            selectedLabelColor = color
                        )
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // 来源
            Text("来源", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    "wechat" to "微信",
                    "alipay" to "支付宝",
                    "other"  to "其他"
                ).forEach { (v, label) ->
                    val selected = source == v
                    val color = when (v) {
                        "wechat" -> WechatGreen
                        "alipay" -> AlipayBlue
                        else     -> MaterialTheme.colorScheme.secondary
                    }
                    FilterChip(
                        selected = selected,
                        onClick = { source = v },
                        label = { Text(label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = color.copy(alpha = 0.15f),
                            selectedLabelColor = color
                        )
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // 备注
            OutlinedTextField(
                value = note,
                onValueChange = { if (it.length <= 6) note = it },
                label = { Text("备注（可选，最多6字）") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                trailingIcon = {
                    Text("${note.length}/6",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.padding(end = 12.dp))
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            // 操作按钮
            if (isEdit && onDelete != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onDelete,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ExpenseRed),
                        border = BorderStroke(1.dp, ExpenseRed.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) { Text("删除") }
                    Button(
                        onClick = {
                            val amt = amountText.toDoubleOrNull()
                            if (amt == null || amt <= 0) { amountError = true; return@Button }
                            onSave(amt, type, source, note)
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(2f)
                    ) { Text("保存") }
                }
            } else {
                Button(
                    onClick = {
                        val amt = amountText.toDoubleOrNull()
                        if (amt == null || amt <= 0) { amountError = true; return@Button }
                        onSave(amt, type, source, note)
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("添加") }
            }
        }
    }
}

// ─── Voice Dialogs ────────────────────────────────────────────────────────────

@Composable
private fun VoiceProcessingDialog(spokenText: String) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text("AI 解析中") },
        text = {
            Column {
                Text(
                    "「$spokenText」",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(Modifier.height(16.dp))
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {}
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun VoiceResultDialog(
    state: VoiceState.Parsed,
    onConfirm: (Double, String, String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var amount  by remember { mutableStateOf(state.amount?.let { "%.2f".format(it) } ?: "") }
    var type    by remember { mutableStateOf(state.type ?: "expense") }
    var source  by remember { mutableStateOf(state.source ?: "other") }
    var note    by remember { mutableStateOf(state.note ?: "") }
    var amtErr  by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text("语音记账", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(
                "「${state.spokenText}」",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
            )
            Spacer(Modifier.height(20.dp))

            // 金额
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it; amtErr = false },
                label = { Text("金额") },
                leadingIcon = { Text("¥", modifier = Modifier.padding(start = 12.dp),
                    style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = amtErr,
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(14.dp))

            // 类型
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("expense" to "支出", "income" to "收入").forEach { (v, label) ->
                    val color = if (v == "expense") ExpenseRed else IncomeGreen
                    FilterChip(selected = type == v, onClick = { type = v }, label = { Text(label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = color.copy(alpha = 0.15f),
                            selectedLabelColor = color
                        ))
                }
            }

            Spacer(Modifier.height(14.dp))

            // 备注
            OutlinedTextField(
                value = note,
                onValueChange = { if (it.length <= 6) note = it },
                label = { Text("备注（AI 生成，可修改）") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                trailingIcon = {
                    Text("${note.length}/6", style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.padding(end = 12.dp))
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) { Text("取消") }
                Button(
                    onClick = {
                        val amt = amount.toDoubleOrNull()
                        if (amt == null || amt <= 0) { amtErr = true; return@Button }
                        onConfirm(amt, type, source, note)
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(2f)
                ) { Text("确认添加") }
            }
        }
    }
}

@Composable
private fun VoiceErrorDialog(spokenText: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Filled.Error, null, tint = ExpenseRed) },
        title = { Text("解析失败") },
        text = {
            Text(
                "无法从「$spokenText」中提取支付信息，请重新描述或手动添加。",
                style = MaterialTheme.typography.bodyMedium
            )
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("好的") }
        }
    )
}

// ─── Helpers ──────────────────────────────────────────────────────────────────

private fun sourceColor(source: String): Color = when (source) {
    "wechat" -> WechatGreen
    "alipay" -> AlipayBlue
    else     -> Color(0xFF9E9E9E)
}

private fun sourceIcon(source: String): ImageVector = when (source) {
    "wechat" -> Icons.Filled.Chat
    "alipay" -> Icons.Filled.AccountBalance
    else     -> Icons.Filled.Payments
}

private fun sourceName(source: String): String = when (source) {
    "wechat" -> "微信支付"
    "alipay" -> "支付宝"
    else     -> "其他支付"
}
