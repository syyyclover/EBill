package com.ebill.app.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\'J\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\'J \u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\'J \u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\'J$\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\'J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\b2\u0006\u0010\n\u001a\u00020\u000bH\'J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\b2\u0006\u0010\u0015\u001a\u00020\u000bH\'J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0015\u001a\u00020\u000bH\'J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0015\u001a\u00020\u000bH\'J\u0016\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u001a"}, d2 = {"Lcom/ebill/app/data/db/TransactionDao;", "", "delete", "", "transaction", "Lcom/ebill/app/data/db/TransactionEntity;", "(Lcom/ebill/app/data/db/TransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMonthExpense", "Lkotlinx/coroutines/flow/Flow;", "", "startOfMonth", "", "getMonthIncome", "getTodayExpense", "startOfDay", "endOfDay", "getTodayIncome", "getTransactionsByDay", "", "getTransactionsByMonth", "getTransactionsByYear", "startOfYear", "getYearExpense", "getYearIncome", "insert", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.ebill.app.data.db.TransactionEntity transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.ebill.app.data.db.TransactionEntity transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.ebill.app.data.db.TransactionEntity transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE timestamp >= :startOfDay AND timestamp < :endOfDay ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ebill.app.data.db.TransactionEntity>> getTransactionsByDay(long startOfDay, long endOfDay);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE timestamp >= :startOfMonth ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ebill.app.data.db.TransactionEntity>> getTransactionsByMonth(long startOfMonth);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE timestamp >= :startOfYear ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ebill.app.data.db.TransactionEntity>> getTransactionsByYear(long startOfYear);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'income\' AND timestamp >= :startOfDay AND timestamp < :endOfDay")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getTodayIncome(long startOfDay, long endOfDay);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'expense\' AND timestamp >= :startOfDay AND timestamp < :endOfDay")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getTodayExpense(long startOfDay, long endOfDay);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'income\' AND timestamp >= :startOfMonth")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getMonthIncome(long startOfMonth);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'expense\' AND timestamp >= :startOfMonth")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getMonthExpense(long startOfMonth);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'income\' AND timestamp >= :startOfYear")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getYearIncome(long startOfYear);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE type = \'expense\' AND timestamp >= :startOfYear")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getYearExpense(long startOfYear);
}