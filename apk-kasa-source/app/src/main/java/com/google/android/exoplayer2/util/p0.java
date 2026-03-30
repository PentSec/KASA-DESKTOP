package com.google.android.exoplayer2.util;

import android.os.Trace;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: TraceUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public static void a(String sectionName) {
        if (s0.f6669a >= 18) {
            b(sectionName);
        }
    }

    @RequiresApi(18)
    private static void b(String sectionName) {
        Trace.beginSection(sectionName);
    }

    public static void c() {
        if (s0.f6669a >= 18) {
            d();
        }
    }

    @RequiresApi(18)
    private static void d() {
        Trace.endSection();
    }
}
