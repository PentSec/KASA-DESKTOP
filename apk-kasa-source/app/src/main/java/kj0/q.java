package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class q extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80993h = o.f80978j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80994g;

    public q() {
        this.f80994g = pj0.e.g();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        p.a(this.f80994g, ((q) eVar).f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrG = pj0.e.g();
        p.b(this.f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        pj0.b.d(p.f80989a, ((q) eVar).f80994g, iArrG);
        p.d(iArrG, this.f80994g, iArrG);
        return new q(iArrG);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return pj0.e.l(this.f80994g, ((q) obj).f80994g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80993h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrG = pj0.e.g();
        pj0.b.d(p.f80989a, this.f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.e.s(this.f80994g);
    }

    public int hashCode() {
        return f80993h.hashCode() ^ org.bouncycastle.util.a.z(this.f80994g, 0, 6);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.e.u(this.f80994g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        p.d(this.f80994g, ((q) eVar).f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrG = pj0.e.g();
        p.f(this.f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80994g;
        if (pj0.e.u(iArr) || pj0.e.s(iArr)) {
            return this;
        }
        int[] iArrG = pj0.e.g();
        p.i(iArr, iArrG);
        p.d(iArrG, iArr, iArrG);
        int[] iArrG2 = pj0.e.g();
        p.i(iArrG, iArrG2);
        p.d(iArrG2, iArr, iArrG2);
        int[] iArrG3 = pj0.e.g();
        p.j(iArrG2, 3, iArrG3);
        p.d(iArrG3, iArrG2, iArrG3);
        p.j(iArrG3, 2, iArrG3);
        p.d(iArrG3, iArrG, iArrG3);
        p.j(iArrG3, 8, iArrG);
        p.d(iArrG, iArrG3, iArrG);
        p.j(iArrG, 3, iArrG3);
        p.d(iArrG3, iArrG2, iArrG3);
        int[] iArrG4 = pj0.e.g();
        p.j(iArrG3, 16, iArrG4);
        p.d(iArrG4, iArrG, iArrG4);
        p.j(iArrG4, 35, iArrG);
        p.d(iArrG, iArrG4, iArrG);
        p.j(iArrG, 70, iArrG4);
        p.d(iArrG4, iArrG, iArrG4);
        p.j(iArrG4, 19, iArrG);
        p.d(iArrG, iArrG3, iArrG);
        p.j(iArrG, 20, iArrG);
        p.d(iArrG, iArrG3, iArrG);
        p.j(iArrG, 4, iArrG);
        p.d(iArrG, iArrG2, iArrG);
        p.j(iArrG, 6, iArrG);
        p.d(iArrG, iArrG2, iArrG);
        p.i(iArrG, iArrG);
        p.i(iArrG, iArrG2);
        if (pj0.e.l(iArr, iArrG2)) {
            return new q(iArrG);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrG = pj0.e.g();
        p.i(this.f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        p.k(this.f80994g, ((q) eVar).f80994g, iArrG);
        return new q(iArrG);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.e.p(this.f80994g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.e.H(this.f80994g);
    }

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80993h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f80994g = p.c(bigInteger);
    }

    protected q(int[] iArr) {
        this.f80994g = iArr;
    }
}
