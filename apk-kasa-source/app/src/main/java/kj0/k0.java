package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class k0 extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80950h = i0.f80930j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80951g;

    public k0() {
        this.f80951g = pj0.g.h();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        j0.a(this.f80951g, ((k0) eVar).f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrH = pj0.g.h();
        j0.b(this.f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        pj0.b.d(j0.f80943a, ((k0) eVar).f80951g, iArrH);
        j0.e(iArrH, this.f80951g, iArrH);
        return new k0(iArrH);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            return pj0.g.m(this.f80951g, ((k0) obj).f80951g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80950h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrH = pj0.g.h();
        pj0.b.d(j0.f80943a, this.f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.g.t(this.f80951g);
    }

    public int hashCode() {
        return f80950h.hashCode() ^ org.bouncycastle.util.a.z(this.f80951g, 0, 8);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.g.v(this.f80951g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        j0.e(this.f80951g, ((k0) eVar).f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrH = pj0.g.h();
        j0.g(this.f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80951g;
        if (pj0.g.v(iArr) || pj0.g.t(iArr)) {
            return this;
        }
        int[] iArrH = pj0.g.h();
        int[] iArrH2 = pj0.g.h();
        j0.j(iArr, iArrH);
        j0.e(iArrH, iArr, iArrH);
        j0.k(iArrH, 2, iArrH2);
        j0.e(iArrH2, iArrH, iArrH2);
        j0.k(iArrH2, 4, iArrH);
        j0.e(iArrH, iArrH2, iArrH);
        j0.k(iArrH, 8, iArrH2);
        j0.e(iArrH2, iArrH, iArrH2);
        j0.k(iArrH2, 16, iArrH);
        j0.e(iArrH, iArrH2, iArrH);
        j0.k(iArrH, 32, iArrH);
        j0.e(iArrH, iArr, iArrH);
        j0.k(iArrH, 96, iArrH);
        j0.e(iArrH, iArr, iArrH);
        j0.k(iArrH, 94, iArrH);
        j0.j(iArrH, iArrH2);
        if (pj0.g.m(iArr, iArrH2)) {
            return new k0(iArrH);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrH = pj0.g.h();
        j0.j(this.f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        j0.m(this.f80951g, ((k0) eVar).f80951g, iArrH);
        return new k0(iArrH);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.g.q(this.f80951g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.g.J(this.f80951g);
    }

    public k0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80950h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f80951g = j0.d(bigInteger);
    }

    protected k0(int[] iArr) {
        this.f80951g = iArr;
    }
}
