package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class u0 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] jArrL = pj0.c.l(bigInteger);
        l(jArrL, 0);
        return jArrL;
    }

    protected static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long j11 = jArr[0];
        long j12 = ((jArr[1] << 7) ^ (j11 >>> 57)) & 144115188075855871L;
        long j13 = j11 & 144115188075855871L;
        long j14 = jArr2[0];
        long j15 = ((jArr2[1] << 7) ^ (j14 >>> 57)) & 144115188075855871L;
        long j16 = 144115188075855871L & j14;
        long[] jArr4 = new long[6];
        f(j13, j16, jArr4, 0);
        f(j12, j15, jArr4, 2);
        f(j13 ^ j12, j16 ^ j15, jArr4, 4);
        long j17 = jArr4[1] ^ jArr4[2];
        long j18 = jArr4[0];
        long j19 = jArr4[3];
        long j21 = (jArr4[4] ^ j18) ^ j17;
        long j22 = j17 ^ (jArr4[5] ^ j19);
        jArr3[0] = j18 ^ (j21 << 57);
        jArr3[1] = (j21 >>> 7) ^ (j22 << 50);
        jArr3[2] = (j22 >>> 14) ^ (j19 << 43);
        jArr3[3] = j19 >>> 21;
    }

    protected static void f(long j11, long j12, long[] jArr, int i11) {
        long j13 = j12 << 1;
        long j14 = j13 ^ j12;
        long j15 = j13 << 1;
        long j16 = j14 << 1;
        long[] jArr2 = {0, j12, j13, j14, j15, j15 ^ j12, j16, j16 ^ j12};
        long j17 = jArr2[((int) j11) & 7];
        long j18 = 0;
        int i12 = 48;
        do {
            int i13 = (int) (j11 >>> i12);
            long j19 = (jArr2[i13 & 7] ^ (jArr2[(i13 >>> 3) & 7] << 3)) ^ (jArr2[(i13 >>> 6) & 7] << 6);
            j17 ^= j19 << i12;
            j18 ^= j19 >>> (-i12);
            i12 -= 9;
        } while (i12 > 0);
        jArr[i11] = 144115188075855871L & j17;
        jArr[i11 + 1] = (((((j11 & 72198606942111744L) & ((j12 << 7) >> 63)) >>> 8) ^ j18) << 7) ^ (j17 >>> 57);
    }

    protected static void g(long[] jArr, long[] jArr2) {
        pj0.a.c(jArr[0], jArr2, 0);
        pj0.a.c(jArr[1], jArr2, 2);
    }

    public static void h(long[] jArr, long[] jArr2) {
        if (pj0.c.r(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrF = pj0.c.f();
        long[] jArrF2 = pj0.c.f();
        n(jArr, jArrF);
        i(jArrF, jArr, jArrF);
        n(jArrF, jArrF);
        i(jArrF, jArr, jArrF);
        p(jArrF, 3, jArrF2);
        i(jArrF2, jArrF, jArrF2);
        n(jArrF2, jArrF2);
        i(jArrF2, jArr, jArrF2);
        p(jArrF2, 7, jArrF);
        i(jArrF, jArrF2, jArrF);
        p(jArrF, 14, jArrF2);
        i(jArrF2, jArrF, jArrF2);
        p(jArrF2, 28, jArrF);
        i(jArrF, jArrF2, jArrF);
        p(jArrF, 56, jArrF2);
        i(jArrF2, jArrF, jArrF2);
        n(jArrF2, jArr2);
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrH = pj0.c.h();
        e(jArr, jArr2, jArrH);
        k(jArrH, jArr3);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrH = pj0.c.h();
        e(jArr, jArr2, jArrH);
        b(jArr3, jArrH, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = j13 ^ ((j14 >>> 40) ^ (j14 >>> 49));
        long j16 = j11 ^ ((j15 << 15) ^ (j15 << 24));
        long j17 = (j12 ^ ((j14 << 15) ^ (j14 << 24))) ^ ((j15 >>> 40) ^ (j15 >>> 49));
        long j18 = j17 >>> 49;
        jArr2[0] = (j16 ^ j18) ^ (j18 << 9);
        jArr2[1] = 562949953421311L & j17;
    }

    public static void l(long[] jArr, int i11) {
        int i12 = i11 + 1;
        long j11 = jArr[i12];
        long j12 = j11 >>> 49;
        jArr[i11] = (j12 ^ (j12 << 9)) ^ jArr[i11];
        jArr[i12] = j11 & 562949953421311L;
    }

    public static void m(long[] jArr, long[] jArr2) {
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (4294967295L & jG) | (jG2 << 32);
        long j12 = (jG >>> 32) | (jG2 & (-4294967296L));
        jArr2[0] = ((j12 << 57) ^ j11) ^ (j12 << 5);
        jArr2[1] = (j12 >>> 59) ^ (j12 >>> 7);
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] jArrH = pj0.c.h();
        g(jArr, jArrH);
        k(jArrH, jArr2);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] jArrH = pj0.c.h();
        g(jArr, jArrH);
        b(jArr2, jArrH, jArr2);
    }

    public static void p(long[] jArr, int i11, long[] jArr2) {
        long[] jArrH = pj0.c.h();
        g(jArr, jArrH);
        while (true) {
            k(jArrH, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                g(jArr2, jArrH);
            }
        }
    }

    public static int q(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }
}
