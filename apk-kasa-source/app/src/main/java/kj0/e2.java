package kj0;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f80907a = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] jArrE = pj0.h.e(bigInteger);
        n(jArrE, 0);
        return jArrE;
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
        long j19 = jArr[8];
        long j21 = jArr[9];
        jArr[0] = j11 ^ (j12 << 57);
        jArr[1] = (j12 >>> 7) ^ (j13 << 50);
        jArr[2] = (j13 >>> 14) ^ (j14 << 43);
        jArr[3] = (j14 >>> 21) ^ (j15 << 36);
        jArr[4] = (j15 >>> 28) ^ (j16 << 29);
        jArr[5] = (j16 >>> 35) ^ (j17 << 22);
        jArr[6] = (j17 >>> 42) ^ (j18 << 15);
        jArr[7] = (j18 >>> 49) ^ (j19 << 8);
        jArr[8] = (j19 >>> 56) ^ (j21 << 1);
        jArr[9] = j21 >>> 63;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        jArr2[0] = j11 & 144115188075855871L;
        jArr2[1] = ((j11 >>> 57) ^ (j12 << 7)) & 144115188075855871L;
        jArr2[2] = ((j12 >>> 50) ^ (j13 << 14)) & 144115188075855871L;
        jArr2[3] = ((j13 >>> 43) ^ (j14 << 21)) & 144115188075855871L;
        jArr2[4] = (j14 >>> 36) ^ (j15 << 28);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        long[] jArr6 = new long[26];
        h(jArr4[0], jArr5[0], jArr6, 0);
        h(jArr4[1], jArr5[1], jArr6, 2);
        h(jArr4[2], jArr5[2], jArr6, 4);
        h(jArr4[3], jArr5[3], jArr6, 6);
        h(jArr4[4], jArr5[4], jArr6, 8);
        long j11 = jArr4[0];
        long j12 = j11 ^ jArr4[1];
        long j13 = jArr5[0];
        long j14 = j13 ^ jArr5[1];
        long j15 = jArr4[2];
        long j16 = j11 ^ j15;
        long j17 = jArr5[2];
        long j18 = j13 ^ j17;
        long j19 = jArr4[4];
        long j21 = j15 ^ j19;
        long j22 = jArr5[4];
        long j23 = j17 ^ j22;
        long j24 = jArr4[3];
        long j25 = j24 ^ j19;
        long j26 = jArr5[3];
        long j27 = j26 ^ j22;
        h(j16 ^ j24, j18 ^ j26, jArr6, 18);
        h(j21 ^ jArr4[1], j23 ^ jArr5[1], jArr6, 20);
        long j28 = j12 ^ j25;
        long j29 = j14 ^ j27;
        long j31 = j28 ^ jArr4[2];
        long j32 = jArr5[2] ^ j29;
        h(j28, j29, jArr6, 22);
        h(j31, j32, jArr6, 24);
        h(j12, j14, jArr6, 10);
        h(j16, j18, jArr6, 12);
        h(j21, j23, jArr6, 14);
        h(j25, j27, jArr6, 16);
        jArr3[0] = jArr6[0];
        jArr3[9] = jArr6[9];
        long j33 = jArr6[0];
        long j34 = jArr6[1] ^ j33;
        long j35 = jArr6[2] ^ j34;
        long j36 = jArr6[10] ^ j35;
        jArr3[1] = j36;
        long j37 = jArr6[3] ^ jArr6[4];
        long j38 = j35 ^ (j37 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j38;
        long j39 = j34 ^ j37;
        long j41 = jArr6[5] ^ jArr6[6];
        long j42 = jArr6[8];
        long j43 = (j39 ^ j41) ^ j42;
        long j44 = jArr6[13] ^ jArr6[14];
        long j45 = jArr6[18];
        long j46 = jArr6[22];
        long j47 = jArr6[24];
        jArr3[3] = (j43 ^ j44) ^ ((j45 ^ j46) ^ j47);
        long j48 = jArr6[7] ^ j42;
        long j49 = jArr6[9];
        long j51 = j48 ^ j49;
        long j52 = j51 ^ jArr6[17];
        jArr3[8] = j52;
        long j53 = (j51 ^ j41) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j53;
        long j54 = j53 ^ j36;
        long j55 = jArr6[19] ^ jArr6[20];
        long j56 = jArr6[25];
        long j57 = j56 ^ j47;
        long j58 = jArr6[23];
        long j59 = j55 ^ j57;
        jArr3[4] = (j59 ^ (j45 ^ j58)) ^ j54;
        long j61 = jArr6[21];
        jArr3[5] = ((j38 ^ j52) ^ j59) ^ (j61 ^ j46);
        jArr3[6] = (((((j43 ^ j33) ^ j49) ^ j44) ^ j61) ^ j58) ^ j56;
        e(jArr3);
    }

    protected static void h(long j11, long j12, long[] jArr, int i11) {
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

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i11 = 0; i11 < 4; i11++) {
            pj0.a.c(jArr[i11], jArr2, i11 << 1);
        }
        jArr2[8] = pj0.a.b((int) jArr[4]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (pj0.h.g(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = pj0.h.b();
        long[] jArrB2 = pj0.h.b();
        p(jArr, jArrB);
        k(jArrB, jArr, jArrB);
        r(jArrB, 2, jArrB2);
        k(jArrB2, jArrB, jArrB2);
        r(jArrB2, 4, jArrB);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 8, jArrB2);
        k(jArrB2, jArrB, jArrB2);
        p(jArrB2, jArrB2);
        k(jArrB2, jArr, jArrB2);
        r(jArrB2, 17, jArrB);
        k(jArrB, jArrB2, jArrB);
        p(jArrB, jArrB);
        k(jArrB, jArr, jArrB);
        r(jArrB, 35, jArrB2);
        k(jArrB2, jArrB, jArrB2);
        r(jArrB2, 70, jArrB);
        k(jArrB, jArrB2, jArrB);
        p(jArrB, jArrB);
        k(jArrB, jArr, jArrB);
        r(jArrB, BR.memoriesFilterViewModel, jArrB2);
        k(jArrB2, jArrB, jArrB2);
        p(jArrB2, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.h.c();
        g(jArr, jArr2, jArrC);
        m(jArrC, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.h.c();
        g(jArr, jArr2, jArrC);
        b(jArr3, jArrC, jArr3);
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
        long j19 = jArr[8];
        long j21 = j15 ^ ((((j19 >>> 27) ^ (j19 >>> 22)) ^ (j19 >>> 20)) ^ (j19 >>> 15));
        long j22 = j11 ^ ((((j16 << 37) ^ (j16 << 42)) ^ (j16 << 44)) ^ (j16 << 49));
        long j23 = (j12 ^ ((((j17 << 37) ^ (j17 << 42)) ^ (j17 << 44)) ^ (j17 << 49))) ^ ((((j16 >>> 27) ^ (j16 >>> 22)) ^ (j16 >>> 20)) ^ (j16 >>> 15));
        long j24 = j21 >>> 27;
        jArr2[0] = (((j22 ^ j24) ^ (j24 << 5)) ^ (j24 << 7)) ^ (j24 << 12);
        jArr2[1] = j23;
        jArr2[2] = (j13 ^ ((((j18 << 37) ^ (j18 << 42)) ^ (j18 << 44)) ^ (j18 << 49))) ^ ((((j17 >>> 27) ^ (j17 >>> 22)) ^ (j17 >>> 20)) ^ (j17 >>> 15));
        jArr2[3] = (j14 ^ ((((j19 << 37) ^ (j19 << 42)) ^ (j19 << 44)) ^ (j19 << 49))) ^ ((((j18 >>> 27) ^ (j18 >>> 22)) ^ (j18 >>> 20)) ^ (j18 >>> 15));
        jArr2[4] = 134217727 & j21;
    }

    public static void n(long[] jArr, int i11) {
        int i12 = i11 + 4;
        long j11 = jArr[i12];
        long j12 = j11 >>> 27;
        jArr[i11] = ((j12 << 12) ^ (((j12 << 5) ^ j12) ^ (j12 << 7))) ^ jArr[i11];
        jArr[i12] = j11 & 134217727;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long[] jArrB = pj0.h.b();
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        jArrB[0] = (jG >>> 32) | (jG2 & (-4294967296L));
        long jG3 = pj0.a.g(jArr[2]);
        long jG4 = pj0.a.g(jArr[3]);
        long j12 = (jG3 & 4294967295L) | (jG4 << 32);
        jArrB[1] = (jG3 >>> 32) | ((-4294967296L) & jG4);
        long jG5 = pj0.a.g(jArr[4]);
        jArrB[2] = jG5 >>> 32;
        k(jArrB, f80907a, jArr2);
        jArr2[0] = jArr2[0] ^ j11;
        jArr2[1] = jArr2[1] ^ j12;
        jArr2[2] = jArr2[2] ^ (4294967295L & jG5);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(9);
        i(jArr, jArrM);
        m(jArrM, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(9);
        i(jArr, jArrM);
        b(jArr2, jArrM, jArr2);
    }

    public static void r(long[] jArr, int i11, long[] jArr2) {
        long[] jArrM = pj0.m.m(9);
        i(jArr, jArrM);
        while (true) {
            m(jArrM, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                i(jArr2, jArrM);
            }
        }
    }

    public static int s(long[] jArr) {
        return ((int) (jArr[0] ^ (jArr[4] >>> 15))) & 1;
    }
}
