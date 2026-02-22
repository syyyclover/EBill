package com.ebill.app.ui.statistics;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a.\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0003\u001a\u0012\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007\u001a\u0012\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\rH\u0003\u001a\u0010\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0003H\u0003\u001a \u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0003H\u0003\u001a \u0010\u001b\u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d2\b\b\u0002\u0010\f\u001a\u00020\rH\u0003\u001a\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010!\u001a\u0010\u0010\"\u001a\u00020#2\u0006\u0010 \u001a\u00020\bH\u0002\u001a\u0010\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0002\u00a8\u0006%"}, d2 = {"PeriodSelector", "", "selected", "Lcom/ebill/app/ui/statistics/StatsPeriod;", "onSelect", "Lkotlin/Function1;", "PeriodTab", "text", "", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "StatTransactionCard", "tx", "Lcom/ebill/app/data/db/TransactionEntity;", "StatisticsScreen", "viewModel", "Lcom/ebill/app/ui/statistics/StatisticsViewModel;", "StatsEmptyState", "StatsHeader", "period", "SummaryBanner", "income", "", "expense", "TransactionsList", "transactions", "", "statSourceColor", "Landroidx/compose/ui/graphics/Color;", "source", "(Ljava/lang/String;)J", "statSourceIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "statSourceName", "app_debug"})
public final class StatisticsScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void StatisticsScreen(@org.jetbrains.annotations.NotNull()
    com.ebill.app.ui.statistics.StatisticsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatsHeader(com.ebill.app.ui.statistics.StatsPeriod period) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PeriodSelector(com.ebill.app.ui.statistics.StatsPeriod selected, kotlin.jvm.functions.Function1<? super com.ebill.app.ui.statistics.StatsPeriod, kotlin.Unit> onSelect) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PeriodTab(java.lang.String text, boolean selected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SummaryBanner(double income, double expense, com.ebill.app.ui.statistics.StatsPeriod period) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TransactionsList(java.util.List<com.ebill.app.data.db.TransactionEntity> transactions, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatTransactionCard(com.ebill.app.data.db.TransactionEntity tx) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatsEmptyState(androidx.compose.ui.Modifier modifier) {
    }
    
    private static final long statSourceColor(java.lang.String source) {
        return 0L;
    }
    
    private static final androidx.compose.ui.graphics.vector.ImageVector statSourceIcon(java.lang.String source) {
        return null;
    }
    
    private static final java.lang.String statSourceName(java.lang.String source) {
        return null;
    }
}