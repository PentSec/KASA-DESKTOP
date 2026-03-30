package pj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {
    public static void a(long[] jArr, int i11, long[] jArr2, int i12) {
        jArr2[i12 + 0] = jArr[i11 + 0];
        jArr2[i12 + 1] = jArr[i11 + 1];
        jArr2[i12 + 2] = jArr[i11 + 2];
        jArr2[i12 + 3] = jArr[i11 + 3];
        jArr2[i12 + 4] = jArr[i11 + 4];
        jArr2[i12 + 5] = jArr[i11 + 5];
        jArr2[i12 + 6] = jArr[i11 + 6];
        jArr2[i12 + 7] = jArr[i11 + 7];
        jArr2[i12 + 8] = jArr[i11 + 8];
    }

    public static long[] b() {
        return new long[9];
    }

    public static long[] c() {
        return new long[18];
    }

    public static boolean d(long[] jArr, long[] jArr2) {
        for (int i11 = 8; i11 >= 0; i11--) {
            if (jArr[i11] != jArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static long[] e(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 576) {
            throw new IllegalArgumentException();
        }
        long[] jArrB = b();
        int i11 = 0;
        while (bigInteger.signum() != 0) {
            jArrB[i11] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i11++;
        }
        return jArrB;
    }

    public static boolean f(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 9; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean g(long[] jArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static BigInteger h(long[] jArr) {
        byte[] bArr = new byte[72];
        for (int i11 = 0; i11 < 9; i11++) {
            long j11 = jArr[i11];
            if (j11 != 0) {
                org.bouncycastle.util.f.l(j11, bArr, (8 - i11) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }
}
