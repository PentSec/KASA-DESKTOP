package jj0;

import java.math.BigInteger;
import pj0.g;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80178a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80179b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && g.s(iArr3, f80178a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (m.u(8, iArr, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && g.s(iArr2, f80178a))) {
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
        long j14 = j12 + ((((long) iArr[2]) & 4294967295L) - 1);
        iArr[2] = (int) j14;
        long j15 = (j14 >> 32) + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j17;
            long j18 = (j17 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j18;
            long j19 = (j18 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j19;
            j16 = j19 >> 32;
        }
        iArr[7] = (int) (j16 + (4294967295L & ((long) iArr[7])) + 1);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrO = g.o(bigInteger);
        if ((iArrO[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = f80178a;
            if (g.s(iArrO, iArr)) {
                g.I(iArr, iArrO);
            }
        }
        return iArrO;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrJ = g.j();
        g.y(iArr, iArr2, iArrJ);
        h(iArrJ, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.C(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && m.s(16, iArr3, f80179b))) {
            m.P(16, f80179b, iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.v(iArr)) {
            g.L(iArr2);
        } else {
            g.H(f80178a, iArr, iArr2);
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
        long j19 = j13 + j14;
        long j21 = j16 + j17;
        long j22 = j21 + (j18 << 1);
        long j23 = j11 + j12 + j21;
        long j24 = j19 + j15 + j18 + j23;
        long j25 = (((long) iArr[0]) & 4294967295L) + j24 + j16 + j17 + j18 + 0;
        iArr2[0] = (int) j25;
        long j26 = (j25 >> 32) + (((((long) iArr[1]) & 4294967295L) + j24) - j11) + j17 + j18;
        iArr2[1] = (int) j26;
        long j27 = (j26 >> 32) + ((((long) iArr[2]) & 4294967295L) - j23);
        iArr2[2] = (int) j27;
        long j28 = (j27 >> 32) + ((((((long) iArr[3]) & 4294967295L) + j24) - j12) - j13) + j16;
        iArr2[3] = (int) j28;
        long j29 = (j28 >> 32) + ((((((long) iArr[4]) & 4294967295L) + j24) - j19) - j11) + j17;
        iArr2[4] = (int) j29;
        long j31 = (j29 >> 32) + (((long) iArr[5]) & 4294967295L) + j22 + j13;
        iArr2[5] = (int) j31;
        long j32 = (j31 >> 32) + (((long) iArr[6]) & 4294967295L) + j14 + j17 + j18;
        iArr2[6] = (int) j32;
        long j33 = (j32 >> 32) + (4294967295L & ((long) iArr[7])) + j24 + j22 + j15;
        iArr2[7] = (int) j33;
        i((int) (j33 >> 32), iArr2);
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
            long j16 = j14 + ((((long) iArr[2]) & 4294967295L) - j12);
            iArr[2] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[3]) & 4294967295L) + j12;
            iArr[3] = (int) j17;
            long j18 = j17 >> 32;
            if (j18 != 0) {
                long j19 = j18 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j19;
                long j21 = (j19 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j21;
                long j22 = (j21 >> 32) + (((long) iArr[6]) & 4294967295L);
                iArr[6] = (int) j22;
                j18 = j22 >> 32;
            }
            long j23 = j18 + (4294967295L & ((long) iArr[7])) + j12;
            iArr[7] = (int) j23;
            j11 = j23 >> 32;
        } else {
            j11 = 0;
        }
        if (j11 != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && g.s(iArr, f80178a))) {
            c(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrJ = g.j();
        g.F(iArr, iArrJ);
        h(iArrJ, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrJ = g.j();
        g.F(iArr, iArrJ);
        while (true) {
            h(iArrJ, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                g.F(iArr2, iArrJ);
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
        long j14 = j12 + (((long) iArr[2]) & 4294967295L) + 1;
        iArr[2] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j17;
            long j18 = (j17 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j18;
            long j19 = (j18 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j19;
            j16 = j19 >> 32;
        }
        iArr[7] = (int) (j16 + ((4294967295L & ((long) iArr[7])) - 1));
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.H(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (m.G(8, iArr, 0, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && g.s(iArr2, f80178a))) {
            c(iArr2);
        }
    }
}
