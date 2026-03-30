package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80956a = {-21389, -2, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80957b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80958c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.d.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && pj0.d.i(iArr3, f80956a))) {
            pj0.m.b(5, 21389, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && pj0.d.i(iArr2, f80956a))) {
            pj0.m.b(5, 21389, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrG = pj0.d.g(bigInteger);
        if (iArrG[4] == -1) {
            int[] iArr = f80956a;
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
        if (pj0.d.p(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && pj0.m.s(10, iArr3, f80957b))) {
            int[] iArr4 = f80958c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(10, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (pj0.d.k(iArr)) {
            pj0.d.v(iArr2);
        } else {
            pj0.d.s(f80956a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.d.n(21389, pj0.d.m(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && pj0.d.i(iArr2, f80956a))) {
            pj0.m.b(5, 21389, iArr2);
        }
    }

    public static void h(int i11, int[] iArr) {
        if ((i11 == 0 || pj0.d.o(21389, i11, iArr, 0) == 0) && !(iArr[4] == -1 && pj0.d.i(iArr, f80956a))) {
            return;
        }
        pj0.m.b(5, 21389, iArr);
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
            pj0.m.N(5, 21389, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (pj0.m.G(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && pj0.d.i(iArr2, f80956a))) {
            pj0.m.b(5, 21389, iArr2);
        }
    }
}
