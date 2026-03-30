package com.google.common.primitives;

import com.google.common.base.l;
import java.math.BigInteger;

/* JADX INFO: compiled from: UnsignedLongs.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: compiled from: UnsignedLongs.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final long[] f7903a = new long[37];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int[] f7904b = new int[37];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int[] f7905c = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i11 = 2; i11 <= 36; i11++) {
                long j11 = i11;
                f7903a[i11] = j.b(-1L, j11);
                f7904b[i11] = (int) j.e(-1L, j11);
                f7905c[i11] = bigInteger.toString(i11).length() - 1;
            }
        }

        static boolean a(long current, int digit, int radix) {
            if (current < 0) {
                return true;
            }
            long j11 = f7903a[radix];
            if (current < j11) {
                return false;
            }
            return current > j11 || digit > f7904b[radix];
        }
    }

    public static int a(long a11, long b11) {
        return Longs.c(c(a11), c(b11));
    }

    public static long b(long dividend, long divisor) {
        if (divisor < 0) {
            return a(dividend, divisor) < 0 ? 0L : 1L;
        }
        if (dividend >= 0) {
            return dividend / divisor;
        }
        long j11 = ((dividend >>> 1) / divisor) << 1;
        return j11 + ((long) (a(dividend - (j11 * divisor), divisor) < 0 ? 0 : 1));
    }

    private static long c(long a11) {
        return a11 ^ Long.MIN_VALUE;
    }

    public static long d(String string, int radix) {
        l.r(string);
        if (string.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (radix < 2 || radix > 36) {
            throw new NumberFormatException("illegal radix: " + radix);
        }
        int i11 = a.f7905c[radix] - 1;
        long j11 = 0;
        for (int i12 = 0; i12 < string.length(); i12++) {
            int iDigit = Character.digit(string.charAt(i12), radix);
            if (iDigit == -1) {
                throw new NumberFormatException(string);
            }
            if (i12 > i11 && a.a(j11, iDigit, radix)) {
                throw new NumberFormatException("Too large for unsigned long: " + string);
            }
            j11 = (j11 * ((long) radix)) + ((long) iDigit);
        }
        return j11;
    }

    public static long e(long dividend, long divisor) {
        if (divisor < 0) {
            return a(dividend, divisor) < 0 ? dividend : dividend - divisor;
        }
        if (dividend >= 0) {
            return dividend % divisor;
        }
        long j11 = dividend - ((((dividend >>> 1) / divisor) << 1) * divisor);
        if (a(j11, divisor) < 0) {
            divisor = 0;
        }
        return j11 - divisor;
    }

    public static String f(long x11) {
        return g(x11, 10);
    }

    public static String g(long x11, int radix) {
        l.f(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        if (x11 == 0) {
            return "0";
        }
        if (x11 > 0) {
            return Long.toString(x11, radix);
        }
        int i11 = 64;
        char[] cArr = new char[64];
        int i12 = radix - 1;
        if ((radix & i12) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(radix);
            do {
                i11--;
                cArr[i11] = Character.forDigit(((int) x11) & i12, radix);
                x11 >>>= iNumberOfTrailingZeros;
            } while (x11 != 0);
        } else {
            long jB = (radix & 1) == 0 ? (x11 >>> 1) / ((long) (radix >>> 1)) : b(x11, radix);
            long j11 = radix;
            int i13 = 63;
            cArr[63] = Character.forDigit((int) (x11 - (jB * j11)), radix);
            while (jB > 0) {
                i13--;
                cArr[i13] = Character.forDigit((int) (jB % j11), radix);
                jB /= j11;
            }
            i11 = i13;
        }
        return new String(cArr, i11, 64 - i11);
    }
}
