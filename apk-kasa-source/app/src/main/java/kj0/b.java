package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80873a = {-1, -1, -1, -3};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80874b = {1, 0, 0, 4, -2, -1, 3, -4};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80875c = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.c.a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && pj0.c.n(iArr3, f80873a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && pj0.c.n(iArr2, f80873a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j13;
            long j14 = (j13 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j14;
            j12 = j14 >> 32;
        }
        iArr[3] = (int) (j12 + (4294967295L & ((long) iArr[3])) + 2);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrK = pj0.c.k(bigInteger);
        if ((iArrK[3] >>> 1) >= 2147483646) {
            int[] iArr = f80873a;
            if (pj0.c.n(iArrK, iArr)) {
                pj0.c.w(iArr, iArrK);
            }
        }
        return iArrK;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrG = pj0.c.g();
        pj0.c.s(iArr, iArr2, iArrG);
        h(iArrG, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.c.t(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && pj0.g.s(iArr3, f80874b))) {
            int[] iArr4 = f80875c;
            pj0.m.e(iArr4.length, iArr4, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.c.q(iArr)) {
            pj0.c.z(iArr2);
        } else {
            pj0.c.v(f80873a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & 4294967295L;
        long j12 = ((long) iArr[1]) & 4294967295L;
        long j13 = ((long) iArr[2]) & 4294967295L;
        long j14 = ((long) iArr[3]) & 4294967295L;
        long j15 = ((long) iArr[4]) & 4294967295L;
        long j16 = ((long) iArr[5]) & 4294967295L;
        long j17 = ((long) iArr[6]) & 4294967295L;
        long j18 = ((long) iArr[7]) & 4294967295L;
        long j19 = j14 + j18;
        long j21 = j17 + (j18 << 1);
        long j22 = j13 + j21;
        long j23 = j16 + (j21 << 1);
        long j24 = j12 + j23;
        long j25 = j15 + (j23 << 1);
        long j26 = j11 + j25;
        iArr2[0] = (int) j26;
        long j27 = j24 + (j26 >>> 32);
        iArr2[1] = (int) j27;
        long j28 = j22 + (j27 >>> 32);
        iArr2[2] = (int) j28;
        long j29 = j19 + (j25 << 1) + (j28 >>> 32);
        iArr2[3] = (int) j29;
        i((int) (j29 >>> 32), iArr2);
    }

    public static void i(int i11, int[] iArr) {
        while (i11 != 0) {
            long j11 = ((long) i11) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + (4294967295L & ((long) iArr[3])) + (j11 << 1);
            iArr[3] = (int) j16;
            i11 = (int) (j16 >> 32);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrG = pj0.c.g();
        pj0.c.u(iArr, iArrG);
        h(iArrG, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrG = pj0.c.g();
        pj0.c.u(iArr, iArrG);
        while (true) {
            h(iArrG, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.c.u(iArr2, iArrG);
            }
        }
    }

    private static void l(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j13;
            long j14 = (j13 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j14;
            j12 = j14 >> 32;
        }
        iArr[3] = (int) (j12 + ((4294967295L & ((long) iArr[3])) - 2));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.c.v(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (pj0.m.G(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && pj0.c.n(iArr2, f80873a))) {
            c(iArr2);
        }
    }
}
