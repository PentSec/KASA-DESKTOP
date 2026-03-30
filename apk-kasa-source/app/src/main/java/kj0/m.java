package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class m extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80960h = k.f80945j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80961g;

    public m() {
        this.f80961g = pj0.d.d();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        l.a(this.f80961g, ((m) eVar).f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrD = pj0.d.d();
        l.b(this.f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        pj0.b.d(l.f80956a, ((m) eVar).f80961g, iArrD);
        l.d(iArrD, this.f80961g, iArrD);
        return new m(iArrD);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return pj0.d.f(this.f80961g, ((m) obj).f80961g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80960h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrD = pj0.d.d();
        pj0.b.d(l.f80956a, this.f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.d.j(this.f80961g);
    }

    public int hashCode() {
        return f80960h.hashCode() ^ org.bouncycastle.util.a.z(this.f80961g, 0, 5);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.d.k(this.f80961g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        l.d(this.f80961g, ((m) eVar).f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrD = pj0.d.d();
        l.f(this.f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80961g;
        if (pj0.d.k(iArr) || pj0.d.j(iArr)) {
            return this;
        }
        int[] iArrD = pj0.d.d();
        l.i(iArr, iArrD);
        l.d(iArrD, iArr, iArrD);
        int[] iArrD2 = pj0.d.d();
        l.i(iArrD, iArrD2);
        l.d(iArrD2, iArr, iArrD2);
        int[] iArrD3 = pj0.d.d();
        l.i(iArrD2, iArrD3);
        l.d(iArrD3, iArr, iArrD3);
        int[] iArrD4 = pj0.d.d();
        l.j(iArrD3, 3, iArrD4);
        l.d(iArrD4, iArrD2, iArrD4);
        l.j(iArrD4, 7, iArrD3);
        l.d(iArrD3, iArrD4, iArrD3);
        l.j(iArrD3, 3, iArrD4);
        l.d(iArrD4, iArrD2, iArrD4);
        int[] iArrD5 = pj0.d.d();
        l.j(iArrD4, 14, iArrD5);
        l.d(iArrD5, iArrD3, iArrD5);
        l.j(iArrD5, 31, iArrD3);
        l.d(iArrD3, iArrD5, iArrD3);
        l.j(iArrD3, 62, iArrD5);
        l.d(iArrD5, iArrD3, iArrD5);
        l.j(iArrD5, 3, iArrD3);
        l.d(iArrD3, iArrD2, iArrD3);
        l.j(iArrD3, 18, iArrD3);
        l.d(iArrD3, iArrD4, iArrD3);
        l.j(iArrD3, 2, iArrD3);
        l.d(iArrD3, iArr, iArrD3);
        l.j(iArrD3, 3, iArrD3);
        l.d(iArrD3, iArrD, iArrD3);
        l.j(iArrD3, 6, iArrD3);
        l.d(iArrD3, iArrD2, iArrD3);
        l.j(iArrD3, 2, iArrD3);
        l.d(iArrD3, iArr, iArrD3);
        l.i(iArrD3, iArrD);
        if (pj0.d.f(iArr, iArrD)) {
            return new m(iArrD3);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrD = pj0.d.d();
        l.i(this.f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        l.k(this.f80961g, ((m) eVar).f80961g, iArrD);
        return new m(iArrD);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.d.h(this.f80961g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.d.u(this.f80961g);
    }

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80960h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f80961g = l.c(bigInteger);
    }

    protected m(int[] iArr) {
        this.f80961g = iArr;
    }
}
