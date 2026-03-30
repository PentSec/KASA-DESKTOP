package com.tplink.libbaseui.base.utils;

import android.content.Context;

/* JADX INFO: compiled from: DensityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static int a(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
