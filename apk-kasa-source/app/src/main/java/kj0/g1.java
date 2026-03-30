package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f80919a = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr2[2] ^ jArr[2];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] jArrO = pj0.e.o(bigInteger);
        m(jArrO, 0);
        return jArrO;
    }

    protected static void e(long[] jArr) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        jArr[0] = j11 ^ (j12 << 55);
        jArr[1] = (j12 >>> 9) ^ (j13 << 46);
        jArr[2] = (j13 >>> 18) ^ (j14 << 37);
        jArr[3] = (j14 >>> 27) ^ (j15 << 28);
        jArr[4] = (j15 >>> 36) ^ (j16 << 19);
        jArr[5] = j16 >>> 45;
    }

    protected static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = (jArr[2] << 18) ^ (j12 >>> 46);
        long j14 = ((j12 << 9) ^ (j11 >>> 55)) & 36028797018963967L;
        long j15 = j11 & 36028797018963967L;
        long j16 = jArr2[0];
        long j17 = jArr2[1];
        long j18 = (j17 >>> 46) ^ (jArr2[2] << 18);
        long j19 = ((j16 >>> 55) ^ (j17 << 9)) & 36028797018963967L;
        long j21 = j16 & 36028797018963967L;
        long[] jArr4 = new long[10];
        g(j15, j21, jArr4, 0);
        g(j13, j18, jArr4, 2);
        long j22 = (j15 ^ j14) ^ j13;
        long j23 = (j21 ^ j19) ^ j18;
        g(j22, j23, jArr4, 4);
        long j24 = (j14 << 1) ^ (j13 << 2);
        long j25 = (j19 << 1) ^ (j18 << 2);
        g(j15 ^ j24, j21 ^ j25, jArr4, 6);
        g(j22 ^ j24, j23 ^ j25, jArr4, 8);
        long j26 = jArr4[6];
        long j27 = jArr4[8] ^ j26;
        long j28 = jArr4[7];
        long j29 = jArr4[9] ^ j28;
        long j31 = (j27 << 1) ^ j26;
        long j32 = jArr4[0];
        long j33 = jArr4[1];
        long j34 = (j33 ^ j32) ^ jArr4[4];
        long j35 = j33 ^ jArr4[5];
        long j36 = jArr4[2];
        long j37 = ((j31 ^ j32) ^ (j36 << 4)) ^ (j36 << 1);
        long j38 = jArr4[3];
        long j39 = (((j34 ^ ((j27 ^ (j29 << 1)) ^ j28)) ^ (j38 << 4)) ^ (j38 << 1)) ^ (j37 >>> 55);
        long j41 = (j35 ^ j29) ^ (j39 >>> 55);
        long j42 = j39 & 36028797018963967L;
        long j43 = ((j37 & 36028797018963967L) >>> 1) ^ ((j42 & 1) << 54);
        long j44 = j43 ^ (j43 << 1);
        long j45 = j44 ^ (j44 << 2);
        long j46 = j45 ^ (j45 << 4);
        long j47 = j46 ^ (j46 << 8);
        long j48 = j47 ^ (j47 << 16);
        long j49 = (j48 ^ (j48 << 32)) & 36028797018963967L;
        long j51 = ((j42 >>> 1) ^ ((j41 & 1) << 54)) ^ (j49 >>> 54);
        long j52 = j51 ^ (j51 << 1);
        long j53 = j52 ^ (j52 << 2);
        long j54 = j53 ^ (j53 << 4);
        long j55 = j54 ^ (j54 << 8);
        long j56 = j55 ^ (j55 << 16);
        long j57 = (j56 ^ (j56 << 32)) & 36028797018963967L;
        long j58 = (j41 >>> 1) ^ (j57 >>> 54);
        long j59 = j58 ^ (j58 << 1);
        long j61 = j59 ^ (j59 << 2);
        long j62 = j61 ^ (j61 << 4);
        long j63 = j62 ^ (j62 << 8);
        long j64 = j63 ^ (j63 << 16);
        long j65 = j64 ^ (j64 << 32);
        jArr3[0] = j32;
        jArr3[1] = (j34 ^ j49) ^ j36;
        jArr3[2] = ((j35 ^ j57) ^ j49) ^ j38;
        jArr3[3] = j65 ^ j57;
        jArr3[4] = jArr4[2] ^ j65;
        jArr3[5] = jArr4[3];
        e(jArr3);
    }

    protected static void g(long j11, long j12, long[] jArr, int i11) {
        long j13 = j12 << 1;
        long j14 = j13 ^ j12;
        long j15 = j13 << 1;
        long j16 = j14 << 1;
        long[] jArr2 = {0, j12, j13, j14, j15, j15 ^ j12, j16, j16 ^ j12};
        long j17 = jArr2[((int) j11) & 3];
        long j18 = 0;
        int i12 = 47;
        do {
            int i13 = (int) (j11 >>> i12);
            long j19 = (jArr2[i13 & 7] ^ (jArr2[(i13 >>> 3) & 7] << 3)) ^ (jArr2[(i13 >>> 6) & 7] << 6);
            j17 ^= j19 << i12;
            j18 ^= j19 >>> (-i12);
            i12 -= 9;
        } while (i12 > 0);
        jArr[i11] = 36028797018963967L & j17;
        jArr[i11 + 1] = (j17 >>> 55) ^ (j18 << 9);
    }

    protected static void h(long[] jArr, long[] jArr2) {
        pj0.a.c(jArr[0], jArr2, 0);
        pj0.a.c(jArr[1], jArr2, 2);
        long j11 = jArr[2];
        jArr2[4] = pj0.a.b((int) j11);
        jArr2[5] = ((long) pj0.a.e((int) (j11 >>> 32))) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2) {
        if (pj0.e.v(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrH = pj0.e.h();
        long[] jArrH2 = pj0.e.h();
        o(jArr, jArrH);
        q(jArrH, 1, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH2, 1, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 3, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH2, 3, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 9, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH2, 9, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 27, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH2, 27, jArrH2);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 81, jArrH2);
        j(jArrH, jArrH2, jArr2);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrJ = pj0.e.j();
        f(jArr, jArr2, jArrJ);
        l(jArrJ, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrJ = pj0.e.j();
        f(jArr, jArr2, jArrJ);
        b(jArr3, jArrJ, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = j14 ^ ((((j16 >>> 35) ^ (j16 >>> 32)) ^ (j16 >>> 29)) ^ (j16 >>> 28));
        long j18 = (j13 ^ ((((j16 << 29) ^ (j16 << 32)) ^ (j16 << 35)) ^ (j16 << 36))) ^ ((j15 >>> 28) ^ (((j15 >>> 35) ^ (j15 >>> 32)) ^ (j15 >>> 29)));
        long j19 = j11 ^ ((((j17 << 29) ^ (j17 << 32)) ^ (j17 << 35)) ^ (j17 << 36));
        long j21 = (j12 ^ ((((j15 << 29) ^ (j15 << 32)) ^ (j15 << 35)) ^ (j15 << 36))) ^ ((j17 >>> 28) ^ (((j17 >>> 35) ^ (j17 >>> 32)) ^ (j17 >>> 29)));
        long j22 = j18 >>> 35;
        jArr2[0] = (((j19 ^ j22) ^ (j22 << 3)) ^ (j22 << 6)) ^ (j22 << 7);
        jArr2[1] = j21;
        jArr2[2] = 34359738367L & j18;
    }

    public static void m(long[] jArr, int i11) {
        int i12 = i11 + 2;
        long j11 = jArr[i12];
        long j12 = j11 >>> 35;
        jArr[i11] = ((j12 << 7) ^ (((j12 << 3) ^ j12) ^ (j12 << 6))) ^ jArr[i11];
        jArr[i12] = j11 & 34359738367L;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] jArrH = pj0.e.h();
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        jArrH[0] = (jG >>> 32) | (jG2 & (-4294967296L));
        long jG3 = pj0.a.g(jArr[2]);
        jArrH[1] = jG3 >>> 32;
        j(jArrH, f80919a, jArr2);
        jArr2[0] = jArr2[0] ^ j11;
        jArr2[1] = jArr2[1] ^ (jG3 & 4294967295L);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] jArrJ = pj0.e.j();
        h(jArr, jArrJ);
        l(jArrJ, jArr2);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] jArrJ = pj0.e.j();
        h(jArr, jArrJ);
        b(jArr2, jArrJ, jArr2);
    }

    public static void q(long[] jArr, int i11, long[] jArr2) {
        long[] jArrJ = pj0.e.j();
        h(jArr, jArrJ);
        while (true) {
            l(jArrJ, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                h(jArr2, jArrJ);
            }
        }
    }

    public static int r(long[] jArr) {
        return ((int) (jArr[0] ^ (jArr[2] >>> 29))) & 1;
    }
}
