package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f80872a = {2791191049453778211L, 2791191049453778402L, 6};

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
        jArr3[4] = jArr2[4] ^ jArr[4];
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
        jArr[0] = j11 ^ (j12 << 44);
        jArr[1] = (j12 >>> 20) ^ (j13 << 24);
        jArr[2] = ((j13 >>> 40) ^ (j14 << 4)) ^ (j15 << 48);
        jArr[3] = ((j14 >>> 60) ^ (j16 << 28)) ^ (j15 >>> 16);
        jArr[4] = j16 >>> 36;
        jArr[5] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = ((jArr[2] << 40) ^ (j12 >>> 24)) & 17592186044415L;
        long j14 = ((j12 << 20) ^ (j11 >>> 44)) & 17592186044415L;
        long j15 = j11 & 17592186044415L;
        long j16 = jArr2[0];
        long j17 = jArr2[1];
        long j18 = ((j17 >>> 24) ^ (jArr2[2] << 40)) & 17592186044415L;
        long j19 = ((j16 >>> 44) ^ (j17 << 20)) & 17592186044415L;
        long j21 = j16 & 17592186044415L;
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
        long j32 = (j27 ^ (j29 << 1)) ^ j28;
        long j33 = jArr4[0];
        long j34 = jArr4[1];
        long j35 = (j34 ^ j33) ^ jArr4[4];
        long j36 = j34 ^ jArr4[5];
        long j37 = jArr4[2];
        long j38 = ((j31 ^ j33) ^ (j37 << 4)) ^ (j37 << 1);
        long j39 = jArr4[3];
        long j41 = (((j35 ^ j32) ^ (j39 << 4)) ^ (j39 << 1)) ^ (j38 >>> 44);
        long j42 = (j36 ^ j29) ^ (j41 >>> 44);
        long j43 = j41 & 17592186044415L;
        long j44 = ((j38 & 17592186044415L) >>> 1) ^ ((j43 & 1) << 43);
        long j45 = j44 ^ (j44 << 1);
        long j46 = j45 ^ (j45 << 2);
        long j47 = j46 ^ (j46 << 4);
        long j48 = j47 ^ (j47 << 8);
        long j49 = j48 ^ (j48 << 16);
        long j51 = (j49 ^ (j49 << 32)) & 17592186044415L;
        long j52 = ((j43 >>> 1) ^ ((j42 & 1) << 43)) ^ (j51 >>> 43);
        long j53 = j52 ^ (j52 << 1);
        long j54 = j53 ^ (j53 << 2);
        long j55 = j54 ^ (j54 << 4);
        long j56 = j55 ^ (j55 << 8);
        long j57 = j56 ^ (j56 << 16);
        long j58 = (j57 ^ (j57 << 32)) & 17592186044415L;
        long j59 = (j58 >>> 43) ^ (j42 >>> 1);
        long j61 = j59 ^ (j59 << 1);
        long j62 = j61 ^ (j61 << 2);
        long j63 = j62 ^ (j62 << 4);
        long j64 = j63 ^ (j63 << 8);
        long j65 = j64 ^ (j64 << 16);
        long j66 = j65 ^ (j65 << 32);
        jArr3[0] = j33;
        jArr3[1] = (j35 ^ j51) ^ j37;
        jArr3[2] = ((j36 ^ j58) ^ j51) ^ j39;
        jArr3[3] = j66 ^ j58;
        jArr3[4] = jArr4[2] ^ j66;
        jArr3[5] = jArr4[3];
        e(jArr3);
    }

    protected static void g(long j11, long j12, long[] jArr, int i11) {
        long j13 = j12 << 1;
        long j14 = j13 ^ j12;
        long j15 = j13 << 1;
        long j16 = j14 << 1;
        long[] jArr2 = {0, j12, j13, j14, j15, j15 ^ j12, j16, j16 ^ j12};
        int i12 = (int) j11;
        long j17 = (jArr2[(i12 >>> 6) & 7] << 6) ^ (jArr2[i12 & 7] ^ (jArr2[(i12 >>> 3) & 7] << 3));
        long j18 = 0;
        int i13 = 33;
        do {
            int i14 = (int) (j11 >>> i13);
            long j19 = ((jArr2[i14 & 7] ^ (jArr2[(i14 >>> 3) & 7] << 3)) ^ (jArr2[(i14 >>> 6) & 7] << 6)) ^ (jArr2[(i14 >>> 9) & 7] << 9);
            j17 ^= j19 << i13;
            j18 ^= j19 >>> (-i13);
            i13 -= 12;
        } while (i13 > 0);
        jArr[i11] = 17592186044415L & j17;
        jArr[i11 + 1] = (j17 >>> 44) ^ (j18 << 20);
    }

    protected static void h(long[] jArr, long[] jArr2) {
        pj0.a.c(jArr[0], jArr2, 0);
        pj0.a.c(jArr[1], jArr2, 2);
        jArr2[4] = ((long) pj0.a.e((int) jArr[2])) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2) {
        if (pj0.e.v(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrH = pj0.e.h();
        long[] jArrH2 = pj0.e.h();
        o(jArr, jArrH);
        j(jArrH, jArr, jArrH);
        q(jArrH, 2, jArrH2);
        j(jArrH2, jArrH, jArrH2);
        q(jArrH2, 4, jArrH);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 8, jArrH2);
        j(jArrH2, jArrH, jArrH2);
        q(jArrH2, 16, jArrH);
        j(jArrH, jArrH2, jArrH);
        q(jArrH, 32, jArrH2);
        j(jArrH2, jArrH, jArrH2);
        o(jArrH2, jArrH2);
        j(jArrH2, jArr, jArrH2);
        q(jArrH2, 65, jArrH);
        j(jArrH, jArrH2, jArrH);
        o(jArrH, jArr2);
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
        long j16 = j14 ^ (j15 >>> 59);
        long j17 = j11 ^ ((j16 << 61) ^ (j16 << 63));
        long j18 = (j12 ^ ((j15 << 61) ^ (j15 << 63))) ^ ((((j16 >>> 3) ^ (j16 >>> 1)) ^ j16) ^ (j16 << 5));
        long j19 = (j13 ^ ((((j15 >>> 3) ^ (j15 >>> 1)) ^ j15) ^ (j15 << 5))) ^ (j16 >>> 59);
        long j21 = j19 >>> 3;
        jArr2[0] = (((j17 ^ j21) ^ (j21 << 2)) ^ (j21 << 3)) ^ (j21 << 8);
        jArr2[1] = (j21 >>> 56) ^ j18;
        jArr2[2] = 7 & j19;
    }

    public static void m(long[] jArr, int i11) {
        int i12 = i11 + 2;
        long j11 = jArr[i12];
        long j12 = j11 >>> 3;
        jArr[i11] = jArr[i11] ^ ((((j12 << 2) ^ j12) ^ (j12 << 3)) ^ (j12 << 8));
        int i13 = i11 + 1;
        jArr[i13] = (j12 >>> 56) ^ jArr[i13];
        jArr[i12] = j11 & 7;
    }

    public static void n(long[] jArr, long[] jArr2) {
        long[] jArrH = pj0.e.h();
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        jArrH[0] = (jG >>> 32) | (jG2 & (-4294967296L));
        long jG3 = pj0.a.g(jArr[2]);
        jArrH[1] = jG3 >>> 32;
        j(jArrH, f80872a, jArr2);
        jArr2[0] = jArr2[0] ^ j11;
        jArr2[1] = jArr2[1] ^ (jG3 & 4294967295L);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(5);
        h(jArr, jArrM);
        l(jArrM, jArr2);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(5);
        h(jArr, jArrM);
        b(jArr2, jArrM, jArr2);
    }

    public static void q(long[] jArr, int i11, long[] jArr2) {
        long[] jArrM = pj0.m.m(5);
        h(jArr, jArrM);
        while (true) {
            l(jArrM, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                h(jArr2, jArrM);
            }
        }
    }

    public static int r(long[] jArr) {
        return ((int) ((jArr[0] ^ (jArr[1] >>> 59)) ^ (jArr[2] >>> 1))) & 1;
    }
}
