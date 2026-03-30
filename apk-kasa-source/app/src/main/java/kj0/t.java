package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f81022a = {-1, -1, -2, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f81023b = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f81024c = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && pj0.e.r(iArr3, f81022a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && pj0.e.r(iArr2, f81022a))) {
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
            j12 = j13 >> 32;
        }
        long j14 = j12 + (4294967295L & ((long) iArr[2])) + 1;
        iArr[2] = (int) j14;
        if ((j14 >> 32) != 0) {
            pj0.m.v(6, iArr, 3);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrN = pj0.e.n(bigInteger);
        if (iArrN[5] == -1) {
            int[] iArr = f81022a;
            if (pj0.e.r(iArrN, iArr)) {
                pj0.e.G(iArr, iArrN);
            }
        }
        return iArrN;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrI = pj0.e.i();
        pj0.e.x(iArr, iArr2, iArrI);
        h(iArrI, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.B(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && pj0.m.s(12, iArr3, f81023b))) {
            int[] iArr4 = f81024c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(12, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.e.u(iArr)) {
            pj0.e.J(iArr2);
        } else {
            pj0.e.F(f81022a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[6]) & 4294967295L;
        long j12 = ((long) iArr[7]) & 4294967295L;
        long j13 = ((long) iArr[8]) & 4294967295L;
        long j14 = ((long) iArr[9]) & 4294967295L;
        long j15 = (((long) iArr[10]) & 4294967295L) + j11;
        long j16 = (((long) iArr[11]) & 4294967295L) + j12;
        long j17 = (((long) iArr[0]) & 4294967295L) + j15 + 0;
        int i11 = (int) j17;
        long j18 = (j17 >> 32) + (((long) iArr[1]) & 4294967295L) + j16;
        int i12 = (int) j18;
        iArr2[1] = i12;
        long j19 = j15 + j13;
        long j21 = j16 + j14;
        long j22 = (j18 >> 32) + (((long) iArr[2]) & 4294967295L) + j19;
        long j23 = j22 & 4294967295L;
        long j24 = (j22 >> 32) + (((long) iArr[3]) & 4294967295L) + j21;
        iArr2[3] = (int) j24;
        long j25 = j21 - j12;
        long j26 = (j24 >> 32) + (((long) iArr[4]) & 4294967295L) + (j19 - j11);
        iArr2[4] = (int) j26;
        long j27 = (j26 >> 32) + (((long) iArr[5]) & 4294967295L) + j25;
        iArr2[5] = (int) j27;
        long j28 = j27 >> 32;
        long j29 = j23 + j28;
        long j31 = j28 + (((long) i11) & 4294967295L);
        iArr2[0] = (int) j31;
        long j32 = j31 >> 32;
        if (j32 != 0) {
            long j33 = j32 + (4294967295L & ((long) i12));
            iArr2[1] = (int) j33;
            j29 += j33 >> 32;
        }
        iArr2[2] = (int) j29;
        if (((j29 >> 32) == 0 || pj0.m.v(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && pj0.e.r(iArr2, f81022a))) {
            return;
        }
        c(iArr2);
    }

    public static void i(int i11, int[] iArr) {
        long j11;
        if (i11 != 0) {
            long j12 = ((long) i11) & 4294967295L;
            long j13 = (((long) iArr[0]) & 4294967295L) + j12 + 0;
            iArr[0] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j15;
                j14 = j15 >> 32;
            }
            long j16 = j14 + (4294967295L & ((long) iArr[2])) + j12;
            iArr[2] = (int) j16;
            j11 = j16 >> 32;
        } else {
            j11 = 0;
        }
        if ((j11 == 0 || pj0.m.v(6, iArr, 3) == 0) && !(iArr[5] == -1 && pj0.e.r(iArr, f81022a))) {
            return;
        }
        c(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrI = pj0.e.i();
        pj0.e.D(iArr, iArrI);
        h(iArrI, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrI = pj0.e.i();
        pj0.e.D(iArr, iArrI);
        while (true) {
            h(iArrI, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.e.D(iArr2, iArrI);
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
            j12 = j13 >> 32;
        }
        long j14 = j12 + ((4294967295L & ((long) iArr[2])) - 1);
        iArr[2] = (int) j14;
        if ((j14 >> 32) != 0) {
            pj0.m.o(6, iArr, 3);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.F(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (pj0.m.G(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && pj0.e.r(iArr2, f81022a))) {
            c(iArr2);
        }
    }
}
