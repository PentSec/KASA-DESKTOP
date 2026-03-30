package com.google.android.exoplayer2.ui;

import android.graphics.Color;
import androidx.annotation.ColorInt;

/* JADX INFO: compiled from: HtmlUtils.java */
/* JADX INFO: loaded from: classes.dex */
final class f {
    public static String a(String className) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(className).length() + 5 + String.valueOf(className).length());
        sb2.append(".");
        sb2.append(className);
        sb2.append(",.");
        sb2.append(className);
        sb2.append(" *");
        return sb2.toString();
    }

    public static String b(@ColorInt int color) {
        return com.google.android.exoplayer2.util.s0.B("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(color)), Integer.valueOf(Color.green(color)), Integer.valueOf(Color.blue(color)), Double.valueOf(((double) Color.alpha(color)) / 255.0d));
    }
}
