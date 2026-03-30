package kj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f81048a = {-6803, -2, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f81049b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f81050c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && pj0.f.j(iArr3, f81048a))) {
            pj0.m.b(7, 6803, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        if (pj0.m.u(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && pj0.f.j(iArr2, f81048a))) {
            pj0.m.b(7, 6803, iArr2);
        }
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrH = pj0.f.h(bigInteger);
        if (iArrH[6] == -1 && pj0.f.j(iArrH, f81048a)) {
            pj0.m.b(7, 6803, iArrH);
        }
        return iArrH;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrF = pj0.f.f();
        pj0.f.m(iArr, iArr2, iArrF);
        g(iArrF, iArr3);
    }

    public static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.q(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && pj0.m.s(14, iArr3, f81049b))) {
            int[] iArr4 = f81050c;
            if (pj0.m.e(iArr4.length, iArr4, iArr3) != 0) {
                pj0.m.v(14, iArr3, iArr4.length);
            }
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        if (pj0.f.l(iArr)) {
            pj0.f.v(iArr2);
        } else {
            pj0.f.s(f81048a, iArr, iArr2);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.f.o(6803, pj0.f.n(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && pj0.f.j(iArr2, f81048a))) {
            pj0.m.b(7, 6803, iArr2);
        }
    }

    public static void h(int i11, int[] iArr) {
        if ((i11 == 0 || pj0.f.p(6803, i11, iArr, 0) == 0) && !(iArr[6] == -1 && pj0.f.j(iArr, f81048a))) {
            return;
        }
        pj0.m.b(7, 6803, iArr);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] iArrF = pj0.f.f();
        pj0.f.r(iArr, iArrF);
        g(iArrF, iArr2);
    }

    public static void j(int[] iArr, int i11, int[] iArr2) {
        int[] iArrF = pj0.f.f();
        pj0.f.r(iArr, iArrF);
        while (true) {
            g(iArrF, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                pj0.f.r(iArr2, iArrF);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        if (pj0.f.s(iArr, iArr2, iArr3) != 0) {
            pj0.m.N(7, 6803, iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (pj0.m.G(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && pj0.f.j(iArr2, f81048a))) {
            pj0.m.b(7, 6803, iArr2);
        }
    }
}
