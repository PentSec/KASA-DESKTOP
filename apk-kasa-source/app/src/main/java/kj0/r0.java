package kj0;

import androidx.core.app.FrameMetricsAggregator;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f81005a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, FrameMetricsAggregator.EVERY_DURATION};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int iA = pj0.m.a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iA > 511 || (iA == 511 && pj0.m.p(16, iArr3, f81005a))) {
            iA = (iA + pj0.m.t(16, iArr3)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr3[16] = iA;
    }

    public static void b(int[] iArr, int[] iArr2) {
        int iU = pj0.m.u(16, iArr, iArr2) + iArr[16];
        if (iU > 511 || (iU == 511 && pj0.m.p(16, iArr2, f81005a))) {
            iU = (iU + pj0.m.t(16, iArr2)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr2[16] = iU;
    }

    public static int[] c(BigInteger bigInteger) {
        int[] iArrQ = pj0.m.q(521, bigInteger);
        if (pj0.m.p(17, iArrQ, f81005a)) {
            pj0.m.S(17, iArrQ);
        }
        return iArrQ;
    }

    protected static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        pj0.k.a(iArr, iArr2, iArr3);
        int i11 = iArr[16];
        int i12 = iArr2[16];
        iArr3[32] = pj0.m.z(16, i11, iArr2, i12, iArr, iArr3, 16) + (i11 * i12);
    }

    protected static void e(int[] iArr, int[] iArr2) {
        pj0.k.b(iArr, iArr2);
        int i11 = iArr[16];
        iArr2[32] = pj0.m.A(16, i11 << 1, iArr, 0, iArr2, 16) + (i11 * i11);
    }

    public static void f(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrL = pj0.m.l(33);
        d(iArr, iArr2, iArrL);
        h(iArrL, iArr3);
    }

    public static void g(int[] iArr, int[] iArr2) {
        if (pj0.m.y(17, iArr)) {
            pj0.m.S(17, iArr2);
        } else {
            pj0.m.M(17, f81005a, iArr, iArr2);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        int i11 = iArr[32];
        int iD = (pj0.m.D(16, iArr, 16, 9, i11, iArr2, 0) >>> 23) + (i11 >>> 9) + pj0.m.e(16, iArr, iArr2);
        if (iD > 511 || (iD == 511 && pj0.m.p(16, iArr2, f81005a))) {
            iD = (iD + pj0.m.t(16, iArr2)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr2[16] = iD;
    }

    public static void i(int[] iArr) {
        int i11 = iArr[16];
        int iG = pj0.m.g(16, i11 >>> 9, iArr) + (i11 & FrameMetricsAggregator.EVERY_DURATION);
        if (iG > 511 || (iG == 511 && pj0.m.p(16, iArr, f81005a))) {
            iG = (iG + pj0.m.t(16, iArr)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr[16] = iG;
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrL = pj0.m.l(33);
        e(iArr, iArrL);
        h(iArrL, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int[] iArrL = pj0.m.l(33);
        e(iArr, iArrL);
        while (true) {
            h(iArrL, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                e(iArr2, iArrL);
            }
        }
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        int iM = (pj0.m.M(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iM < 0) {
            iM = (iM + pj0.m.n(16, iArr3)) & FrameMetricsAggregator.EVERY_DURATION;
        }
        iArr3[16] = iM;
    }

    public static void m(int[] iArr, int[] iArr2) {
        int i11 = iArr[16];
        iArr2[16] = (pj0.m.G(16, iArr, i11 << 23, iArr2) | (i11 << 1)) & FrameMetricsAggregator.EVERY_DURATION;
    }
}
