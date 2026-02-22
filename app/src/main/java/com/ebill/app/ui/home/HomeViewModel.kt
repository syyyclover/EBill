package com.ebill.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ebill.app.data.db.AppDatabase
import com.ebill.app.data.db.TransactionEntity
import com.ebill.app.data.repository.TransactionRepository
import com.ebill.app.parser.AIParser
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// ── Voice 状态机 ──────────────────────────────────────────────────────────────
sealed class VoiceState {
    object Idle : VoiceState()
    data class Processing(val spokenText: String) : VoiceState()
    data class Parsed(
        val spokenText: String,
        val amount: Double?,
        val type: String?,
        val source: String?,
        val note: String?
    ) : VoiceState()
    data class Error(val spokenText: String) : VoiceState()
}

data class HomeUiState(
    val todayTransactions: List<TransactionEntity> = emptyList(),
    val todayIncome: Double = 0.0,
    val todayExpense: Double = 0.0,
    val isLoading: Boolean = true
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TransactionRepository(AppDatabase.getDatabase(application))

    val uiState: StateFlow<HomeUiState> = combine(
        repository.getTodayTransactions(),
        repository.getTodayIncome(),
        repository.getTodayExpense()
    ) { txs, income, expense ->
        HomeUiState(
            todayTransactions = txs,
            todayIncome       = income ?: 0.0,
            todayExpense      = expense ?: 0.0,
            isLoading         = false
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    private val _voiceState = MutableStateFlow<VoiceState>(VoiceState.Idle)
    val voiceState: StateFlow<VoiceState> = _voiceState.asStateFlow()

    // ── CRUD ─────────────────────────────────────────────────────────────────

    fun deleteTransaction(tx: TransactionEntity) {
        viewModelScope.launch { repository.deleteTransaction(tx) }
    }

    fun updateTransaction(tx: TransactionEntity) {
        viewModelScope.launch { repository.updateTransaction(tx) }
    }

    fun addTransaction(amount: Double, type: String, source: String, note: String) {
        viewModelScope.launch {
            repository.insertTransaction(
                TransactionEntity(
                    amount   = amount,
                    type     = type,
                    source   = source,
                    note     = note.take(6),
                    parsedBy = "manual"
                )
            )
        }
    }

    // ── 语音解析 ──────────────────────────────────────────────────────────────

    fun processVoiceText(spokenText: String) {
        if (spokenText.isBlank()) return
        viewModelScope.launch {
            _voiceState.value = VoiceState.Processing(spokenText)
            val bill = AIParser.parseFromVoice(spokenText)
            _voiceState.value = if (bill != null) {
                VoiceState.Parsed(
                    spokenText = spokenText,
                    amount     = bill.amount,
                    type       = bill.type,
                    source     = bill.source,
                    note       = bill.note
                )
            } else {
                VoiceState.Error(spokenText)
            }
        }
    }

    fun confirmVoiceBill(amount: Double, type: String, source: String, note: String, spokenText: String) {
        viewModelScope.launch {
            repository.insertTransaction(
                TransactionEntity(
                    amount      = amount,
                    type        = type,
                    source      = source,
                    note        = note.take(6),
                    description = spokenText.take(200),
                    parsedBy    = "voice"
                )
            )
            _voiceState.value = VoiceState.Idle
        }
    }

    fun dismissVoiceDialog() {
        _voiceState.value = VoiceState.Idle
    }
}
