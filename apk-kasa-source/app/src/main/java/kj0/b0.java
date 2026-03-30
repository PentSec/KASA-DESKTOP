package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80876a = {1, 0, 0, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80877b = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80878c = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && pj0.f.j(iArr3, f80876a))) {
            c(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && pj0.f.j(iArr2, f80876a))) {
            c(iArr2);
        }
    }

    private static void c(int[] iArr) {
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
        long j15 = j12 + (4294967295L & ((long) iArr[3])) + 1;
        iArr[3] = (int) j15;
        if ((j15 >> 32) != 0) {
            pj0.m.v(7, iArr, 4);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrH = pj0.f.h(bigInteger);
        if (iArrH[6] == -1) {
            int[] iArr = f80876a;
            if (pj0.f.j(iArrH, iArr)) {
                pj0.f.t(iArr, iArrH);
            }
        }
        return iArrH;
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrF = pj0.f.f();
        pj0.f.m(iArr, iArr2, iArrF);
        h(iArrF, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.q(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && pj0.m.s(14, iArr3, f80877b))) {
            int[] iArr4 = f80878c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(14, iArr3, iArr4.length);
            }
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.f.l(iArr)) {
            pj0.f.v(iArr2);
        } else {
            pj0.f.s(f80876a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[10]) & 4294967295L;
        long j12 = ((long) iArr[11]) & 4294967295L;
        long j13 = ((long) iArr[12]) & 4294967295L;
        long j14 = ((long) iArr[13]) & 4294967295L;
        long j15 = ((((long) iArr[7]) & 4294967295L) + j12) - 1;
        long j16 = (((long) iArr[8]) & 4294967295L) + j13;
        long j17 = (((long) iArr[9]) & 4294967295L) + j14;
        long j18 = ((((long) iArr[0]) & 4294967295L) - j15) + 0;
        long j19 = j18 & 4294967295L;
        long j21 = (j18 >> 32) + ((((long) iArr[1]) & 4294967295L) - j16);
        int i11 = (int) j21;
        iArr2[1] = i11;
        long j22 = (j21 >> 32) + ((((long) iArr[2]) & 4294967295L) - j17);
        int i12 = (int) j22;
        iArr2[2] = i12;
        long j23 = (j22 >> 32) + (((((long) iArr[3]) & 4294967295L) + j15) - j11);
        long j24 = j23 & 4294967295L;
        long j25 = (j23 >> 32) + (((((long) iArr[4]) & 4294967295L) + j16) - j12);
        iArr2[4] = (int) j25;
        long j26 = (j25 >> 32) + (((((long) iArr[5]) & 4294967295L) + j17) - j13);
        iArr2[5] = (int) j26;
        long j27 = (j26 >> 32) + (((((long) iArr[6]) & 4294967295L) + j11) - j14);
        iArr2[6] = (int) j27;
        long j28 = (j27 >> 32) + 1;
        long j29 = j24 + j28;
        long j31 = j19 - j28;
        iArr2[0] = (int) j31;
        long j32 = j31 >> 32;
        if (j32 != 0) {
            long j33 = j32 + (((long) i11) & 4294967295L);
            iArr2[1] = (int) j33;
            long j34 = (j33 >> 32) + (4294967295L & ((long) i12));
            iArr2[2] = (int) j34;
            j29 += j34 >> 32;
        }
        iArr2[3] = (int) j29;
        if (((j29 >> 32) == 0 || pj0.m.v(7, iArr2, 4) == 0) && !(iArr2[6] == -1 && pj0.f.j(iArr2, f80876a))) {
            return;
        }
        c(iArr2);
    }

    public static void i(int i11, int[] iArr) {
        long j11;
        if (i11 != 0) {
            long j12 = ((long) i11) & 4294967295L;
            long j13 = ((((long) iArr[0]) & 4294967295L) - j12) + 0;
            iArr[0] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j15;
                long j16 = (j15 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j16;
                j14 = j16 >> 32;
            }
            long j17 = j14 + (4294967295L & ((long) iArr[3])) + j12;
            iArr[3] = (int) j17;
            j11 = j17 >> 32;
        } else {
            j11 = 0;
        }
        if ((j11 == 0 || pj0.m.v(7, iArr, 4) == 0) && !(iArr[6] == -1 && pj0.f.j(iArr, f80876a))) {
            return;
        }
        c(iArr);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrF = pj0.f.f();
        pj0.f.r(iArr, iArrF);
        h(iArrF, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrF = pj0.f.f();
        pj0.f.r(iArr, iArrF);
        while (true) {
            h(iArrF, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.f.r(iArr2, iArrF);
            }
        }
    }

    private static void l(int[] iArr) {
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
        long j15 = j12 + ((4294967295L & ((long) iArr[3])) - 1);
        iArr[3] = (int) j15;
        if ((j15 >> 32) != 0) {
            pj0.m.o(7, iArr, 4);
        }
    }

    public static void m(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.s(iArr, iArr2, iArr3) != 0) {
            l(iArr3);
        }
    }

    public static void n(int[] iArr, int[] iArr2) {
        if (pj0.m.G(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && pj0.f.j(iArr2, f80876a))) {
            c(iArr2);
        }
    }
}
