package com.ebill.app.ui.statistics;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u000bH\u00c6\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!"}, d2 = {"Lcom/ebill/app/ui/statistics/StatisticsUiState;", "", "period", "Lcom/ebill/app/ui/statistics/StatsPeriod;", "transactions", "", "Lcom/ebill/app/data/db/TransactionEntity;", "totalIncome", "", "totalExpense", "isLoading", "", "(Lcom/ebill/app/ui/statistics/StatsPeriod;Ljava/util/List;DDZ)V", "()Z", "getPeriod", "()Lcom/ebill/app/ui/statistics/StatsPeriod;", "getTotalExpense", "()D", "getTotalIncome", "getTransactions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class StatisticsUiState {
    @org.jetbrains.annotations.NotNull()
    private final com.ebill.app.ui.statistics.StatsPeriod period = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.ebill.app.data.db.TransactionEntity> transactions = null;
    private final double totalIncome = 0.0;
    private final double totalExpense = 0.0;
    private final boolean isLoading = false;
    
    public StatisticsUiState(@org.jetbrains.annotations.NotNull()
    com.ebill.app.ui.statistics.StatsPeriod period, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ebill.app.data.db.TransactionEntity> transactions, double totalIncome, double totalExpense, boolean isLoading) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ebill.app.ui.statistics.StatsPeriod getPeriod() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ebill.app.data.db.TransactionEntity> getTransactions() {
        return null;
    }
    
    public final double getTotalIncome() {
        return 0.0;
    }
    
    public final double getTotalExpense() {
        return 0.0;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public StatisticsUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ebill.app.ui.statistics.StatsPeriod component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ebill.app.data.db.TransactionEntity> component2() {
        return null;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ebill.app.ui.statistics.StatisticsUiState copy(@org.jetbrains.annotations.NotNull()
    com.ebill.app.ui.statistics.StatsPeriod period, @org.jetbrains.annotations.NotNull()
    java.util.List<com.ebill.app.data.db.TransactionEntity> transactions, double totalIncome, double totalExpense, boolean isLoading) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}