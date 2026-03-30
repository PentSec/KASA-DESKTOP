package nj0;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import mi0.j;
import mj0.c;
import mj0.d;
import org.bouncycastle.crypto.n;
import org.bouncycastle.util.i;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f83559a = i.e("SigEd448");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f83560b = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f83561c = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f83562d = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f83563e = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Object f83564f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static C0626b[] f83565g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int[] f83566h = null;

    /* JADX INFO: renamed from: nj0.b$b, reason: collision with other inner class name */
    private static class C0626b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f83567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f83568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f83569c;

        private C0626b() {
            this.f83567a = d.e();
            this.f83568b = d.e();
            this.f83569c = d.e();
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f83570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f83571b;

        private c() {
            this.f83570a = d.e();
            this.f83571b = d.e();
        }
    }

    private static n a() {
        return new j(256);
    }

    private static int b(byte[] bArr, int i11) {
        int i12 = bArr[i11] & 255;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i13] & 255) << 8);
        int i15 = i13 + 1;
        return (bArr[i15 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | i14 | ((bArr[i15] & 255) << 16);
    }

    private static void c(byte[] bArr, int i11, int[] iArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            iArr[i12 + i14] = b(bArr, (i14 * 4) + i11);
        }
    }

    private static void d(byte[] bArr, int i11, int[] iArr) {
        c(bArr, i11, iArr, 0, 14);
    }

    private static void e(C0626b c0626b, byte[] bArr, int i11) {
        int[] iArrE = d.e();
        int[] iArrE2 = d.e();
        d.j(c0626b.f83569c, iArrE2);
        d.l(c0626b.f83567a, iArrE2, iArrE);
        d.l(c0626b.f83568b, iArrE2, iArrE2);
        d.m(iArrE);
        d.m(iArrE2);
        d.f(iArrE2, bArr, i11);
        bArr[(i11 + 57) - 1] = (byte) ((iArrE[0] & 1) << 7);
    }

    public static void f(byte[] bArr, int i11, byte[] bArr2, int i12) {
        n nVarA = a();
        byte[] bArr3 = new byte[114];
        nVarA.update(bArr, i11, 57);
        nVarA.f(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        p(bArr3, 0, bArr4);
        r(bArr4, bArr2, i12);
    }

    private static void g(c cVar, C0626b c0626b) {
        int[] iArrE = d.e();
        int[] iArrE2 = d.e();
        int[] iArrE3 = d.e();
        int[] iArrE4 = d.e();
        int[] iArrE5 = d.e();
        int[] iArrE6 = d.e();
        int[] iArrE7 = d.e();
        d.r(c0626b.f83569c, iArrE);
        d.l(cVar.f83570a, c0626b.f83567a, iArrE2);
        d.l(cVar.f83571b, c0626b.f83568b, iArrE3);
        d.l(iArrE2, iArrE3, iArrE4);
        d.k(iArrE4, 39081, iArrE4);
        d.a(iArrE, iArrE4, iArrE5);
        d.s(iArrE, iArrE4, iArrE6);
        d.a(cVar.f83570a, cVar.f83571b, iArrE);
        d.a(c0626b.f83567a, c0626b.f83568b, iArrE4);
        d.l(iArrE, iArrE4, iArrE7);
        d.a(iArrE3, iArrE2, iArrE);
        d.s(iArrE3, iArrE2, iArrE4);
        d.b(iArrE);
        d.s(iArrE7, iArrE, iArrE7);
        d.l(iArrE7, c0626b.f83569c, iArrE7);
        d.l(iArrE4, c0626b.f83569c, iArrE4);
        d.l(iArrE5, iArrE7, c0626b.f83567a);
        d.l(iArrE4, iArrE6, c0626b.f83568b);
        d.l(iArrE5, iArrE6, c0626b.f83569c);
    }

    private static void h(boolean z11, C0626b c0626b, C0626b c0626b2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrE = d.e();
        int[] iArrE2 = d.e();
        int[] iArrE3 = d.e();
        int[] iArrE4 = d.e();
        int[] iArrE5 = d.e();
        int[] iArrE6 = d.e();
        int[] iArrE7 = d.e();
        int[] iArrE8 = d.e();
        if (z11) {
            d.s(c0626b.f83568b, c0626b.f83567a, iArrE8);
            iArr2 = iArrE2;
            iArr = iArrE5;
            iArr4 = iArrE6;
            iArr3 = iArrE7;
        } else {
            d.a(c0626b.f83568b, c0626b.f83567a, iArrE8);
            iArr = iArrE2;
            iArr2 = iArrE5;
            iArr3 = iArrE6;
            iArr4 = iArrE7;
        }
        d.l(c0626b.f83569c, c0626b2.f83569c, iArrE);
        d.r(iArrE, iArrE2);
        d.l(c0626b.f83567a, c0626b2.f83567a, iArrE3);
        d.l(c0626b.f83568b, c0626b2.f83568b, iArrE4);
        d.l(iArrE3, iArrE4, iArrE5);
        d.k(iArrE5, 39081, iArrE5);
        d.a(iArrE2, iArrE5, iArr3);
        d.s(iArrE2, iArrE5, iArr4);
        d.a(c0626b2.f83567a, c0626b2.f83568b, iArrE5);
        d.l(iArrE8, iArrE5, iArrE8);
        d.a(iArrE4, iArrE3, iArr);
        d.s(iArrE4, iArrE3, iArr2);
        d.b(iArr);
        d.s(iArrE8, iArrE2, iArrE8);
        d.l(iArrE8, iArrE, iArrE8);
        d.l(iArrE5, iArrE, iArrE5);
        d.l(iArrE6, iArrE8, c0626b2.f83567a);
        d.l(iArrE5, iArrE7, c0626b2.f83568b);
        d.l(iArrE6, iArrE7, c0626b2.f83569c);
    }

    private static C0626b i(C0626b c0626b) {
        C0626b c0626b2 = new C0626b();
        d.d(c0626b.f83567a, 0, c0626b2.f83567a, 0);
        d.d(c0626b.f83568b, 0, c0626b2.f83568b, 0);
        d.d(c0626b.f83569c, 0, c0626b2.f83569c, 0);
        return c0626b2;
    }

    private static void j(C0626b c0626b) {
        int[] iArrE = d.e();
        int[] iArrE2 = d.e();
        int[] iArrE3 = d.e();
        int[] iArrE4 = d.e();
        int[] iArrE5 = d.e();
        int[] iArrE6 = d.e();
        d.a(c0626b.f83567a, c0626b.f83568b, iArrE);
        d.r(iArrE, iArrE);
        d.r(c0626b.f83567a, iArrE2);
        d.r(c0626b.f83568b, iArrE3);
        d.a(iArrE2, iArrE3, iArrE4);
        d.b(iArrE4);
        d.r(c0626b.f83569c, iArrE5);
        d.a(iArrE5, iArrE5, iArrE5);
        d.b(iArrE5);
        d.s(iArrE4, iArrE5, iArrE6);
        d.s(iArrE, iArrE4, iArrE);
        d.s(iArrE2, iArrE3, iArrE2);
        d.l(iArrE, iArrE6, c0626b.f83567a);
        d.l(iArrE4, iArrE2, c0626b.f83568b);
        d.l(iArrE4, iArrE6, c0626b.f83569c);
    }

    private static void k(C0626b c0626b) {
        d.n(c0626b.f83569c);
    }

    private static void l(int i11, int i12, c cVar) {
        int i13 = i11 * 16 * 2 * 16;
        for (int i14 = 0; i14 < 16; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            m.i(16, i15, f83566h, i13, cVar.f83570a, 0);
            int i16 = i13 + 16;
            m.i(16, i15, f83566h, i16, cVar.f83571b, 0);
            i13 = i16 + 16;
        }
    }

    private static C0626b[] m(C0626b c0626b, int i11) {
        C0626b c0626bI = i(c0626b);
        j(c0626bI);
        C0626b[] c0626bArr = new C0626b[i11];
        c0626bArr[0] = i(c0626b);
        for (int i12 = 1; i12 < i11; i12++) {
            C0626b c0626bI2 = i(c0626bArr[i12 - 1]);
            c0626bArr[i12] = c0626bI2;
            h(false, c0626bI, c0626bI2);
        }
        return c0626bArr;
    }

    private static void n(C0626b c0626b) {
        d.t(c0626b.f83567a);
        d.n(c0626b.f83568b);
        d.n(c0626b.f83569c);
    }

    public static void o() {
        synchronized (f83564f) {
            if (f83566h != null) {
                return;
            }
            C0626b c0626b = new C0626b();
            d.d(f83562d, 0, c0626b.f83567a, 0);
            d.d(f83563e, 0, c0626b.f83568b, 0);
            k(c0626b);
            f83565g = m(c0626b, 32);
            f83566h = new int[2560];
            int i11 = 0;
            for (int i12 = 0; i12 < 5; i12++) {
                C0626b[] c0626bArr = new C0626b[5];
                C0626b c0626b2 = new C0626b();
                n(c0626b2);
                int i13 = 0;
                while (true) {
                    if (i13 >= 5) {
                        break;
                    }
                    h(true, c0626b, c0626b2);
                    j(c0626b);
                    c0626bArr[i13] = i(c0626b);
                    if (i12 + i13 != 8) {
                        for (int i14 = 1; i14 < 18; i14++) {
                            j(c0626b);
                        }
                    }
                    i13++;
                }
                C0626b[] c0626bArr2 = new C0626b[16];
                c0626bArr2[0] = c0626b2;
                int i15 = 1;
                for (int i16 = 0; i16 < 4; i16++) {
                    int i17 = 1 << i16;
                    int i18 = 0;
                    while (i18 < i17) {
                        C0626b c0626bI = i(c0626bArr2[i15 - i17]);
                        c0626bArr2[i15] = c0626bI;
                        h(false, c0626bArr[i16], c0626bI);
                        i18++;
                        i15++;
                    }
                }
                for (int i19 = 0; i19 < 16; i19++) {
                    C0626b c0626b3 = c0626bArr2[i19];
                    int[] iArr = c0626b3.f83569c;
                    d.j(iArr, iArr);
                    int[] iArr2 = c0626b3.f83567a;
                    d.l(iArr2, c0626b3.f83569c, iArr2);
                    int[] iArr3 = c0626b3.f83568b;
                    d.l(iArr3, c0626b3.f83569c, iArr3);
                    d.d(c0626b3.f83567a, 0, f83566h, i11);
                    int i21 = i11 + 16;
                    d.d(c0626b3.f83568b, 0, f83566h, i21);
                    i11 = i21 + 16;
                }
            }
        }
    }

    private static void p(byte[] bArr, int i11, byte[] bArr2) {
        System.arraycopy(bArr, i11, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE);
        bArr2[56] = 0;
    }

    private static void q(byte[] bArr, C0626b c0626b) {
        o();
        n(c0626b);
        int[] iArr = new int[15];
        d(bArr, 0, iArr);
        iArr[14] = m.h(14, (~iArr[0]) & 1, iArr, f83561c, iArr) + 4;
        m.B(15, iArr, 0);
        c cVar = new c();
        int i11 = 17;
        while (true) {
            int i12 = i11;
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = 0;
                for (int i15 = 0; i15 < 5; i15++) {
                    i14 = (i14 & (~(1 << i15))) ^ ((iArr[i12 >>> 5] >>> (i12 & 31)) << i15);
                    i12 += 18;
                }
                int i16 = (i14 >>> 4) & 1;
                l(i13, ((-i16) ^ i14) & 15, cVar);
                d.c(i16, cVar.f83570a);
                g(cVar, c0626b);
            }
            i11--;
            if (i11 < 0) {
                return;
            } else {
                j(c0626b);
            }
        }
    }

    private static void r(byte[] bArr, byte[] bArr2, int i11) {
        C0626b c0626b = new C0626b();
        q(bArr, c0626b);
        e(c0626b, bArr2, i11);
    }

    public static void s(c.a aVar, byte[] bArr, int i11, int[] iArr, int[] iArr2) {
        if (aVar == null) {
            throw new NullPointerException("This method is only for use by X448");
        }
        byte[] bArr2 = new byte[57];
        p(bArr, i11, bArr2);
        C0626b c0626b = new C0626b();
        q(bArr2, c0626b);
        d.d(c0626b.f83567a, 0, iArr, 0);
        d.d(c0626b.f83568b, 0, iArr2, 0);
    }
}
