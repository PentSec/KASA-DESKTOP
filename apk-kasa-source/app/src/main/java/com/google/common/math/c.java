package com.google.common.math;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.PlaybackException;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;

/* JADX INFO: compiled from: IntMath.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f7867a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f7868b = {1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f7869c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f7870d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static int[] f7871e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, BR.speedTagVisible, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: compiled from: IntMath.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7872a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f7872a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7872a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7872a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7872a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7872a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7872a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7872a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7872a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static int a(int a11, int b11) {
        long j11 = ((long) a11) + ((long) b11);
        int i11 = (int) j11;
        f.b(j11 == ((long) i11), "checkedAdd", a11, b11);
        return i11;
    }

    public static int b(int a11, int b11) {
        long j11 = ((long) a11) * ((long) b11);
        int i11 = (int) j11;
        f.b(j11 == ((long) i11), "checkedMultiply", a11, b11);
        return i11;
    }

    public static boolean c(int x11) {
        return (x11 > 0) & ((x11 & (x11 + (-1))) == 0);
    }

    static int d(int x11, int y11) {
        return (~(~(x11 - y11))) >>> 31;
    }

    public static int e(int x11, RoundingMode mode) {
        f.d("x", x11);
        switch (a.f7872a[mode.ordinal()]) {
            case 1:
                f.e(c(x11));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(x11 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(x11);
                return (31 - iNumberOfLeadingZeros) + d((-1257966797) >>> iNumberOfLeadingZeros, x11);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(x11);
    }

    public static int f(int a11, int b11) {
        return Ints.k(((long) a11) + ((long) b11));
    }
}
