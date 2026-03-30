package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class a2 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] jArrP = pj0.g.p(bigInteger);
        n(jArrP, 0);
        return jArrP;
    }

    protected static void e(long[] jArr) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        jArr[0] = j11 ^ (j12 << 60);
        jArr[1] = (j12 >>> 4) ^ (j13 << 56);
        jArr[2] = (j13 >>> 8) ^ (j14 << 52);
        jArr[3] = (j14 >>> 12) ^ (j15 << 48);
        jArr[4] = (j15 >>> 16) ^ (j16 << 44);
        jArr[5] = (j16 >>> 20) ^ (j17 << 40);
        jArr[6] = (j17 >>> 24) ^ (j18 << 36);
        jArr[7] = j18 >>> 28;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        jArr2[0] = j11 & 1152921504606846975L;
        jArr2[1] = ((j11 >>> 60) ^ (j12 << 4)) & 1152921504606846975L;
        jArr2[2] = ((j12 >>> 56) ^ (j13 << 8)) & 1152921504606846975L;
        jArr2[3] = (j13 >>> 52) ^ (j14 << 12);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        h(jArr4[0], jArr5[0], jArr3, 0);
        h(jArr4[1], jArr5[1], jArr3, 1);
        h(jArr4[2], jArr5[2], jArr3, 2);
        h(jArr4[3], jArr5[3], jArr3, 3);
        for (int i11 = 5; i11 > 0; i11--) {
            jArr3[i11] = jArr3[i11] ^ jArr3[i11 - 1];
        }
        h(jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        h(jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i12 = 7; i12 > 1; i12--) {
            jArr3[i12] = jArr3[i12] ^ jArr3[i12 - 2];
        }
        long j11 = jArr4[0] ^ jArr4[2];
        long j12 = jArr4[1] ^ jArr4[3];
        long j13 = jArr5[0] ^ jArr5[2];
        long j14 = jArr5[1] ^ jArr5[3];
        h(j11 ^ j12, j13 ^ j14, jArr3, 3);
        long[] jArr6 = new long[3];
        h(j11, j13, jArr6, 0);
        h(j12, j14, jArr6, 1);
        long j15 = jArr6[0];
        long j16 = jArr6[1];
        long j17 = jArr6[2];
        jArr3[2] = jArr3[2] ^ j15;
        jArr3[3] = (j15 ^ j16) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j17 ^ j16);
        jArr3[5] = jArr3[5] ^ j17;
        e(jArr3);
    }

    protected static void h(long j11, long j12, long[] jArr, int i11) {
        long j13 = j12 << 1;
        long j14 = j13 ^ j12;
        long j15 = j13 << 1;
        long j16 = j14 << 1;
        long[] jArr2 = {0, j12, j13, j14, j15, j15 ^ j12, j16, j16 ^ j12};
        int i12 = (int) j11;
        long j17 = (jArr2[(i12 >>> 3) & 7] << 3) ^ jArr2[i12 & 7];
        long j18 = 0;
        int i13 = 54;
        do {
            int i14 = (int) (j11 >>> i13);
            long j19 = jArr2[i14 & 7] ^ (jArr2[(i14 >>> 3) & 7] << 3);
            j17 ^= j19 << i13;
            j18 ^= j19 >>> (-i13);
            i13 -= 6;
        } while (i13 > 0);
        jArr[i11] = jArr[i11] ^ (1152921504606846975L & j17);
        int i15 = i11 + 1;
        jArr[i15] = ((((((j11 & 585610922974906400L) & ((j12 << 4) >> 63)) >>> 5) ^ j18) << 4) ^ (j17 >>> 60)) ^ jArr[i15];
    }

    protected static void i(long[] jArr, long[] jArr2) {
        pj0.a.c(jArr[0], jArr2, 0);
        pj0.a.c(jArr[1], jArr2, 2);
        pj0.a.c(jArr[2], jArr2, 4);
        long j11 = jArr[3];
        jArr2[6] = pj0.a.b((int) j11);
        jArr2[7] = ((long) pj0.a.a((int) (j11 >>> 32))) & 4294967295L;
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (pj0.g.w(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrI = pj0.g.i();
        long[] jArrI2 = pj0.g.i();
        p(jArr, jArrI);
        k(jArrI, jArr, jArrI);
        p(jArrI, jArrI);
        k(jArrI, jArr, jArrI);
        r(jArrI, 3, jArrI2);
        k(jArrI2, jArrI, jArrI2);
        p(jArrI2, jArrI2);
        k(jArrI2, jArr, jArrI2);
        r(jArrI2, 7, jArrI);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 14, jArrI2);
        k(jArrI2, jArrI, jArrI2);
        p(jArrI2, jArrI2);
        k(jArrI2, jArr, jArrI2);
        r(jArrI2, 29, jArrI);
        k(jArrI, jArrI2, jArrI);
        p(jArrI, jArrI);
        k(jArrI, jArr, jArrI);
        r(jArrI, 59, jArrI2);
        k(jArrI2, jArrI, jArrI2);
        p(jArrI2, jArrI2);
        k(jArrI2, jArr, jArrI2);
        r(jArrI2, 119, jArrI);
        k(jArrI, jArrI2, jArrI);
        p(jArrI, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrK = pj0.g.k();
        g(jArr, jArr2, jArrK);
        m(jArrK, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrK = pj0.g.k();
        g(jArr, jArr2, jArrK);
        b(jArr3, jArrK, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        long j19 = j17 ^ (j18 >>> 17);
        long j21 = (j16 ^ (j18 << 47)) ^ (j19 >>> 17);
        long j22 = ((j15 ^ (j18 >>> 47)) ^ (j19 << 47)) ^ (j21 >>> 17);
        long j23 = j11 ^ (j22 << 17);
        long j24 = (j12 ^ (j21 << 17)) ^ (j22 >>> 47);
        long j25 = ((j13 ^ (j19 << 17)) ^ (j21 >>> 47)) ^ (j22 << 47);
        long j26 = (((j14 ^ (j18 << 17)) ^ (j19 >>> 47)) ^ (j21 << 47)) ^ (j22 >>> 17);
        long j27 = j26 >>> 47;
        jArr2[0] = j23 ^ j27;
        jArr2[1] = j24;
        jArr2[2] = (j27 << 30) ^ j25;
        jArr2[3] = 140737488355327L & j26;
    }

    public static void n(long[] jArr, int i11) {
        int i12 = i11 + 3;
        long j11 = jArr[i12];
        long j12 = j11 >>> 47;
        jArr[i11] = jArr[i11] ^ j12;
        int i13 = i11 + 2;
        jArr[i13] = (j12 << 30) ^ jArr[i13];
        jArr[i12] = j11 & 140737488355327L;
    }

    public static void o(long[] jArr, long[] jArr2) {
        int i11 = 0;
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        long j12 = (jG >>> 32) | (jG2 & (-4294967296L));
        int i12 = 2;
        long jG3 = pj0.a.g(jArr[2]);
        long jG4 = pj0.a.g(jArr[3]);
        long j13 = (jG3 & 4294967295L) | (jG4 << 32);
        long j14 = (jG4 & (-4294967296L)) | (jG3 >>> 32);
        long j15 = j14 >>> 49;
        long j16 = (j12 >>> 49) | (j14 << 15);
        long j17 = j14 ^ (j12 << 15);
        long[] jArrK = pj0.g.k();
        int[] iArr = {39, 120};
        while (i11 < i12) {
            int i13 = iArr[i11];
            int i14 = i13 >>> 6;
            int i15 = i13 & 63;
            jArrK[i14] = jArrK[i14] ^ (j12 << i15);
            int i16 = i14 + 1;
            int[] iArr2 = iArr;
            int i17 = -i15;
            jArrK[i16] = jArrK[i16] ^ ((j17 << i15) | (j12 >>> i17));
            int i18 = i14 + 2;
            jArrK[i18] = jArrK[i18] ^ ((j16 << i15) | (j17 >>> i17));
            int i19 = i14 + 3;
            jArrK[i19] = jArrK[i19] ^ ((j15 << i15) | (j16 >>> i17));
            int i21 = i14 + 4;
            jArrK[i21] = jArrK[i21] ^ (j15 >>> i17);
            i11++;
            i12 = 2;
            iArr = iArr2;
        }
        m(jArrK, jArr2);
        jArr2[0] = jArr2[0] ^ j11;
        jArr2[1] = jArr2[1] ^ j13;
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] jArrK = pj0.g.k();
        i(jArr, jArrK);
        m(jArrK, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] jArrK = pj0.g.k();
        i(jArr, jArrK);
        b(jArr2, jArrK, jArr2);
    }

    public static void r(long[] jArr, int i11, long[] jArr2) {
        long[] jArrK = pj0.g.k();
        i(jArr, jArrK);
        while (true) {
            m(jArrK, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                i(jArr2, jArrK);
            }
        }
    }

    public static int s(long[] jArr) {
        return ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34))) & 1;
    }
}
