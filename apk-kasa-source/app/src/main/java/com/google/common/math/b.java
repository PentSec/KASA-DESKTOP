package com.google.common.math;

import com.google.common.base.l;

/* JADX INFO: compiled from: DoubleUtils.java */
/* JADX INFO: loaded from: classes2.dex */
final class b {
    static double a(double value) {
        l.d(!Double.isNaN(value));
        return Math.max(value, 0.0d);
    }

    static long b(double d11) {
        l.e(c(d11), "not a normal value");
        int exponent = Math.getExponent(d11);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d11) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    static boolean c(double d11) {
        return Math.getExponent(d11) <= 1023;
    }
}
