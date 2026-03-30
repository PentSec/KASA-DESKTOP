package com.google.common.primitives;

import com.google.common.base.l;

/* JADX INFO: compiled from: UnsignedInts.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static int a(int a11, int b11) {
        return Ints.d(c(a11), c(b11));
    }

    public static int b(int dividend, int divisor) {
        return (int) (f(dividend) / f(divisor));
    }

    static int c(int value) {
        return value ^ Integer.MIN_VALUE;
    }

    public static int d(String string, int radix) {
        l.r(string);
        long j11 = Long.parseLong(string, radix);
        if ((4294967295L & j11) == j11) {
            return (int) j11;
        }
        throw new NumberFormatException("Input " + string + " in base " + radix + " is not in the range of an unsigned integer");
    }

    public static int e(int dividend, int divisor) {
        return (int) (f(dividend) % f(divisor));
    }

    public static long f(int value) {
        return ((long) value) & 4294967295L;
    }

    public static String g(int x11, int radix) {
        return Long.toString(((long) x11) & 4294967295L, radix);
    }
}
