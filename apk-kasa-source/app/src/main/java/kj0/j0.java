package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80943a = {-1, -1, -1, 0, 0, 0, 1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80944b = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && pj0.g.s(iArr3, f80943a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && pj0.g.s(iArr2, f80943a))) {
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
        long j15 = j12 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j17;
            long j18 = (j17 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j18;
            j16 = j18 >> 32;
        }
        long j19 = j16 + ((((long) iArr[6]) & 4294967295L) - 1);
        iArr[6] = (int) j19;
        iArr[7] = (int) ((j19 >> 32) + (4294967295L & ((long) iArr[7])) + 1);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrO = pj0.g.o(bigInteger);
        if (iArrO[7] == -1) {
            int[] iArr = f80943a;
            if (pj0.g.s(iArrO, iArr)) {
                pj0.g.I(iArr, iArrO);
            }
        }
        return iArrO;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrJ = pj0.g.j();
        pj0.g.y(iArr, iArr2, iArrJ);
        h(iArrJ, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.C(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && pj0.m.s(16, iArr3, f80944b))) {
            pj0.m.P(16, f80944b, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.g.v(iArr)) {
            pj0.g.L(iArr2);
        } else {
            pj0.g.H(f80943a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[8]) & 4294967295L;
        long j12 = ((long) iArr[9]) & 4294967295L;
        long j13 = ((long) iArr[10]) & 4294967295L;
        long j14 = ((long) iArr[11]) & 4294967295L;
        long j15 = ((long) iArr[12]) & 4294967295L;
        long j16 = ((long) iArr[13]) & 4294967295L;
        long j17 = ((long) iArr[14]) & 4294967295L;
        long j18 = ((long) iArr[15]) & 4294967295L;
        long j19 = j11 - 6;
        long j21 = j19 + j12;
        long j22 = j12 + j13;
        long j23 = (j13 + j14) - j18;
        long j24 = j14 + j15;
        long j25 = j15 + j16;
        long j26 = j16 + j17;
        long j27 = j17 + j18;
        long j28 = j26 - j21;
        long j29 = (((((long) iArr[0]) & 4294967295L) - j24) - j28) + 0;
        iArr2[0] = (int) j29;
        long j31 = (j29 >> 32) + ((((((long) iArr[1]) & 4294967295L) + j22) - j25) - j27);
        iArr2[1] = (int) j31;
        long j32 = (j31 >> 32) + (((((long) iArr[2]) & 4294967295L) + j23) - j26);
        iArr2[2] = (int) j32;
        long j33 = (j32 >> 32) + ((((((long) iArr[3]) & 4294967295L) + (j24 << 1)) + j28) - j27);
        iArr2[3] = (int) j33;
        long j34 = (j33 >> 32) + ((((((long) iArr[4]) & 4294967295L) + (j25 << 1)) + j17) - j22);
        iArr2[4] = (int) j34;
        long j35 = (j34 >> 32) + (((((long) iArr[5]) & 4294967295L) + (j26 << 1)) - j23);
        iArr2[5] = (int) j35;
        long j36 = (j35 >> 32) + (((long) iArr[6]) & 4294967295L) + (j27 << 1) + j28;
        iArr2[6] = (int) j36;
        long j37 = (j36 >> 32) + (((((((long) iArr[7]) & 4294967295L) + (j18 << 1)) + j19) - j23) - j25);
        iArr2[7] = (int) j37;
        i((int) ((j37 >> 32) + 6), iArr2);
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
                long j16 = (j15 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j16;
                j14 = j16 >> 32;
            }
            long j17 = j14 + ((((long) iArr[3]) & 4294967295L) - j12);
            iArr[3] = (int) j17;
            long j18 = j17 >> 32;
            if (j18 != 0) {
                long j19 = j18 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j19;
                long j21 = (j19 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j21;
                j18 = j21 >> 32;
            }
            long j22 = j18 + ((((long) iArr[6]) & 4294967295L) - j12);
            iArr[6] = (int) j22;
            long j23 = (j22 >> 32) + (4294967295L & ((long) iArr[7])) + j12;
            iArr[7] = (int) j23;
            j11 = j23 >> 32;
        } else {
            j11 = 0;
        }
        if (j11 != 0 || (iArr[7] == -1 && pj0.g.s(iArr, f80943a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrJ = pj0.g.j();
        pj0.g.F(iArr, iArrJ);
        h(iArrJ, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrJ = pj0.g.j();
        pj0.g.F(iArr, iArrJ);
        while (true) {
            h(iArrJ, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.g.F(iArr2, iArrJ);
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
        long j15 = j12 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j17;
            long j18 = (j17 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j18;
            j16 = j18 >> 32;
        }
        long j19 = j16 + (((long) iArr[6]) & 4294967295L) + 1;
        iArr[6] = (int) j19;
        iArr[7] = (int) ((j19 >> 32) + ((4294967295L & ((long) iArr[7])) - 1));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.H(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (pj0.m.G(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && pj0.g.s(iArr2, f80943a))) {
            c(iArr2);
        }
    }
}
