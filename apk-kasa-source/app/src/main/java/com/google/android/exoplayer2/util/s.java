package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f6667a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6668b = true;

    private static String a(String message, @Nullable Throwable throwable) {
        String strE = e(throwable);
        if (TextUtils.isEmpty(strE)) {
            return message;
        }
        String strValueOf = String.valueOf(message);
        String strReplace = strE.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 4 + String.valueOf(strReplace).length());
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace);
        sb2.append('\n');
        return sb2.toString();
    }

    public static void b(String tag, String message) {
        if (f6667a == 0) {
            Log.d(tag, message);
        }
    }

    public static void c(String tag, String message) {
        if (f6667a <= 3) {
            Log.e(tag, message);
        }
    }

    public static void d(String tag, String message, @Nullable Throwable throwable) {
        c(tag, a(message, throwable));
    }

    @Nullable
    public static String e(@Nullable Throwable throwable) {
        if (throwable == null) {
            return null;
        }
        return g(throwable) ? "UnknownHostException (no network)" : !f6668b ? throwable.getMessage() : Log.getStackTraceString(throwable).trim().replace("\t", "    ");
    }

    public static void f(String tag, String message) {
        if (f6667a <= 1) {
            Log.i(tag, message);
        }
    }

    private static boolean g(@Nullable Throwable throwable) {
        while (throwable != null) {
            if (throwable instanceof UnknownHostException) {
                return true;
            }
            throwable = throwable.getCause();
        }
        return false;
    }

    public static void h(String tag, String message) {
        if (f6667a <= 2) {
            Log.w(tag, message);
        }
    }

    public static void i(String tag, String message, @Nullable Throwable throwable) {
        h(tag, a(message, throwable));
    }
}
