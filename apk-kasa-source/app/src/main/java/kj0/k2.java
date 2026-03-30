package kj0;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class k2 {
    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i11 = 0; i11 < 13; i11++) {
            jArr3[i11] = jArr[i11] ^ jArr2[i11];
        }
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
    }

    public static long[] d(BigInteger bigInteger) {
        long[] jArrE = pj0.j.e(bigInteger);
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
        long j22 = jArr[10];
        long j23 = jArr[11];
        long j24 = jArr[12];
        long j25 = jArr[13];
        jArr[0] = j11 ^ (j12 << 59);
        jArr[1] = (j12 >>> 5) ^ (j13 << 54);
        jArr[2] = (j13 >>> 10) ^ (j14 << 49);
        jArr[3] = (j14 >>> 15) ^ (j15 << 44);
        jArr[4] = (j15 >>> 20) ^ (j16 << 39);
        jArr[5] = (j16 >>> 25) ^ (j17 << 34);
        jArr[6] = (j17 >>> 30) ^ (j18 << 29);
        jArr[7] = (j18 >>> 35) ^ (j19 << 24);
        jArr[8] = (j19 >>> 40) ^ (j21 << 19);
        jArr[9] = (j21 >>> 45) ^ (j22 << 14);
        jArr[10] = (j22 >>> 50) ^ (j23 << 9);
        jArr[11] = ((j23 >>> 55) ^ (j24 << 4)) ^ (j25 << 63);
        jArr[12] = (j24 >>> 60) ^ (j25 >>> 1);
        jArr[13] = 0;
    }

    protected static void f(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        jArr2[0] = j11 & 576460752303423487L;
        jArr2[1] = ((j11 >>> 59) ^ (j12 << 5)) & 576460752303423487L;
        jArr2[2] = ((j12 >>> 54) ^ (j13 << 10)) & 576460752303423487L;
        jArr2[3] = ((j13 >>> 49) ^ (j14 << 15)) & 576460752303423487L;
        jArr2[4] = ((j14 >>> 44) ^ (j15 << 20)) & 576460752303423487L;
        jArr2[5] = ((j15 >>> 39) ^ (j16 << 25)) & 576460752303423487L;
        jArr2[6] = (j16 >>> 34) ^ (j17 << 30);
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        f(jArr, jArr4);
        f(jArr2, jArr5);
        for (int i11 = 0; i11 < 7; i11++) {
            h(jArr4, jArr5[i11], jArr3, i11);
        }
        e(jArr3);
    }

    protected static void h(long[] jArr, long j11, long[] jArr2, int i11) {
        long j12 = j11 << 1;
        long j13 = j12 ^ j11;
        long j14 = j12 << 1;
        long j15 = j13 << 1;
        long[] jArr3 = {0, j11, j12, j13, j14, j14 ^ j11, j15, j15 ^ j11};
        for (int i12 = 0; i12 < 7; i12++) {
            long j16 = jArr[i12];
            int i13 = (int) j16;
            long j17 = jArr3[i13 & 7] ^ (jArr3[(i13 >>> 3) & 7] << 3);
            long j18 = 0;
            int i14 = 54;
            do {
                int i15 = (int) (j16 >>> i14);
                long j19 = jArr3[i15 & 7] ^ (jArr3[(i15 >>> 3) & 7] << 3);
                j17 ^= j19 << i14;
                j18 ^= j19 >>> (-i14);
                i14 -= 6;
            } while (i14 > 0);
            int i16 = i11 + i12;
            jArr2[i16] = jArr2[i16] ^ (576460752303423487L & j17);
            int i17 = i16 + 1;
            jArr2[i17] = jArr2[i17] ^ ((j17 >>> 59) ^ (j18 << 5));
        }
    }

    protected static void i(long[] jArr, long[] jArr2) {
        for (int i11 = 0; i11 < 6; i11++) {
            pj0.a.c(jArr[i11], jArr2, i11 << 1);
        }
        jArr2[12] = pj0.a.b((int) jArr[6]);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (pj0.j.g(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = pj0.j.b();
        long[] jArrB2 = pj0.j.b();
        long[] jArrB3 = pj0.j.b();
        p(jArr, jArrB);
        r(jArrB, 1, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB2, 1, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 3, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 6, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 12, jArrB2);
        k(jArrB, jArrB2, jArrB3);
        r(jArrB3, 24, jArrB);
        r(jArrB, 24, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 48, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, 96, jArrB2);
        k(jArrB, jArrB2, jArrB);
        r(jArrB, BR.speedTagValue, jArrB2);
        k(jArrB, jArrB2, jArrB);
        k(jArrB, jArrB3, jArr2);
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.j.c();
        g(jArr, jArr2, jArrC);
        m(jArrC, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.j.c();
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
        long j19 = jArr[12];
        long j21 = j16 ^ (j19 << 39);
        long j22 = j17 ^ ((j19 >>> 25) ^ (j19 << 62));
        long j23 = j18 ^ (j19 >>> 2);
        long j24 = jArr[11];
        long j25 = j15 ^ (j24 << 39);
        long j26 = j21 ^ ((j24 >>> 25) ^ (j24 << 62));
        long j27 = j22 ^ (j24 >>> 2);
        long j28 = jArr[10];
        long j29 = j14 ^ (j28 << 39);
        long j31 = j25 ^ ((j28 >>> 25) ^ (j28 << 62));
        long j32 = j26 ^ (j28 >>> 2);
        long j33 = jArr[9];
        long j34 = j13 ^ (j33 << 39);
        long j35 = j29 ^ ((j33 >>> 25) ^ (j33 << 62));
        long j36 = j31 ^ (j33 >>> 2);
        long j37 = jArr[8];
        long j38 = j11 ^ (j23 << 39);
        long j39 = (j12 ^ (j37 << 39)) ^ ((j23 >>> 25) ^ (j23 << 62));
        long j41 = (j34 ^ ((j37 >>> 25) ^ (j37 << 62))) ^ (j23 >>> 2);
        long j42 = j27 >>> 25;
        jArr2[0] = j38 ^ j42;
        jArr2[1] = (j42 << 23) ^ j39;
        jArr2[2] = j41;
        jArr2[3] = j35 ^ (j37 >>> 2);
        jArr2[4] = j36;
        jArr2[5] = j32;
        jArr2[6] = j27 & 33554431;
    }

    public static void n(long[] jArr, int i11) {
        int i12 = i11 + 6;
        long j11 = jArr[i12];
        long j12 = j11 >>> 25;
        jArr[i11] = jArr[i11] ^ j12;
        int i13 = i11 + 1;
        jArr[i13] = (j12 << 23) ^ jArr[i13];
        jArr[i12] = j11 & 33554431;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long jG = pj0.a.g(jArr[0]);
        long jG2 = pj0.a.g(jArr[1]);
        long j11 = (jG & 4294967295L) | (jG2 << 32);
        long j12 = (jG >>> 32) | (jG2 & (-4294967296L));
        long jG3 = pj0.a.g(jArr[2]);
        long jG4 = pj0.a.g(jArr[3]);
        long j13 = (jG3 & 4294967295L) | (jG4 << 32);
        long j14 = (jG3 >>> 32) | (jG4 & (-4294967296L));
        long jG5 = pj0.a.g(jArr[4]);
        long jG6 = pj0.a.g(jArr[5]);
        long j15 = (jG5 >>> 32) | (jG6 & (-4294967296L));
        long jG7 = pj0.a.g(jArr[6]);
        long j16 = jG7 & 4294967295L;
        long j17 = jG7 >>> 32;
        jArr2[0] = j11 ^ (j12 << 44);
        jArr2[1] = (j13 ^ (j14 << 44)) ^ (j12 >>> 20);
        jArr2[2] = (((jG5 & 4294967295L) | (jG6 << 32)) ^ (j15 << 44)) ^ (j14 >>> 20);
        jArr2[3] = (((j17 << 44) ^ j16) ^ (j15 >>> 20)) ^ (j12 << 13);
        jArr2[4] = (j12 >>> 51) ^ ((j17 >>> 20) ^ (j14 << 13));
        jArr2[5] = (j15 << 13) ^ (j14 >>> 51);
        jArr2[6] = (j17 << 13) ^ (j15 >>> 51);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(13);
        i(jArr, jArrM);
        m(jArrM, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] jArrM = pj0.m.m(13);
        i(jArr, jArrM);
        b(jArr2, jArrM, jArr2);
    }

    public static void r(long[] jArr, int i11, long[] jArr2) {
        long[] jArrM = pj0.m.m(13);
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
        return ((int) jArr[0]) & 1;
    }
}
