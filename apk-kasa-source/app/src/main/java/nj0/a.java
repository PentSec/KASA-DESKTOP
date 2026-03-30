package nj0;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import mj0.a;
import org.bouncycastle.crypto.g;
import org.bouncycastle.util.i;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f83536a = i.e("SigEd25519 no Ed25519 collisions");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f83537b = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f83538c = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f83539d = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f83540e = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f83541f = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f83542g = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f83543h = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f83544i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static c[] f83545j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f83546k = null;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f83547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f83548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f83549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f83550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f83551e;

        private b() {
            this.f83547a = mj0.b.f();
            this.f83548b = mj0.b.f();
            this.f83549c = mj0.b.f();
            this.f83550d = mj0.b.f();
            this.f83551e = mj0.b.f();
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f83552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f83553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f83554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f83555d;

        private c() {
            this.f83552a = mj0.b.f();
            this.f83553b = mj0.b.f();
            this.f83554c = mj0.b.f();
            this.f83555d = mj0.b.f();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f83556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f83557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f83558c;

        private d() {
            this.f83556a = mj0.b.f();
            this.f83557b = mj0.b.f();
            this.f83558c = mj0.b.f();
        }
    }

    private static g a() {
        return new mi0.i();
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
        c(bArr, i11, iArr, 0, 8);
    }

    private static void e(b bVar, byte[] bArr, int i11) {
        int[] iArrF = mj0.b.f();
        int[] iArrF2 = mj0.b.f();
        mj0.b.k(bVar.f83549c, iArrF2);
        mj0.b.l(bVar.f83547a, iArrF2, iArrF);
        mj0.b.l(bVar.f83548b, iArrF2, iArrF2);
        mj0.b.m(iArrF);
        mj0.b.m(iArrF2);
        mj0.b.h(iArrF2, bArr, i11);
        int i12 = (i11 + 32) - 1;
        bArr[i12] = (byte) (bArr[i12] | ((iArrF[0] & 1) << 7));
    }

    public static void f(byte[] bArr, int i11, byte[] bArr2, int i12) {
        g gVarA = a();
        byte[] bArr3 = new byte[gVarA.g()];
        gVarA.update(bArr, i11, 32);
        gVarA.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        s(bArr3, 0, bArr4);
        u(bArr4, bArr2, i12);
    }

    private static void g(d dVar, b bVar) {
        int[] iArrF = mj0.b.f();
        int[] iArrF2 = mj0.b.f();
        int[] iArrF3 = mj0.b.f();
        int[] iArr = bVar.f83550d;
        int[] iArrF4 = mj0.b.f();
        int[] iArrF5 = mj0.b.f();
        int[] iArr2 = bVar.f83551e;
        mj0.b.b(bVar.f83548b, bVar.f83547a, iArrF2, iArrF);
        mj0.b.l(iArrF, dVar.f83557b, iArrF);
        mj0.b.l(iArrF2, dVar.f83556a, iArrF2);
        mj0.b.l(bVar.f83550d, bVar.f83551e, iArrF3);
        mj0.b.l(iArrF3, dVar.f83558c, iArrF3);
        mj0.b.b(iArrF2, iArrF, iArr2, iArr);
        mj0.b.b(bVar.f83549c, iArrF3, iArrF5, iArrF4);
        mj0.b.c(iArrF5);
        mj0.b.l(iArr, iArrF4, bVar.f83547a);
        mj0.b.l(iArrF5, iArr2, bVar.f83548b);
        mj0.b.l(iArrF4, iArrF5, bVar.f83549c);
    }

    private static void h(boolean z11, c cVar, c cVar2, c cVar3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrF = mj0.b.f();
        int[] iArrF2 = mj0.b.f();
        int[] iArrF3 = mj0.b.f();
        int[] iArrF4 = mj0.b.f();
        int[] iArrF5 = mj0.b.f();
        int[] iArrF6 = mj0.b.f();
        int[] iArrF7 = mj0.b.f();
        int[] iArrF8 = mj0.b.f();
        if (z11) {
            iArr2 = iArrF3;
            iArr = iArrF4;
            iArr4 = iArrF6;
            iArr3 = iArrF7;
        } else {
            iArr = iArrF3;
            iArr2 = iArrF4;
            iArr3 = iArrF6;
            iArr4 = iArrF7;
        }
        mj0.b.b(cVar.f83553b, cVar.f83552a, iArrF2, iArrF);
        mj0.b.b(cVar2.f83553b, cVar2.f83552a, iArr2, iArr);
        mj0.b.l(iArrF, iArrF3, iArrF);
        mj0.b.l(iArrF2, iArrF4, iArrF2);
        mj0.b.l(cVar.f83555d, cVar2.f83555d, iArrF3);
        mj0.b.l(iArrF3, f83542g, iArrF3);
        mj0.b.l(cVar.f83554c, cVar2.f83554c, iArrF4);
        mj0.b.a(iArrF4, iArrF4, iArrF4);
        mj0.b.b(iArrF2, iArrF, iArrF8, iArrF5);
        mj0.b.b(iArrF4, iArrF3, iArr4, iArr3);
        mj0.b.c(iArr4);
        mj0.b.l(iArrF5, iArrF6, cVar3.f83552a);
        mj0.b.l(iArrF7, iArrF8, cVar3.f83553b);
        mj0.b.l(iArrF6, iArrF7, cVar3.f83554c);
        mj0.b.l(iArrF5, iArrF8, cVar3.f83555d);
    }

    private static c i(b bVar) {
        c cVar = new c();
        mj0.b.e(bVar.f83547a, 0, cVar.f83552a, 0);
        mj0.b.e(bVar.f83548b, 0, cVar.f83553b, 0);
        mj0.b.e(bVar.f83549c, 0, cVar.f83554c, 0);
        mj0.b.l(bVar.f83550d, bVar.f83551e, cVar.f83555d);
        return cVar;
    }

    private static c j(c cVar) {
        c cVar2 = new c();
        mj0.b.e(cVar.f83552a, 0, cVar2.f83552a, 0);
        mj0.b.e(cVar.f83553b, 0, cVar2.f83553b, 0);
        mj0.b.e(cVar.f83554c, 0, cVar2.f83554c, 0);
        mj0.b.e(cVar.f83555d, 0, cVar2.f83555d, 0);
        return cVar2;
    }

    private static void k(b bVar) {
        int[] iArrF = mj0.b.f();
        int[] iArrF2 = mj0.b.f();
        int[] iArrF3 = mj0.b.f();
        int[] iArr = bVar.f83550d;
        int[] iArrF4 = mj0.b.f();
        int[] iArrF5 = mj0.b.f();
        int[] iArr2 = bVar.f83551e;
        mj0.b.r(bVar.f83547a, iArrF);
        mj0.b.r(bVar.f83548b, iArrF2);
        mj0.b.r(bVar.f83549c, iArrF3);
        mj0.b.a(iArrF3, iArrF3, iArrF3);
        mj0.b.b(iArrF, iArrF2, iArr2, iArrF5);
        mj0.b.a(bVar.f83547a, bVar.f83548b, iArr);
        mj0.b.r(iArr, iArr);
        mj0.b.s(iArr2, iArr, iArr);
        mj0.b.a(iArrF3, iArrF5, iArrF4);
        mj0.b.c(iArrF4);
        mj0.b.l(iArr, iArrF4, bVar.f83547a);
        mj0.b.l(iArrF5, iArr2, bVar.f83548b);
        mj0.b.l(iArrF4, iArrF5, bVar.f83549c);
    }

    private static void l(b bVar) {
        mj0.b.n(bVar.f83549c);
        mj0.b.e(bVar.f83547a, 0, bVar.f83550d, 0);
        mj0.b.e(bVar.f83548b, 0, bVar.f83551e, 0);
    }

    private static void m(c cVar) {
        mj0.b.n(cVar.f83554c);
        mj0.b.l(cVar.f83552a, cVar.f83553b, cVar.f83555d);
    }

    private static void n(int i11, int i12, d dVar) {
        int i13 = i11 * 8 * 3 * 10;
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            m.i(10, i15, f83546k, i13, dVar.f83556a, 0);
            int i16 = i13 + 10;
            m.i(10, i15, f83546k, i16, dVar.f83557b, 0);
            int i17 = i16 + 10;
            m.i(10, i15, f83546k, i17, dVar.f83558c, 0);
            i13 = i17 + 10;
        }
    }

    private static c[] o(c cVar, int i11) {
        c cVar2 = new c();
        h(false, cVar, cVar, cVar2);
        c[] cVarArr = new c[i11];
        cVarArr[0] = j(cVar);
        for (int i12 = 1; i12 < i11; i12++) {
            c cVar3 = cVarArr[i12 - 1];
            c cVar4 = new c();
            cVarArr[i12] = cVar4;
            h(false, cVar3, cVar2, cVar4);
        }
        return cVarArr;
    }

    private static void p(b bVar) {
        mj0.b.t(bVar.f83547a);
        mj0.b.n(bVar.f83548b);
        mj0.b.n(bVar.f83549c);
        mj0.b.t(bVar.f83550d);
        mj0.b.n(bVar.f83551e);
    }

    private static void q(c cVar) {
        mj0.b.t(cVar.f83552a);
        mj0.b.n(cVar.f83553b);
        mj0.b.n(cVar.f83554c);
        mj0.b.t(cVar.f83555d);
    }

    public static void r() {
        int i11;
        synchronized (f83544i) {
            if (f83546k != null) {
                return;
            }
            c cVar = new c();
            int[] iArr = f83539d;
            mj0.b.e(iArr, 0, cVar.f83552a, 0);
            int[] iArr2 = f83540e;
            mj0.b.e(iArr2, 0, cVar.f83553b, 0);
            m(cVar);
            f83545j = o(cVar, 32);
            b bVar = new b();
            mj0.b.e(iArr, 0, bVar.f83547a, 0);
            mj0.b.e(iArr2, 0, bVar.f83548b, 0);
            l(bVar);
            f83546k = new int[1920];
            int i12 = 0;
            for (int i13 = 0; i13 < 8; i13++) {
                c[] cVarArr = new c[4];
                c cVar2 = new c();
                q(cVar2);
                int i14 = 0;
                while (true) {
                    i11 = 1;
                    if (i14 >= 4) {
                        break;
                    }
                    h(true, cVar2, i(bVar), cVar2);
                    k(bVar);
                    cVarArr[i14] = i(bVar);
                    if (i13 + i14 != 10) {
                        while (i11 < 8) {
                            k(bVar);
                            i11++;
                        }
                    }
                    i14++;
                }
                c[] cVarArr2 = new c[8];
                cVarArr2[0] = cVar2;
                int i15 = 0;
                int i16 = 1;
                while (i15 < 3) {
                    int i17 = i11 << i15;
                    int i18 = 0;
                    while (i18 < i17) {
                        c cVar3 = cVarArr2[i16 - i17];
                        c cVar4 = cVarArr[i15];
                        c cVar5 = new c();
                        cVarArr2[i16] = cVar5;
                        h(false, cVar3, cVar4, cVar5);
                        i18++;
                        i16++;
                    }
                    i15++;
                    i11 = 1;
                }
                for (int i19 = 0; i19 < 8; i19++) {
                    c cVar6 = cVarArr2[i19];
                    int[] iArrF = mj0.b.f();
                    int[] iArrF2 = mj0.b.f();
                    int[] iArr3 = cVar6.f83554c;
                    mj0.b.a(iArr3, iArr3, iArrF);
                    mj0.b.k(iArrF, iArrF2);
                    mj0.b.l(cVar6.f83552a, iArrF2, iArrF);
                    mj0.b.l(cVar6.f83553b, iArrF2, iArrF2);
                    d dVar = new d();
                    mj0.b.b(iArrF2, iArrF, dVar.f83556a, dVar.f83557b);
                    mj0.b.l(iArrF, iArrF2, dVar.f83558c);
                    int[] iArr4 = dVar.f83558c;
                    mj0.b.l(iArr4, f83543h, iArr4);
                    mj0.b.m(dVar.f83556a);
                    mj0.b.m(dVar.f83557b);
                    mj0.b.e(dVar.f83556a, 0, f83546k, i12);
                    int i21 = i12 + 10;
                    mj0.b.e(dVar.f83557b, 0, f83546k, i21);
                    int i22 = i21 + 10;
                    mj0.b.e(dVar.f83558c, 0, f83546k, i22);
                    i12 = i22 + 10;
                }
            }
        }
    }

    private static void s(byte[] bArr, int i11, byte[] bArr2) {
        System.arraycopy(bArr, i11, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b11 = (byte) (bArr2[31] & 127);
        bArr2[31] = b11;
        bArr2[31] = (byte) (b11 | 64);
    }

    private static void t(byte[] bArr, b bVar) {
        r();
        p(bVar);
        int[] iArr = new int[8];
        d(bArr, 0, iArr);
        m.h(8, (~iArr[0]) & 1, iArr, f83538c, iArr);
        m.B(8, iArr, 1);
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = pj0.a.f(iArr[i11]);
        }
        d dVar = new d();
        int i12 = 28;
        while (true) {
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = iArr[i13] >>> i12;
                int i15 = (i14 >>> 3) & 1;
                n(i13, (i14 ^ (-i15)) & 7, dVar);
                mj0.b.g(i15, dVar.f83556a, dVar.f83557b);
                mj0.b.d(i15, dVar.f83558c);
                g(dVar, bVar);
            }
            i12 -= 4;
            if (i12 < 0) {
                return;
            } else {
                k(bVar);
            }
        }
    }

    private static void u(byte[] bArr, byte[] bArr2, int i11) {
        b bVar = new b();
        t(bArr, bVar);
        e(bVar, bArr2, i11);
    }

    public static void v(a.C0608a c0608a, byte[] bArr, int i11, int[] iArr, int[] iArr2) {
        if (c0608a == null) {
            throw new NullPointerException("This method is only for use by X25519");
        }
        byte[] bArr2 = new byte[32];
        s(bArr, i11, bArr2);
        b bVar = new b();
        t(bArr2, bVar);
        mj0.b.e(bVar.f83548b, 0, iArr, 0);
        mj0.b.e(bVar.f83549c, 0, iArr2, 0);
    }
}
