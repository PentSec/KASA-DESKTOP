package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80975a = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80976b = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80977c = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.m.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && pj0.m.s(12, iArr3, f80975a))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.m.a(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && pj0.m.s(24, iArr3, f80976b))) {
            int[] iArr4 = f80977c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(24, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (pj0.m.u(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && pj0.m.s(12, iArr2, f80975a))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[1]) & 4294967295L) - 1);
        iArr[1] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j14;
            j13 = j14 >> 32;
        }
        long j15 = j13 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j15;
        long j16 = (j15 >> 32) + (4294967295L & ((long) iArr[4])) + 1;
        iArr[4] = (int) j16;
        if ((j16 >> 32) != 0) {
            pj0.m.v(12, iArr, 5);
        }
    }

    public static int[] e(BigInteger bigInteger) {
        int[] iArrQ = pj0.m.q(384, bigInteger);
        if (iArrQ[11] == -1) {
            int[] iArr = f80975a;
            if (pj0.m.s(12, iArrQ, iArr)) {
                pj0.m.P(12, iArr, iArrQ);
            }
        }
        return iArrQ;
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrL = pj0.m.l(24);
        pj0.i.a(iArr, iArr2, iArrL);
        h(iArrL, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.m.y(12, iArr)) {
            pj0.m.S(12, iArr2);
        } else {
            pj0.m.M(12, f80975a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[16]) & 4294967295L;
        long j12 = ((long) iArr[17]) & 4294967295L;
        long j13 = ((long) iArr[18]) & 4294967295L;
        long j14 = ((long) iArr[19]) & 4294967295L;
        long j15 = ((long) iArr[20]) & 4294967295L;
        long j16 = ((long) iArr[21]) & 4294967295L;
        long j17 = ((long) iArr[22]) & 4294967295L;
        long j18 = ((long) iArr[23]) & 4294967295L;
        long j19 = ((((long) iArr[12]) & 4294967295L) + j15) - 1;
        long j21 = (((long) iArr[13]) & 4294967295L) + j17;
        long j22 = (((long) iArr[14]) & 4294967295L) + j17 + j18;
        long j23 = (((long) iArr[15]) & 4294967295L) + j18;
        long j24 = j12 + j16;
        long j25 = j16 - j18;
        long j26 = j17 - j18;
        long j27 = j19 + j25;
        long j28 = (((long) iArr[0]) & 4294967295L) + j27 + 0;
        iArr2[0] = (int) j28;
        long j29 = (j28 >> 32) + (((((long) iArr[1]) & 4294967295L) + j18) - j19) + j21;
        iArr2[1] = (int) j29;
        long j31 = (j29 >> 32) + (((((long) iArr[2]) & 4294967295L) - j16) - j21) + j22;
        iArr2[2] = (int) j31;
        long j32 = (j31 >> 32) + ((((long) iArr[3]) & 4294967295L) - j22) + j23 + j27;
        iArr2[3] = (int) j32;
        long j33 = (j32 >> 32) + (((((((long) iArr[4]) & 4294967295L) + j11) + j16) + j21) - j23) + j27;
        iArr2[4] = (int) j33;
        long j34 = (j33 >> 32) + ((((long) iArr[5]) & 4294967295L) - j11) + j21 + j22 + j24;
        iArr2[5] = (int) j34;
        long j35 = (j34 >> 32) + (((((long) iArr[6]) & 4294967295L) + j13) - j12) + j22 + j23;
        iArr2[6] = (int) j35;
        long j36 = (j35 >> 32) + ((((((long) iArr[7]) & 4294967295L) + j11) + j14) - j13) + j23;
        iArr2[7] = (int) j36;
        long j37 = (j36 >> 32) + (((((((long) iArr[8]) & 4294967295L) + j11) + j12) + j15) - j14);
        iArr2[8] = (int) j37;
        long j38 = (j37 >> 32) + (((((long) iArr[9]) & 4294967295L) + j13) - j15) + j24;
        iArr2[9] = (int) j38;
        long j39 = (j38 >> 32) + ((((((long) iArr[10]) & 4294967295L) + j13) + j14) - j25) + j26;
        iArr2[10] = (int) j39;
        long j41 = (j39 >> 32) + ((((((long) iArr[11]) & 4294967295L) + j14) + j15) - j26);
        iArr2[11] = (int) j41;
        i((int) ((j41 >> 32) + 1), iArr2);
    }

    public static void i(int i11, int[] iArr) {
        long j11;
        if (i11 != 0) {
            long j12 = ((long) i11) & 4294967295L;
            long j13 = (((long) iArr[0]) & 4294967295L) + j12 + 0;
            iArr[0] = (int) j13;
            long j14 = (j13 >> 32) + ((((long) iArr[1]) & 4294967295L) - j12);
            iArr[1] = (int) j14;
            long j15 = j14 >> 32;
            if (j15 != 0) {
                long j16 = j15 + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j16;
                j15 = j16 >> 32;
            }
            long j17 = j15 + (((long) iArr[3]) & 4294967295L) + j12;
            iArr[3] = (int) j17;
            long j18 = (j17 >> 32) + (4294967295L & ((long) iArr[4])) + j12;
            iArr[4] = (int) j18;
            j11 = j18 >> 32;
        } else {
            j11 = 0;
        }
        if ((j11 == 0 || pj0.m.v(12, iArr, 5) == 0) && !(iArr[11] == -1 && pj0.m.s(12, iArr, f80975a))) {
            return;
        }
        d(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrL = pj0.m.l(24);
        pj0.i.b(iArr, iArrL);
        h(iArrL, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrL = pj0.m.l(24);
        pj0.i.b(iArr, iArrL);
        while (true) {
            h(iArrL, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.i.b(iArr2, iArrL);
            }
        }
    }

    private static void l(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j11;
        long j12 = (j11 >> 32) + (((long) iArr[1]) & 4294967295L) + 1;
        iArr[1] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            long j14 = j13 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j14;
            j13 = j14 >> 32;
        }
        long j15 = j13 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j15;
        long j16 = (j15 >> 32) + ((4294967295L & ((long) iArr[4])) - 1);
        iArr[4] = (int) j16;
        if ((j16 >> 32) != 0) {
            pj0.m.o(12, iArr, 5);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.m.M(12, iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (pj0.m.G(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && pj0.m.s(12, iArr2, f80975a))) {
            d(iArr2);
        }
    }
}
