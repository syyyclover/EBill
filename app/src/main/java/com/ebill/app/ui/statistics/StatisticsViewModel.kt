package com.ebill.app.ui.statistics

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ebill.app.data.db.AppDatabase
import com.ebill.app.data.db.TransactionEntity
import com.ebill.app.data.repository.TransactionRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class StatsPeriod { MONTH, YEAR }

data class StatisticsUiState(
    val period: StatsPeriod = StatsPeriod.MONTH,
    val transactions: List<TransactionEntity> = emptyList(),
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val isLoading: Boolean = true
)

class StatisticsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TransactionRepository(AppDatabase.getDatabase(application))
    private val _period = MutableStateFlow(StatsPeriod.MONTH)

    val uiState: StateFlow<StatisticsUiState> = _period.flatMapLatest { period ->
        when (period) {
            StatsPeriod.MONTH -> combine(
                repository.getMonthTransactions(),
                repository.getMonthIncome(),
                repository.getMonthExpense()
            ) { txs, income, expense ->
                StatisticsUiState(
                    period = period,
                    transactions = txs,
                    totalIncome = income ?: 0.0,
                    totalExpense = expense ?: 0.0,
                    isLoading = false
                )
            }
            StatsPeriod.YEAR -> combine(
                repository.getYearTransactions(),
                repository.getYearIncome(),
                repository.getYearExpense()
            ) { txs, income, expense ->
                StatisticsUiState(
                    period = period,
                    transactions = txs,
                    totalIncome = income ?: 0.0,
                    totalExpense = expense ?: 0.0,
                    isLoading = false
                )
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StatisticsUiState()
    )

    fun setPeriod(period: StatsPeriod) {
        _period.value = period
    }
}
