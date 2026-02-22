package com.ebill.app.ui.statistics;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/ebill/app/ui/statistics/StatisticsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_period", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ebill/app/ui/statistics/StatsPeriod;", "repository", "Lcom/ebill/app/data/repository/TransactionRepository;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/ebill/app/ui/statistics/StatisticsUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "setPeriod", "", "period", "app_debug"})
public final class StatisticsViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.ebill.app.data.repository.TransactionRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.ebill.app.ui.statistics.StatsPeriod> _period = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.ebill.app.ui.statistics.StatisticsUiState> uiState = null;
    
    public StatisticsViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.ebill.app.ui.statistics.StatisticsUiState> getUiState() {
        return null;
    }
    
    public final void setPeriod(@org.jetbrains.annotations.NotNull()
    com.ebill.app.ui.statistics.StatsPeriod period) {
    }
}