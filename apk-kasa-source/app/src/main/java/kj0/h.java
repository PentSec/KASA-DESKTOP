package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80924a = {Integer.MAX_VALUE, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80925b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80926c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && pj0.d.i(iArr3, f80924a))) {
            pj0.m.g(5, -2147483647, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && pj0.d.i(iArr2, f80924a))) {
            pj0.m.g(5, -2147483647, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrG = pj0.d.g(bigInteger);
        if (iArrG[4] == -1) {
            int[] iArr = f80924a;
            if (pj0.d.i(iArrG, iArr)) {
                pj0.d.t(iArr, iArrG);
            }
        }
        return iArrG;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrE = pj0.d.e();
        pj0.d.l(iArr, iArr2, iArrE);
        g(iArrE, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.d.p(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && pj0.m.s(10, iArr3, f80925b))) {
            int[] iArr4 = f80926c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (pj0.d.k(iArr)) {
            pj0.d.v(iArr2);
        } else {
            pj0.d.s(f80924a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[5]) & 4294967295L;
        long j12 = ((long) iArr[6]) & 4294967295L;
        long j13 = ((long) iArr[7]) & 4294967295L;
        long j14 = ((long) iArr[8]) & 4294967295L;
        long j15 = ((long) iArr[9]) & 4294967295L;
        long j16 = (((long) iArr[0]) & 4294967295L) + j11 + (j11 << 31) + 0;
        iArr2[0] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[1]) & 4294967295L) + j12 + (j12 << 31);
        iArr2[1] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[2]) & 4294967295L) + j13 + (j13 << 31);
        iArr2[2] = (int) j18;
        long j19 = (j18 >>> 32) + (((long) iArr[3]) & 4294967295L) + j14 + (j14 << 31);
        iArr2[3] = (int) j19;
        long j21 = (j19 >>> 32) + (4294967295L & ((long) iArr[4])) + j15 + (j15 << 31);
        iArr2[4] = (int) j21;
        h((int) (j21 >>> 32), iArr2);
    }

    public static void h(int i11, int[] iArr) {
        if ((i11 == 0 || pj0.d.q(-2147483647, i11, iArr, 0) == 0) && !(iArr[4] == -1 && pj0.d.i(iArr, f80924a))) {
            return;
        }
        pj0.m.g(5, -2147483647, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] iArrE = pj0.d.e();
        pj0.d.r(iArr, iArrE);
        g(iArrE, iArr2);
    }

    public static void j(int[] iArr, int i11, int[] iArr2) {
        int[] iArrE = pj0.d.e();
        pj0.d.r(iArr, iArrE);
        while (true) {
            g(iArrE, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.d.r(iArr2, iArrE);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.d.s(iArr, iArr2, iArr3) != 0) {
            pj0.m.Q(5, -2147483647, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (pj0.m.G(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && pj0.d.i(iArr2, f80924a))) {
            pj0.m.g(5, -2147483647, iArr2);
        }
    }
}
