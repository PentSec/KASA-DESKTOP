package com.airbnb.lottie;

import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2275a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2276b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f2277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long[] f2278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f2279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f2280f;

    public static void a(String str) {
        if (f2276b) {
            int i11 = f2279e;
            if (i11 == 20) {
                f2280f++;
                return;
            }
            f2277c[i11] = str;
            f2278d[i11] = System.nanoTime();
            TraceCompat.beginSection(str);
            f2279e++;
        }
    }

    public static float b(String str) {
        int i11 = f2280f;
        if (i11 > 0) {
            f2280f = i11 - 1;
            return 0.0f;
        }
        if (!f2276b) {
            return 0.0f;
        }
        int i12 = f2279e - 1;
        f2279e = i12;
        if (i12 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f2277c[i12])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f2278d[f2279e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f2277c[f2279e] + ".");
    }
}
