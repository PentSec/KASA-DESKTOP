package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class u extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f81025h = s.f81007j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f81026g;

    public u() {
        this.f81026g = pj0.e.g();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        t.a(this.f81026g, ((u) eVar).f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrG = pj0.e.g();
        t.b(this.f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        pj0.b.d(t.f81022a, ((u) eVar).f81026g, iArrG);
        t.e(iArrG, this.f81026g, iArrG);
        return new u(iArrG);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return pj0.e.l(this.f81026g, ((u) obj).f81026g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f81025h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrG = pj0.e.g();
        pj0.b.d(t.f81022a, this.f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.e.s(this.f81026g);
    }

    public int hashCode() {
        return f81025h.hashCode() ^ org.bouncycastle.util.a.z(this.f81026g, 0, 6);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.e.u(this.f81026g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        t.e(this.f81026g, ((u) eVar).f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrG = pj0.e.g();
        t.g(this.f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f81026g;
        if (pj0.e.u(iArr) || pj0.e.s(iArr)) {
            return this;
        }
        int[] iArrG = pj0.e.g();
        int[] iArrG2 = pj0.e.g();
        t.j(iArr, iArrG);
        t.e(iArrG, iArr, iArrG);
        t.k(iArrG, 2, iArrG2);
        t.e(iArrG2, iArrG, iArrG2);
        t.k(iArrG2, 4, iArrG);
        t.e(iArrG, iArrG2, iArrG);
        t.k(iArrG, 8, iArrG2);
        t.e(iArrG2, iArrG, iArrG2);
        t.k(iArrG2, 16, iArrG);
        t.e(iArrG, iArrG2, iArrG);
        t.k(iArrG, 32, iArrG2);
        t.e(iArrG2, iArrG, iArrG2);
        t.k(iArrG2, 64, iArrG);
        t.e(iArrG, iArrG2, iArrG);
        t.k(iArrG, 62, iArrG);
        t.j(iArrG, iArrG2);
        if (pj0.e.l(iArr, iArrG2)) {
            return new u(iArrG);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrG = pj0.e.g();
        t.j(this.f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrG = pj0.e.g();
        t.m(this.f81026g, ((u) eVar).f81026g, iArrG);
        return new u(iArrG);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.e.p(this.f81026g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.e.H(this.f81026g);
    }

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f81025h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f81026g = t.d(bigInteger);
    }

    protected u(int[] iArr) {
        this.f81026g = iArr;
    }
}
