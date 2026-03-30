package com.tplink.libbaseui.base.utils;

import android.content.Context;

/* JADX INFO: compiled from: ResUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f64264a;

    public static int a(int i11) {
        return f64264a.getResources().getColor(i11);
    }

    public static String b(int i11) {
        return f64264a.getString(i11);
    }

    public static String c(int i11, Object... objArr) {
        return f64264a.getString(i11, objArr);
    }

    public static String[] d(int i11) {
        return f64264a.getResources().getStringArray(i11);
    }

    public static final void e(Context context) {
        f64264a = context;
    }
}
