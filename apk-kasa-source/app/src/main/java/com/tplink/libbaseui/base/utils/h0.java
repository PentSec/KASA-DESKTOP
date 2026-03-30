package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.os.Vibrator;

/* JADX INFO: compiled from: VibrateUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class h0 {
    public static void a(Context context, long j11) {
        if (b()) {
            ((Vibrator) context.getSystemService("vibrator")).vibrate(j11);
        }
    }

    public static boolean b() {
        return r10.d.H0().B0();
    }

    public static void c(boolean z11) {
        r10.d.H0().Z1(z11);
    }

    public static void d(Context context, long j11) {
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j11);
    }
}
