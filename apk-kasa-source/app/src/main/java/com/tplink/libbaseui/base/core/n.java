package com.tplink.libbaseui.base.core;

import android.content.Context;
import android.util.Log;
import java.lang.Thread;

/* JADX INFO: compiled from: CrashHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class n implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static n f64165b = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f64166a;

    private n() {
    }

    public static n a() {
        return f64165b;
    }

    public void b(Context context) {
        this.f64166a = context;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        try {
            qb0.a.e("Code stack: \n" + Log.getStackTraceString(th2));
            Thread.sleep(1000L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
