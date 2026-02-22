package com.ebill.app.parser;

/**
 * 本地正则解析器（主力，v1.1.0 重写）
 *
 * 策略：
 * 1. 提取金额（¥/￥符号 或 数字+元）
 * 2. 根据上下文关键词判断收/支类型
 * 3. 根据包名/关键词判断来源
 *
 * 相比 v1.0 纯结构匹配，此方案对不同格式的通知鲁棒性更强。
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/ebill/app/parser/RegexParser;", "", "()V", "AMOUNT_PATTERNS", "", "Lkotlin/text/Regex;", "EXPENSE_KEYWORDS", "", "INCOME_KEYWORDS", "detectSource", "packageName", "text", "extractAmount", "", "(Ljava/lang/String;)Ljava/lang/Double;", "parse", "Lcom/ebill/app/parser/ParsedBill;", "title", "content", "app_debug"})
public final class RegexParser {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.text.Regex> AMOUNT_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> EXPENSE_KEYWORDS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> INCOME_KEYWORDS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.ebill.app.parser.RegexParser INSTANCE = null;
    
    private RegexParser() {
        super();
    }
    
    /**
     * @return ParsedBill，解析失败时返回 null（交由 AI 兜底）
     */
    @org.jetbrains.annotations.Nullable()
    public final com.ebill.app.parser.ParsedBill parse(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String content) {
        return null;
    }
    
    private final java.lang.Double extractAmount(java.lang.String text) {
        return null;
    }
    
    private final java.lang.String detectSource(java.lang.String packageName, java.lang.String text) {
        return null;
    }
}