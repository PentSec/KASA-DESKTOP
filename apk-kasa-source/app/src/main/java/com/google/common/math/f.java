package com.google.common.math;

import java.math.RoundingMode;

/* JADX INFO: compiled from: MathPreconditions.java */
/* JADX INFO: loaded from: classes2.dex */
final class f {
    static void a(boolean condition, double input, RoundingMode mode) {
        if (condition) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + input + " and rounding mode " + mode);
    }

    static void b(boolean condition, String methodName, int a11, int b11) {
        if (condition) {
            return;
        }
        throw new ArithmeticException("overflow: " + methodName + "(" + a11 + ", " + b11 + ")");
    }

    static void c(boolean condition, String methodName, long a11, long b11) {
        if (condition) {
            return;
        }
        throw new ArithmeticException("overflow: " + methodName + "(" + a11 + ", " + b11 + ")");
    }

    static int d(String role, int x11) {
        if (x11 > 0) {
            return x11;
        }
        throw new IllegalArgumentException(role + " (" + x11 + ") must be > 0");
    }

    static void e(boolean condition) {
        if (!condition) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
