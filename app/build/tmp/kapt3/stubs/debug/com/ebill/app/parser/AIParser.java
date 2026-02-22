package com.ebill.app.parser;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J3\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u0001H\u000b0\u000eH\u0002\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004J(\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/ebill/app/parser/AIParser;", "", "()V", "API_KEY", "", "BASE_URL", "PAYMENT_HINTS", "", "client", "Lokhttp3/OkHttpClient;", "callApi", "T", "prompt", "transform", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "looksLikePayment", "", "text", "parse", "Lcom/ebill/app/parser/ParsedBill;", "packageName", "title", "content", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseFromVoice", "spokenText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AIParser {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String API_KEY = "sk-79fa09e0bbf6454b9eda1e44c94ed0f2";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL = "https://api.deepseek.com";
    @org.jetbrains.annotations.NotNull()
    private static final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> PAYMENT_HINTS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.ebill.app.parser.AIParser INSTANCE = null;
    
    private AIParser() {
        super();
    }
    
    public final boolean looksLikePayment(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object parse(@org.jetbrains.annotations.NotNull()
    java.lang.String packageName, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String content, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ebill.app.parser.ParsedBill> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object parseFromVoice(@org.jetbrains.annotations.NotNull()
    java.lang.String spokenText, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ebill.app.parser.ParsedBill> $completion) {
        return null;
    }
    
    private final <T extends java.lang.Object>T callApi(java.lang.String prompt, kotlin.jvm.functions.Function1<? super org.json.JSONObject, ? extends T> transform) {
        return null;
    }
}