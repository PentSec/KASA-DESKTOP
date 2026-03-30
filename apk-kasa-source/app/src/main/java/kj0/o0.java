package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class o0 extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80983h = m0.f80962j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80984g;

    public o0() {
        this.f80984g = pj0.m.l(12);
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrL = pj0.m.l(12);
        n0.a(this.f80984g, ((o0) eVar).f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrL = pj0.m.l(12);
        n0.c(this.f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrL = pj0.m.l(12);
        pj0.b.d(n0.f80975a, ((o0) eVar).f80984g, iArrL);
        n0.f(iArrL, this.f80984g, iArrL);
        return new o0(iArrL);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o0) {
            return pj0.m.p(12, this.f80984g, ((o0) obj).f80984g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80983h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrL = pj0.m.l(12);
        pj0.b.d(n0.f80975a, this.f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.m.x(12, this.f80984g);
    }

    public int hashCode() {
        return f80983h.hashCode() ^ org.bouncycastle.util.a.z(this.f80984g, 0, 12);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.m.y(12, this.f80984g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrL = pj0.m.l(12);
        n0.f(this.f80984g, ((o0) eVar).f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrL = pj0.m.l(12);
        n0.g(this.f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80984g;
        if (pj0.m.y(12, iArr) || pj0.m.x(12, iArr)) {
            return this;
        }
        int[] iArrL = pj0.m.l(12);
        int[] iArrL2 = pj0.m.l(12);
        int[] iArrL3 = pj0.m.l(12);
        int[] iArrL4 = pj0.m.l(12);
        n0.j(iArr, iArrL);
        n0.f(iArrL, iArr, iArrL);
        n0.k(iArrL, 2, iArrL2);
        n0.f(iArrL2, iArrL, iArrL2);
        n0.j(iArrL2, iArrL2);
        n0.f(iArrL2, iArr, iArrL2);
        n0.k(iArrL2, 5, iArrL3);
        n0.f(iArrL3, iArrL2, iArrL3);
        n0.k(iArrL3, 5, iArrL4);
        n0.f(iArrL4, iArrL2, iArrL4);
        n0.k(iArrL4, 15, iArrL2);
        n0.f(iArrL2, iArrL4, iArrL2);
        n0.k(iArrL2, 2, iArrL3);
        n0.f(iArrL, iArrL3, iArrL);
        n0.k(iArrL3, 28, iArrL3);
        n0.f(iArrL2, iArrL3, iArrL2);
        n0.k(iArrL2, 60, iArrL3);
        n0.f(iArrL3, iArrL2, iArrL3);
        n0.k(iArrL3, 120, iArrL2);
        n0.f(iArrL2, iArrL3, iArrL2);
        n0.k(iArrL2, 15, iArrL2);
        n0.f(iArrL2, iArrL4, iArrL2);
        n0.k(iArrL2, 33, iArrL2);
        n0.f(iArrL2, iArrL, iArrL2);
        n0.k(iArrL2, 64, iArrL2);
        n0.f(iArrL2, iArr, iArrL2);
        n0.k(iArrL2, 30, iArrL);
        n0.j(iArrL, iArrL2);
        if (pj0.m.p(12, iArr, iArrL2)) {
            return new o0(iArrL);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrL = pj0.m.l(12);
        n0.j(this.f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrL = pj0.m.l(12);
        n0.m(this.f80984g, ((o0) eVar).f80984g, iArrL);
        return new o0(iArrL);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.m.r(this.f80984g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.m.R(12, this.f80984g);
    }

    public o0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80983h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f80984g = n0.e(bigInteger);
    }

    protected o0(int[] iArr) {
        this.f80984g = iArr;
    }
}
