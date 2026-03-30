package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f80989a = {-4553, -2, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f80990b = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f80991c = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && pj0.e.r(iArr3, f80989a))) {
            pj0.m.b(6, 4553, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && pj0.e.r(iArr2, f80989a))) {
            pj0.m.b(6, 4553, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrN = pj0.e.n(bigInteger);
        if (iArrN[5] == -1) {
            int[] iArr = f80989a;
            if (pj0.e.r(iArrN, iArr)) {
                pj0.e.G(iArr, iArrN);
            }
        }
        return iArrN;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrI = pj0.e.i();
        pj0.e.x(iArr, iArr2, iArrI);
        g(iArrI, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.B(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && pj0.m.s(12, iArr3, f80990b))) {
            int[] iArr4 = f80991c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(12, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (pj0.e.u(iArr)) {
            pj0.e.J(iArr2);
        } else {
            pj0.e.F(f80989a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.e.z(4553, pj0.e.y(4553, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && pj0.e.r(iArr2, f80989a))) {
            pj0.m.b(6, 4553, iArr2);
        }
    }

    public static void h(int i11, int[] iArr) {
        if ((i11 == 0 || pj0.e.A(4553, i11, iArr, 0) == 0) && !(iArr[5] == -1 && pj0.e.r(iArr, f80989a))) {
            return;
        }
        pj0.m.b(6, 4553, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] iArrI = pj0.e.i();
        pj0.e.D(iArr, iArrI);
        g(iArrI, iArr2);
    }

    public static void j(int[] iArr, int i11, int[] iArr2) {
        int[] iArrI = pj0.e.i();
        pj0.e.D(iArr, iArrI);
        while (true) {
            g(iArrI, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.e.D(iArr2, iArrI);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.e.F(iArr, iArr2, iArr3) != 0) {
            pj0.m.N(6, 4553, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (pj0.m.G(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && pj0.e.r(iArr2, f80989a))) {
            pj0.m.b(6, 4553, iArr2);
        }
    }
}
