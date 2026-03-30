package ij0;

import java.math.BigInteger;
import pj0.g;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f78579a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f78580b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        g.a(iArr, iArr2, iArr3);
        if (g.s(iArr3, f78579a)) {
            m(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        m.u(8, iArr, iArr2);
        if (g.s(iArr2, f78579a)) {
            m(iArr2);
        }
    }

    private static int c(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) - 19;
        iArr[0] = (int) j11;
        long jO = j11 >> 32;
        if (jO != 0) {
            jO = m.o(7, iArr, 1);
        }
        long j12 = jO + (4294967295L & ((long) iArr[7])) + 2147483648L;
        iArr[7] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int[] d(BigInteger bigInteger) {
        int[] iArrO = g.o(bigInteger);
        while (true) {
            int[] iArr = f78579a;
            if (!g.s(iArrO, iArr)) {
                return iArrO;
            }
            g.I(iArr, iArrO);
        }
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrJ = g.j();
        g.y(iArr, iArr2, iArrJ);
        h(iArrJ, iArr3);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        g.C(iArr, iArr2, iArr3);
        if (m.s(16, iArr3, f78580b)) {
            l(iArr3);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (g.v(iArr)) {
            g.L(iArr2);
        } else {
            g.H(f78579a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i11 = iArr[7];
        m.F(8, iArr, 8, i11, iArr2, 0);
        int iD = g.D(19, iArr, iArr2) << 1;
        int i12 = iArr2[7];
        iArr2[7] = (i12 & Integer.MAX_VALUE) + m.g(7, (iD + ((i12 >>> 31) - (i11 >>> 31))) * 19, iArr2);
        if (g.s(iArr2, f78579a)) {
            m(iArr2);
        }
    }

    public static void i(int i11, int[] iArr) {
        int i12 = iArr[7];
        iArr[7] = (i12 & Integer.MAX_VALUE) + m.g(7, ((i11 << 1) | (i12 >>> 31)) * 19, iArr);
        if (g.s(iArr, f78579a)) {
            m(iArr);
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

    private static int l(int[] iArr) {
        long j11 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = f78580b;
        long j12 = j11 - (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j12;
        long jO = j12 >> 32;
        if (jO != 0) {
            jO = m.o(8, iArr, 1);
        }
        long j13 = jO + (((long) iArr[8]) & 4294967295L) + 19;
        iArr[8] = (int) j13;
        long jV = j13 >> 32;
        if (jV != 0) {
            jV = m.v(15, iArr, 9);
        }
        long j14 = jV + ((((long) iArr[15]) & 4294967295L) - (4294967295L & ((long) (iArr2[15] + 1))));
        iArr[15] = (int) j14;
        return (int) (j14 >> 32);
    }

    private static int m(int[] iArr) {
        long j11 = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j11;
        long jV = j11 >> 32;
        if (jV != 0) {
            jV = m.v(7, iArr, 1);
        }
        long j12 = jV + ((4294967295L & ((long) iArr[7])) - 2147483648L);
        iArr[7] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static void n(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.H(iArr, iArr2, iArr3) != 0) {
            c(iArr3);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        m.G(8, iArr, 0, iArr2);
        if (g.s(iArr2, f78579a)) {
            m(iArr2);
        }
    }
}
