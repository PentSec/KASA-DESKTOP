package com.google.common.math;

import java.math.RoundingMode;

/* JADX INFO: compiled from: DoubleMath.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f7864a = Math.log(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final double[] f7865b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: com.google.common.math.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DoubleMath.java */
    static /* synthetic */ class C0158a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7866a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f7866a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7866a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7866a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7866a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7866a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7866a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7866a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7866a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static boolean a(double x11) {
        return b.c(x11) && (x11 == 0.0d || 52 - Long.numberOfTrailingZeros(b.b(x11)) <= Math.getExponent(x11));
    }

    static double b(double x11, RoundingMode mode) {
        if (!b.c(x11)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (C0158a.f7866a[mode.ordinal()]) {
            case 1:
                f.e(a(x11));
                return x11;
            case 2:
                return (x11 >= 0.0d || a(x11)) ? x11 : ((long) x11) - 1;
            case 3:
                return (x11 <= 0.0d || a(x11)) ? x11 : ((long) x11) + 1;
            case 4:
                return x11;
            case 5:
                if (a(x11)) {
                    return x11;
                }
                return ((long) x11) + ((long) (x11 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(x11);
            case 7:
                double dRint = Math.rint(x11);
                return Math.abs(x11 - dRint) == 0.5d ? x11 + Math.copySign(0.5d, x11) : dRint;
            case 8:
                double dRint2 = Math.rint(x11);
                return Math.abs(x11 - dRint2) == 0.5d ? x11 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    public static long c(double x11, RoundingMode mode) {
        double dB = b(x11, mode);
        f.a(((-9.223372036854776E18d) - dB < 1.0d) & (dB < 9.223372036854776E18d), x11, mode);
        return (long) dB;
    }
}
