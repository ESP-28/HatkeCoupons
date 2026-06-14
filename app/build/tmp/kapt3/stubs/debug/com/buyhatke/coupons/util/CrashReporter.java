package com.buyhatke.coupons.util;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Writes unhandled crash stack traces to the app's external files directory.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u0011\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/buyhatke/coupons/util/CrashReporter;", "", "()V", "CRASH_DIR", "", "DATE_FORMAT", "Ljava/text/SimpleDateFormat;", "TAG", "getCrashDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "hasPendingCrashLog", "", "install", "", "readAndClearLatestCrashLog", "writeCrashLog", "thread", "Ljava/lang/Thread;", "throwable", "", "app_debug"})
public final class CrashReporter {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CrashReporter";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CRASH_DIR = "crashes";
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat DATE_FORMAT = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.util.CrashReporter INSTANCE = null;
    
    private CrashReporter() {
        super();
    }
    
    public final void install(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean hasPendingCrashLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String readAndClearLatestCrashLog(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    private final void writeCrashLog(android.content.Context context, java.lang.Thread thread, java.lang.Throwable throwable) {
    }
    
    private final java.io.File getCrashDir(android.content.Context context) {
        return null;
    }
}