package jj0;

import hj0.e;
import java.math.BigInteger;
import pj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class c extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80180h = a.f80173j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80181g;

    public c() {
        this.f80181g = g.h();
    }

    @Override // hj0.e
    public e a(e eVar) {
        int[] iArrH = g.h();
        b.a(this.f80181g, ((c) eVar).f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e b() {
        int[] iArrH = g.h();
        b.b(this.f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e d(e eVar) {
        int[] iArrH = g.h();
        pj0.b.d(b.f80178a, ((c) eVar).f80181g, iArrH);
        b.e(iArrH, this.f80181g, iArrH);
        return new c(iArrH);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return g.m(this.f80181g, ((c) obj).f80181g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80180h.bitLength();
    }

    @Override // hj0.e
    public e g() {
        int[] iArrH = g.h();
        pj0.b.d(b.f80178a, this.f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return g.t(this.f80181g);
    }

    public int hashCode() {
        return f80180h.hashCode() ^ org.bouncycastle.util.a.z(this.f80181g, 0, 8);
    }

    @Override // hj0.e
    public boolean i() {
        return g.v(this.f80181g);
    }

    @Override // hj0.e
    public e j(e eVar) {
        int[] iArrH = g.h();
        b.e(this.f80181g, ((c) eVar).f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e m() {
        int[] iArrH = g.h();
        b.g(this.f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e n() {
        int[] iArr = this.f80181g;
        if (g.v(iArr) || g.t(iArr)) {
            return this;
        }
        int[] iArrH = g.h();
        b.j(iArr, iArrH);
        b.e(iArrH, iArr, iArrH);
        int[] iArrH2 = g.h();
        b.k(iArrH, 2, iArrH2);
        b.e(iArrH2, iArrH, iArrH2);
        int[] iArrH3 = g.h();
        b.k(iArrH2, 2, iArrH3);
        b.e(iArrH3, iArrH, iArrH3);
        b.k(iArrH3, 6, iArrH);
        b.e(iArrH, iArrH3, iArrH);
        int[] iArrH4 = g.h();
        b.k(iArrH, 12, iArrH4);
        b.e(iArrH4, iArrH, iArrH4);
        b.k(iArrH4, 6, iArrH);
        b.e(iArrH, iArrH3, iArrH);
        b.j(iArrH, iArrH3);
        b.e(iArrH3, iArr, iArrH3);
        b.k(iArrH3, 31, iArrH4);
        b.e(iArrH4, iArrH3, iArrH);
        b.k(iArrH4, 32, iArrH4);
        b.e(iArrH4, iArrH, iArrH4);
        b.k(iArrH4, 62, iArrH4);
        b.e(iArrH4, iArrH, iArrH4);
        b.k(iArrH4, 4, iArrH4);
        b.e(iArrH4, iArrH2, iArrH4);
        b.k(iArrH4, 32, iArrH4);
        b.e(iArrH4, iArr, iArrH4);
        b.k(iArrH4, 62, iArrH4);
        b.j(iArrH4, iArrH2);
        if (g.m(iArr, iArrH2)) {
            return new c(iArrH4);
        }
        return null;
    }

    @Override // hj0.e
    public e o() {
        int[] iArrH = g.h();
        b.j(this.f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e r(e eVar) {
        int[] iArrH = g.h();
        b.m(this.f80181g, ((c) eVar).f80181g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public boolean s() {
        return g.q(this.f80181g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return g.J(this.f80181g);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80180h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f80181g = b.d(bigInteger);
    }

    protected c(int[] iArr) {
        this.f80181g = iArr;
    }
}
