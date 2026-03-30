package kj0;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f81004a = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    private static void a(long[] jArr, int i11, long[] jArr2, int i12, long[] jArr3, int i13) {
        for (int i14 = 0; i14 < 9; i14++) {
            jArr3[i13 + i14] = jArr[i11 + i14] ^ jArr2[i12 + i14];
        }
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i11 = 0; i11 < 9; i11++) {
            jArr3[i11] = jArr[i11] ^ jArr2[i11];
        }
    }

    private static void c(long[] jArr, int i11, long[] jArr2, int i12, long[] jArr3, int i13) {
        for (int i14 = 0; i14 < 9; i14++) {
            int i15 = i13 + i14;
            jArr3[i15] = jArr3[i15] ^ (jArr[i11 + i14] ^ jArr2[i12 + i14]);
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i11 = 0; i11 < 9; i11++) {
            jArr3[i11] = jArr3[i11] ^ (jArr[i11] ^ jArr2[i11]);
        }
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i11 = 0; i11 < 18; i11++) {
            jArr3[i11] = jArr[i11] ^ jArr2[i11];
        }
    }

    public static void f(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i11 = 1; i11 < 9; i11++) {
            jArr2[i11] = jArr[i11];
        }
    }

    public static long[] g(BigInteger bigInteger) {
        long[] jArrE = pj0.l.e(bigInteger);
        r(jArrE, 0);
        return jArrE;
    }

    protected static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        i(jArr, p(jArr2), jArr3);
    }

    protected static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i11 = 56; i11 >= 0; i11 -= 8) {
            for (int i12 = 1; i12 < 9; i12 += 2) {
                int i13 = (int) (jArr[i12] >>> i11);
                c(jArr2, (i13 & 15) * 9, jArr2, (((i13 >>> 4) & 15) + 16) * 9, jArr3, i12 - 1);
            }
            pj0.m.K(16, jArr3, 0, 8, 0L);
        }
        for (int i14 = 56; i14 >= 0; i14 -= 8) {
            for (int i15 = 0; i15 < 9; i15 += 2) {
                int i16 = (int) (jArr[i15] >>> i14);
                c(jArr2, (i16 & 15) * 9, jArr2, (((i16 >>> 4) & 15) + 16) * 9, jArr3, i15);
            }
            if (i14 > 0) {
                pj0.m.K(18, jArr3, 0, 8, 0L);
            }
        }
    }

    protected static void j(long[] jArr, long[] jArr2) {
        for (int i11 = 0; i11 < 9; i11++) {
            pj0.a.c(jArr[i11], jArr2, i11 << 1);
        }
    }

    public static void k(long[] jArr, long[] jArr2) {
        if (pj0.l.g(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrB = pj0.l.b();
        long[] jArrB2 = pj0.l.b();
        long[] jArrB3 = pj0.l.b();
        t(jArr, jArrB3);
        t(jArrB3, jArrB);
        t(jArrB, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB, 2, jArrB2);
        l(jArrB, jArrB2, jArrB);
        l(jArrB, jArrB3, jArrB);
        v(jArrB, 5, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB2, 5, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB, 15, jArrB2);
        l(jArrB, jArrB2, jArrB3);
        v(jArrB3, 30, jArrB);
        v(jArrB, 30, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB, 60, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB2, 60, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB, 180, jArrB2);
        l(jArrB, jArrB2, jArrB);
        v(jArrB2, 180, jArrB2);
        l(jArrB, jArrB2, jArrB);
        l(jArrB, jArrB3, jArr2);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.l.c();
        h(jArr, jArr2, jArrC);
        q(jArrC, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.l.c();
        h(jArr, jArr2, jArrC);
        e(jArr3, jArrC, jArr3);
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.l.c();
        i(jArr, jArr2, jArrC);
        q(jArrC, jArr3);
    }

    public static void o(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrC = pj0.l.c();
        i(jArr, jArr2, jArrC);
        e(jArr3, jArrC, jArr3);
    }

    public static long[] p(long[] jArr) {
        long[] jArr2 = new long[288];
        int i11 = 0;
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i12 = 7;
        while (i12 > 0) {
            int i13 = i11 + 18;
            pj0.m.H(9, jArr2, i13 >>> 1, 0L, jArr2, i13);
            r(jArr2, i13);
            a(jArr2, 9, jArr2, i13, jArr2, i13 + 9);
            i12--;
            i11 = i13;
        }
        pj0.m.L(BR.monthSelectedListener, jArr2, 0, 4, 0L, jArr2, BR.monthSelectedListener);
        return jArr2;
    }

    public static void q(long[] jArr, long[] jArr2) {
        long j11 = jArr[9];
        long j12 = jArr[17];
        long j13 = (((j11 ^ (j12 >>> 59)) ^ (j12 >>> 57)) ^ (j12 >>> 54)) ^ (j12 >>> 49);
        long j14 = (j12 << 15) ^ (((jArr[8] ^ (j12 << 5)) ^ (j12 << 7)) ^ (j12 << 10));
        for (int i11 = 16; i11 >= 10; i11--) {
            long j15 = jArr[i11];
            jArr2[i11 - 8] = (((j14 ^ (j15 >>> 59)) ^ (j15 >>> 57)) ^ (j15 >>> 54)) ^ (j15 >>> 49);
            j14 = (((jArr[i11 - 9] ^ (j15 << 5)) ^ (j15 << 7)) ^ (j15 << 10)) ^ (j15 << 15);
        }
        jArr2[1] = (((j14 ^ (j13 >>> 59)) ^ (j13 >>> 57)) ^ (j13 >>> 54)) ^ (j13 >>> 49);
        long j16 = (j13 << 15) ^ (((jArr[0] ^ (j13 << 5)) ^ (j13 << 7)) ^ (j13 << 10));
        long j17 = jArr2[8];
        long j18 = j17 >>> 59;
        jArr2[0] = (((j16 ^ j18) ^ (j18 << 2)) ^ (j18 << 5)) ^ (j18 << 10);
        jArr2[8] = 576460752303423487L & j17;
    }

    public static void r(long[] jArr, int i11) {
        int i12 = i11 + 8;
        long j11 = jArr[i12];
        long j12 = j11 >>> 59;
        jArr[i11] = ((j12 << 10) ^ (((j12 << 2) ^ j12) ^ (j12 << 5))) ^ jArr[i11];
        jArr[i12] = j11 & 576460752303423487L;
    }

    public static void s(long[] jArr, long[] jArr2) {
        long[] jArrB = pj0.l.b();
        long[] jArrB2 = pj0.l.b();
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = i11 + 1;
            long jG = pj0.a.g(jArr[i11]);
            i11 = i13 + 1;
            long jG2 = pj0.a.g(jArr[i13]);
            jArrB[i12] = (4294967295L & jG) | (jG2 << 32);
            jArrB2[i12] = (jG >>> 32) | ((-4294967296L) & jG2);
        }
        long jG3 = pj0.a.g(jArr[i11]);
        jArrB[4] = 4294967295L & jG3;
        jArrB2[4] = jG3 >>> 32;
        l(jArrB2, f81004a, jArr2);
        b(jArr2, jArrB, jArr2);
    }

    public static void t(long[] jArr, long[] jArr2) {
        long[] jArrC = pj0.l.c();
        j(jArr, jArrC);
        q(jArrC, jArr2);
    }

    public static void u(long[] jArr, long[] jArr2) {
        long[] jArrC = pj0.l.c();
        j(jArr, jArrC);
        e(jArr2, jArrC, jArr2);
    }

    public static void v(long[] jArr, int i11, long[] jArr2) {
        long[] jArrC = pj0.l.c();
        j(jArr, jArrC);
        while (true) {
            q(jArrC, jArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                j(jArr2, jArrC);
            }
        }
    }

    public static int w(long[] jArr) {
        long j11 = jArr[0];
        long j12 = jArr[8];
        return ((int) ((j11 ^ (j12 >>> 49)) ^ (j12 >>> 57))) & 1;
    }
}
