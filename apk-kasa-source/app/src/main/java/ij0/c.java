package ij0;

import hj0.e;
import java.math.BigInteger;
import pj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class c extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f78581h = a.f78574j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f78582i = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f78583g;

    public c() {
        this.f78583g = g.h();
    }

    @Override // hj0.e
    public e a(e eVar) {
        int[] iArrH = g.h();
        b.a(this.f78583g, ((c) eVar).f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e b() {
        int[] iArrH = g.h();
        b.b(this.f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e d(e eVar) {
        int[] iArrH = g.h();
        pj0.b.d(b.f78579a, ((c) eVar).f78583g, iArrH);
        b.e(iArrH, this.f78583g, iArrH);
        return new c(iArrH);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return g.m(this.f78583g, ((c) obj).f78583g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f78581h.bitLength();
    }

    @Override // hj0.e
    public e g() {
        int[] iArrH = g.h();
        pj0.b.d(b.f78579a, this.f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return g.t(this.f78583g);
    }

    public int hashCode() {
        return f78581h.hashCode() ^ org.bouncycastle.util.a.z(this.f78583g, 0, 8);
    }

    @Override // hj0.e
    public boolean i() {
        return g.v(this.f78583g);
    }

    @Override // hj0.e
    public e j(e eVar) {
        int[] iArrH = g.h();
        b.e(this.f78583g, ((c) eVar).f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e m() {
        int[] iArrH = g.h();
        b.g(this.f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e n() {
        int[] iArr = this.f78583g;
        if (g.v(iArr) || g.t(iArr)) {
            return this;
        }
        int[] iArrH = g.h();
        b.j(iArr, iArrH);
        b.e(iArrH, iArr, iArrH);
        b.j(iArrH, iArrH);
        b.e(iArrH, iArr, iArrH);
        int[] iArrH2 = g.h();
        b.j(iArrH, iArrH2);
        b.e(iArrH2, iArr, iArrH2);
        int[] iArrH3 = g.h();
        b.k(iArrH2, 3, iArrH3);
        b.e(iArrH3, iArrH, iArrH3);
        b.k(iArrH3, 4, iArrH);
        b.e(iArrH, iArrH2, iArrH);
        b.k(iArrH, 4, iArrH3);
        b.e(iArrH3, iArrH2, iArrH3);
        b.k(iArrH3, 15, iArrH2);
        b.e(iArrH2, iArrH3, iArrH2);
        b.k(iArrH2, 30, iArrH3);
        b.e(iArrH3, iArrH2, iArrH3);
        b.k(iArrH3, 60, iArrH2);
        b.e(iArrH2, iArrH3, iArrH2);
        b.k(iArrH2, 11, iArrH3);
        b.e(iArrH3, iArrH, iArrH3);
        b.k(iArrH3, 120, iArrH);
        b.e(iArrH, iArrH2, iArrH);
        b.j(iArrH, iArrH);
        b.j(iArrH, iArrH2);
        if (g.m(iArr, iArrH2)) {
            return new c(iArrH);
        }
        b.e(iArrH, f78582i, iArrH);
        b.j(iArrH, iArrH2);
        if (g.m(iArr, iArrH2)) {
            return new c(iArrH);
        }
        return null;
    }

    @Override // hj0.e
    public e o() {
        int[] iArrH = g.h();
        b.j(this.f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public e r(e eVar) {
        int[] iArrH = g.h();
        b.n(this.f78583g, ((c) eVar).f78583g, iArrH);
        return new c(iArrH);
    }

    @Override // hj0.e
    public boolean s() {
        return g.q(this.f78583g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return g.J(this.f78583g);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f78581h) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f78583g = b.d(bigInteger);
    }

    protected c(int[] iArr) {
        this.f78583g = iArr;
    }
}
