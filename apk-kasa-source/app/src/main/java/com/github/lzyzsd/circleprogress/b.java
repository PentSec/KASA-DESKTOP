package com.github.lzyzsd.circleprogress;

import android.content.res.Resources;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static float a(Resources resources, float f11) {
        return (f11 * resources.getDisplayMetrics().density) + 0.5f;
    }

    public static float b(Resources resources, float f11) {
        return f11 * resources.getDisplayMetrics().scaledDensity;
    }
}
