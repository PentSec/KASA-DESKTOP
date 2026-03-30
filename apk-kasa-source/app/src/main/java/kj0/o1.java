package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class o1 {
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
        jArr3[6] = jArr2[6] ^ jArr[6];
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
        jArr[0] = j11 ^ (j12 << 49);
        jArr[1] = (j12 >>> 15) ^ (j13 << 34);
        jArr[2] = (j13 >>> 30) ^ (j14 << 19);
        jArr[3] = ((j14 >>> 45) ^ (j15 << 4)) ^ (j16 << 53);
        jArr[4] = ((j15 >>> 60) ^ (j17 << 38)) ^ (j16 >>> 11);
        jArr[5] = (j17 >>> 26) ^ (j18 << 23);
        jArr[6] = j18 >>> 41;
        jArr[7] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        jArr2[0] = j11 & 562949953421311L;
        jArr2[1] = ((j11 >>> 49) ^ (j12 << 15)) & 562949953421311L;
        jArr2[2] = ((j12 >>> 34) ^ (j13 << 30)) & 562949953421311L;
        jArr2[3] = (j13 >>> 19) ^ (j14 << 45);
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
        int i13 = 36;
        do {
            int i14 = (int) (j11 >>> i13);
            long j19 = (((jArr2[i14 & 7] ^ (jArr2[(i14 >>> 3) & 7] << 3)) ^ (jArr2[(i14 >>> 6) & 7] << 6)) ^ (jArr2[(i14 >>> 9) & 7] << 9)) ^ (jArr2[(i14 >>> 12) & 7] << 12);
            j17 ^= j19 << i13;
            j18 ^= j19 >>> (-i13);
            i13 -= 15;
        } while (i13 > 0);
        jArr[i11] = jArr[i11] ^ (562949953421311L & j17);
        int i15 = i11 + 1;
        jArr[i15] = jArr[i15] ^ ((j17 >>> 49) ^ (j18 << 15));
    }

    protected static void i(long[] jArr, long[] jArr2) {
        pj0.a.c(jArr[0], jArr2, 0);
        pj0.a.c(jArr[1], jArr2, 2);
        pj0.a.c(jArr[2], jArr2, 4);
        jArr2[6] = jArr[3] & 1;
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (pj0.g.w(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrI = pj0.g.i();
        long[] jArrI2 = pj0.g.i();
        p(jArr, jArrI);
        r(jArrI, 1, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI2, 1, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 3, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 6, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 12, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 24, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 48, jArrI2);
        k(jArrI, jArrI2, jArrI);
        r(jArrI, 96, jArrI2);
        k(jArrI, jArrI2, jArr2);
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
        long j18 = j15 ^ (j17 >>> 50);
        long j19 = (j14 ^ ((j17 >>> 1) ^ (j17 << 14))) ^ (j16 >>> 50);
        long j21 = j11 ^ (j18 << 63);
        long j22 = (j12 ^ (j16 << 63)) ^ ((j18 >>> 1) ^ (j18 << 14));
        long j23 = ((j13 ^ (j17 << 63)) ^ ((j16 >>> 1) ^ (j16 << 14))) ^ (j18 >>> 50);
        long j24 = j19 >>> 1;
        jArr2[0] = (j21 ^ j24) ^ (j24 << 15);
        jArr2[1] = (j24 >>> 49) ^ j22;
        jArr2[2] = j23;
        jArr2[3] = 1 & j19;
    }

    public static void n(long[] jArr, int i11) {
        int i12 = i11 + 3;
        long j11 = jArr[i12];
        long j12 = j11 >>> 1;
        jArr[i11] = jArr[i11] ^ ((j12 << 15) ^ j12);
        int i13 = i11 + 1;
        jArr[i13] = (j12 >>> 49) ^ jArr[i13];
        jArr[i12] = j11 & 1;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        long j12 = (jG >>> 32) | (jG2 & (-4294967296L));
        long jG3 = pj0.a.g(jArr[2]);
        long j13 = (jG3 & 4294967295L) ^ (jArr[3] << 32);
        long j14 = jG3 >>> 32;
        jArr2[0] = j11 ^ (j12 << 8);
        jArr2[1] = ((j13 ^ (j14 << 8)) ^ (j12 >>> 56)) ^ (j12 << 33);
        jArr2[2] = (j12 >>> 31) ^ ((j14 >>> 56) ^ (j14 << 33));
        jArr2[3] = j14 >>> 31;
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
        return ((int) jArr[0]) & 1;
    }
}
