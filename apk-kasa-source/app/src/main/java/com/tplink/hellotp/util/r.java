package com.tplink.hellotp.util;

import android.util.Log;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static void a(String str, String str2) {
        qb0.a.d(str, "[" + Thread.currentThread().getName() + "] " + str2);
    }

    public static void b(String str, String str2) {
        qb0.a.f(str, "[" + Thread.currentThread().getName() + "] " + str2);
    }

    public static void c(String str, String str2, Exception exc) {
        qb0.a.g(str, exc, "[" + Thread.currentThread().getName() + "] " + str2, new Object[0]);
    }

    public static String d(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    public static void e(String str, String str2) {
        qb0.a.k(str, "[" + Thread.currentThread().getName() + "] " + str2);
    }

    public static void f(String str, String str2) {
        qb0.a.o(str, "[" + Thread.currentThread().getName() + "] " + str2);
    }

    public static void g(String str, String str2) {
        qb0.a.q(str, "[" + Thread.currentThread().getName() + "] " + str2);
    }
}
