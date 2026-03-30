package com.tplink.libtpappcommonmedia.utils;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class FdSanitizer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f68052a = "FdSanitizer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f68053b = true;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            System.loadLibrary("fdsan-lib");
        }
    }

    private static void a(String tag, String msg) {
        if (f68053b) {
            Log.d(tag, msg);
        }
    }

    public static void b(int level) {
        if (Build.VERSION.SDK_INT >= 29) {
            int fdSanErrorLevelNative = getFdSanErrorLevelNative();
            String str = f68052a;
            a(str, "fdSan error l1 " + fdSanErrorLevelNative);
            a(str, "fdSan error l2 " + setFdSanErrorLevelNative(level));
            a(str, "fdSan error l3 " + getFdSanErrorLevelNative());
        }
    }

    private static native int getFdSanErrorLevelNative();

    private static native int setFdSanErrorLevelNative(int level);
}
