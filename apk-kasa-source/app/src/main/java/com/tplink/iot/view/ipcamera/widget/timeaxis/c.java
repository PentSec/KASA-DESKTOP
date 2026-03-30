package com.tplink.iot.view.ipcamera.widget.timeaxis;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: compiled from: TimeAxisUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static int a(float f11, Context context) {
        return (int) TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    public static int[] b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    public static boolean c(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static int d(int i11, Context context) {
        return (int) TypedValue.applyDimension(2, i11, context.getResources().getDisplayMetrics());
    }
}
