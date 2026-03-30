package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Assertions.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(boolean expression) {
        if (!expression) {
            throw new IllegalArgumentException();
        }
    }

    public static void b(boolean expression, Object errorMessage) {
        if (!expression) {
            throw new IllegalArgumentException(String.valueOf(errorMessage));
        }
    }

    public static int c(int index, int start, int limit) {
        if (index < start || index >= limit) {
            throw new IndexOutOfBoundsException();
        }
        return index;
    }

    public static String d(@Nullable String string) {
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException();
        }
        return string;
    }

    public static <T> T e(@Nullable T reference) {
        reference.getClass();
        return reference;
    }

    public static <T> T f(@Nullable T reference, Object errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(String.valueOf(errorMessage));
    }

    public static void g(boolean expression) {
        if (!expression) {
            throw new IllegalStateException();
        }
    }

    public static void h(boolean expression, Object errorMessage) {
        if (!expression) {
            throw new IllegalStateException(String.valueOf(errorMessage));
        }
    }

    public static <T> T i(@Nullable T reference) {
        if (reference != null) {
            return reference;
        }
        throw new IllegalStateException();
    }

    public static <T> T j(@Nullable T reference, Object errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw new IllegalStateException(String.valueOf(errorMessage));
    }
}
