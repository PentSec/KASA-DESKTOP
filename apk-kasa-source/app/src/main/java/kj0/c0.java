package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class c0 extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80883h = a0.f80867j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80884g;

    public c0() {
        this.f80884g = pj0.f.e();
    }

    private static void u(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        b0.e(iArr5, iArr3, iArr7);
        b0.e(iArr7, iArr, iArr7);
        b0.e(iArr4, iArr2, iArr6);
        b0.a(iArr6, iArr7, iArr6);
        b0.e(iArr4, iArr3, iArr7);
        pj0.f.d(iArr6, iArr4);
        b0.e(iArr5, iArr2, iArr5);
        b0.a(iArr5, iArr7, iArr5);
        b0.j(iArr5, iArr6);
        b0.e(iArr6, iArr, iArr6);
    }

    private static void v(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        pj0.f.d(iArr, iArr4);
        int[] iArrE = pj0.f.e();
        int[] iArrE2 = pj0.f.e();
        for (int i11 = 0; i11 < 7; i11++) {
            pj0.f.d(iArr2, iArrE);
            pj0.f.d(iArr3, iArrE2);
            int i12 = 1 << i11;
            while (true) {
                i12--;
                if (i12 >= 0) {
                    w(iArr2, iArr3, iArr4, iArr5);
                }
            }
            u(iArr, iArrE, iArrE2, iArr2, iArr3, iArr4, iArr5);
        }
    }

    private static void w(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        b0.e(iArr2, iArr, iArr2);
        b0.n(iArr2, iArr2);
        b0.j(iArr, iArr4);
        b0.a(iArr3, iArr4, iArr);
        b0.e(iArr3, iArr4, iArr3);
        b0.i(pj0.m.I(7, iArr3, 2, 0), iArr3);
    }

    private static boolean x(int[] iArr) {
        int[] iArrE = pj0.f.e();
        int[] iArrE2 = pj0.f.e();
        pj0.f.d(iArr, iArrE);
        for (int i11 = 0; i11 < 7; i11++) {
            pj0.f.d(iArrE, iArrE2);
            b0.k(iArrE, 1 << i11, iArrE);
            b0.e(iArrE, iArrE2, iArrE);
        }
        b0.k(iArrE, 95, iArrE);
        return pj0.f.k(iArrE);
    }

    private static boolean y(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrE = pj0.f.e();
        pj0.f.d(iArr2, iArrE);
        int[] iArrE2 = pj0.f.e();
        iArrE2[0] = 1;
        int[] iArrE3 = pj0.f.e();
        v(iArr, iArrE, iArrE2, iArrE3, iArr3);
        int[] iArrE4 = pj0.f.e();
        int[] iArrE5 = pj0.f.e();
        for (int i11 = 1; i11 < 96; i11++) {
            pj0.f.d(iArrE, iArrE4);
            pj0.f.d(iArrE2, iArrE5);
            w(iArrE, iArrE2, iArrE3, iArr3);
            if (pj0.f.l(iArrE)) {
                pj0.b.d(b0.f80876a, iArrE5, iArr3);
                b0.e(iArr3, iArrE4, iArr3);
                return true;
            }
        }
        return false;
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        b0.a(this.f80884g, ((c0) eVar).f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrE = pj0.f.e();
        b0.b(this.f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        pj0.b.d(b0.f80876a, ((c0) eVar).f80884g, iArrE);
        b0.e(iArrE, this.f80884g, iArrE);
        return new c0(iArrE);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            return pj0.f.g(this.f80884g, ((c0) obj).f80884g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80883h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrE = pj0.f.e();
        pj0.b.d(b0.f80876a, this.f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.f.k(this.f80884g);
    }

    public int hashCode() {
        return f80883h.hashCode() ^ org.bouncycastle.util.a.z(this.f80884g, 0, 7);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.f.l(this.f80884g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        b0.e(this.f80884g, ((c0) eVar).f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrE = pj0.f.e();
        b0.g(this.f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80884g;
        if (pj0.f.l(iArr) || pj0.f.k(iArr)) {
            return this;
        }
        int[] iArrE = pj0.f.e();
        b0.g(iArr, iArrE);
        int[] iArrE2 = pj0.b.e(b0.f80876a);
        int[] iArrE3 = pj0.f.e();
        if (!x(iArr)) {
            return null;
        }
        while (!y(iArrE, iArrE2, iArrE3)) {
            b0.b(iArrE2, iArrE2);
        }
        b0.j(iArrE3, iArrE2);
        if (pj0.f.g(iArr, iArrE2)) {
            return new c0(iArrE3);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrE = pj0.f.e();
        b0.j(this.f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        b0.m(this.f80884g, ((c0) eVar).f80884g, iArrE);
        return new c0(iArrE);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.f.i(this.f80884g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.f.u(this.f80884g);
    }

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80883h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f80884g = b0.d(bigInteger);
    }

    protected c0(int[] iArr) {
        this.f80884g = iArr;
    }
}
