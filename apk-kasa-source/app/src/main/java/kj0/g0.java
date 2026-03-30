package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class g0 extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80917h = e0.f80898j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80918g;

    public g0() {
        this.f80918g = pj0.g.h();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        f0.a(this.f80918g, ((g0) eVar).f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrH = pj0.g.h();
        f0.b(this.f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        pj0.b.d(f0.f80908a, ((g0) eVar).f80918g, iArrH);
        f0.d(iArrH, this.f80918g, iArrH);
        return new g0(iArrH);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            return pj0.g.m(this.f80918g, ((g0) obj).f80918g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80917h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrH = pj0.g.h();
        pj0.b.d(f0.f80908a, this.f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.g.t(this.f80918g);
    }

    public int hashCode() {
        return f80917h.hashCode() ^ org.bouncycastle.util.a.z(this.f80918g, 0, 8);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.g.v(this.f80918g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        f0.d(this.f80918g, ((g0) eVar).f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrH = pj0.g.h();
        f0.f(this.f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80918g;
        if (pj0.g.v(iArr) || pj0.g.t(iArr)) {
            return this;
        }
        int[] iArrH = pj0.g.h();
        f0.i(iArr, iArrH);
        f0.d(iArrH, iArr, iArrH);
        int[] iArrH2 = pj0.g.h();
        f0.i(iArrH, iArrH2);
        f0.d(iArrH2, iArr, iArrH2);
        int[] iArrH3 = pj0.g.h();
        f0.j(iArrH2, 3, iArrH3);
        f0.d(iArrH3, iArrH2, iArrH3);
        f0.j(iArrH3, 3, iArrH3);
        f0.d(iArrH3, iArrH2, iArrH3);
        f0.j(iArrH3, 2, iArrH3);
        f0.d(iArrH3, iArrH, iArrH3);
        int[] iArrH4 = pj0.g.h();
        f0.j(iArrH3, 11, iArrH4);
        f0.d(iArrH4, iArrH3, iArrH4);
        f0.j(iArrH4, 22, iArrH3);
        f0.d(iArrH3, iArrH4, iArrH3);
        int[] iArrH5 = pj0.g.h();
        f0.j(iArrH3, 44, iArrH5);
        f0.d(iArrH5, iArrH3, iArrH5);
        int[] iArrH6 = pj0.g.h();
        f0.j(iArrH5, 88, iArrH6);
        f0.d(iArrH6, iArrH5, iArrH6);
        f0.j(iArrH6, 44, iArrH5);
        f0.d(iArrH5, iArrH3, iArrH5);
        f0.j(iArrH5, 3, iArrH3);
        f0.d(iArrH3, iArrH2, iArrH3);
        f0.j(iArrH3, 23, iArrH3);
        f0.d(iArrH3, iArrH4, iArrH3);
        f0.j(iArrH3, 6, iArrH3);
        f0.d(iArrH3, iArrH, iArrH3);
        f0.j(iArrH3, 2, iArrH3);
        f0.i(iArrH3, iArrH);
        if (pj0.g.m(iArr, iArrH)) {
            return new g0(iArrH3);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrH = pj0.g.h();
        f0.i(this.f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrH = pj0.g.h();
        f0.k(this.f80918g, ((g0) eVar).f80918g, iArrH);
        return new g0(iArrH);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.g.q(this.f80918g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.g.J(this.f80918g);
    }

    public g0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80917h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f80918g = f0.c(bigInteger);
    }

    protected g0(int[] iArr) {
        this.f80918g = iArr;
    }
}
