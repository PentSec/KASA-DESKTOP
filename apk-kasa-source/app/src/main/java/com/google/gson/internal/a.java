package com.google.gson.internal;

/* JADX INFO: compiled from: $Gson$Preconditions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static void a(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T b(T t11) {
        t11.getClass();
        return t11;
    }
}
