package io.netty.util.internal.shaded.org.jctools.util;

/* JADX INFO: loaded from: classes7.dex */
public final class RangeUtil {
    public static int checkGreaterThanOrEqual(int i11, int i12, String str) {
        if (i11 >= i12) {
            return i11;
        }
        throw new IllegalArgumentException(str + ": " + i11 + " (expected: >= " + i12 + ')');
    }

    public static int checkLessThan(int i11, int i12, String str) {
        if (i11 < i12) {
            return i11;
        }
        throw new IllegalArgumentException(str + ": " + i11 + " (expected: < " + i12 + ')');
    }

    public static int checkLessThanOrEqual(int i11, long j11, String str) {
        if (i11 <= j11) {
            return i11;
        }
        throw new IllegalArgumentException(str + ": " + i11 + " (expected: <= " + j11 + ')');
    }

    public static long checkPositive(long j11, String str) {
        if (j11 > 0) {
            return j11;
        }
        throw new IllegalArgumentException(str + ": " + j11 + " (expected: > 0)");
    }

    public static int checkPositiveOrZero(int i11, String str) {
        if (i11 >= 0) {
            return i11;
        }
        throw new IllegalArgumentException(str + ": " + i11 + " (expected: >= 0)");
    }
}
