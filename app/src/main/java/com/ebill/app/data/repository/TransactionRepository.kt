package com.ebill.app.data.repository

import com.ebill.app.data.db.AppDatabase
import com.ebill.app.data.db.TransactionEntity
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class TransactionRepository(private val database: AppDatabase) {

    fun getTodayTransactions(): Flow<List<TransactionEntity>> {
        val (start, end) = getTodayRange()
        return database.transactionDao().getTransactionsByDay(start, end)
    }

    fun getMonthTransactions(): Flow<List<TransactionEntity>> =
        database.transactionDao().getTransactionsByMonth(getStartOfMonth())

    fun getYearTransactions(): Flow<List<TransactionEntity>> =
        database.transactionDao().getTransactionsByYear(getStartOfYear())

    fun getTodayIncome(): Flow<Double?> {
        val (start, end) = getTodayRange()
        return database.transactionDao().getTodayIncome(start, end)
    }

    fun getTodayExpense(): Flow<Double?> {
        val (start, end) = getTodayRange()
        return database.transactionDao().getTodayExpense(start, end)
    }

    fun getMonthIncome(): Flow<Double?> = database.transactionDao().getMonthIncome(getStartOfMonth())
    fun getMonthExpense(): Flow<Double?> = database.transactionDao().getMonthExpense(getStartOfMonth())
    fun getYearIncome(): Flow<Double?> = database.transactionDao().getYearIncome(getStartOfYear())
    fun getYearExpense(): Flow<Double?> = database.transactionDao().getYearExpense(getStartOfYear())

    suspend fun insertTransaction(transaction: TransactionEntity): Long =
        database.transactionDao().insert(transaction)

    suspend fun updateTransaction(transaction: TransactionEntity) =
        database.transactionDao().update(transaction)

    suspend fun deleteTransaction(transaction: TransactionEntity) =
        database.transactionDao().delete(transaction)

    private fun getTodayRange(): Pair<Long, Long> {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }
        val start = cal.timeInMillis
        cal.add(Calendar.DAY_OF_MONTH, 1)
        return Pair(start, cal.timeInMillis)
    }

    private fun getStartOfMonth(): Long = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH, 1); set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
    }.timeInMillis

    private fun getStartOfYear(): Long = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_YEAR, 1); set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
    }.timeInMillis
}
