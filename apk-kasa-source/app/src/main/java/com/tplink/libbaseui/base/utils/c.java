package com.tplink.libbaseui.base.utils;

import android.content.Context;

/* JADX INFO: compiled from: CommonDPUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static int a(Context context, float f11) {
        if (context == null) {
            return 0;
        }
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
