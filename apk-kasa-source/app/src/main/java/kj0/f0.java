package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80908a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80909b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80910c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && pj0.g.s(iArr3, f80908a))) {
            pj0.m.b(8, 977, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && pj0.g.s(iArr2, f80908a))) {
            pj0.m.b(8, 977, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrO = pj0.g.o(bigInteger);
        if (iArrO[7] == -1) {
            int[] iArr = f80908a;
            if (pj0.g.s(iArrO, iArr)) {
                pj0.g.I(iArr, iArrO);
            }
        }
        return iArrO;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrJ = pj0.g.j();
        pj0.g.y(iArr, iArr2, iArrJ);
        g(iArrJ, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.C(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && pj0.m.s(16, iArr3, f80909b))) {
            int[] iArr4 = f80910c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(16, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (pj0.g.v(iArr)) {
            pj0.g.L(iArr2);
        } else {
            pj0.g.H(f80908a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.g.A(977, pj0.g.z(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && pj0.g.s(iArr2, f80908a))) {
            pj0.m.b(8, 977, iArr2);
        }
    }

    public static void h(int i11, int[] iArr) {
        if ((i11 == 0 || pj0.g.B(977, i11, iArr, 0) == 0) && !(iArr[7] == -1 && pj0.g.s(iArr, f80908a))) {
            return;
        }
        pj0.m.b(8, 977, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] iArrJ = pj0.g.j();
        pj0.g.F(iArr, iArrJ);
        g(iArrJ, iArr2);
    }

    public static void j(int[] iArr, int i11, int[] iArr2) {
        int[] iArrJ = pj0.g.j();
        pj0.g.F(iArr, iArrJ);
        while (true) {
            g(iArrJ, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.g.F(iArr2, iArrJ);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.g.H(iArr, iArr2, iArr3) != 0) {
            pj0.m.N(8, 977, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (pj0.m.G(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && pj0.g.s(iArr2, f80908a))) {
            pj0.m.b(8, 977, iArr2);
        }
    }
}
