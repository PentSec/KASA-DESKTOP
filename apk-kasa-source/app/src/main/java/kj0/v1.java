package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class v1 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f81034g;

    public v1() {
        this.f81034g = pj0.g.i();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        u1.a(this.f81034g, ((v1) eVar).f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrI = pj0.g.i();
        u1.c(this.f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v1) {
            return pj0.g.n(this.f81034g, ((v1) obj).f81034g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 233;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrI = pj0.g.i();
        u1.j(this.f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.g.u(this.f81034g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f81034g, 0, 4) ^ 2330074;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.g.w(this.f81034g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        u1.k(this.f81034g, ((v1) eVar).f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f81034g;
        long[] jArr2 = ((v1) eVar).f81034g;
        long[] jArr3 = ((v1) eVar2).f81034g;
        long[] jArr4 = ((v1) eVar3).f81034g;
        long[] jArrK = pj0.g.k();
        u1.l(jArr, jArr2, jArrK);
        u1.l(jArr3, jArr4, jArrK);
        long[] jArrI = pj0.g.i();
        u1.m(jArrK, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrI = pj0.g.i();
        u1.o(this.f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrI = pj0.g.i();
        u1.p(this.f81034g, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f81034g;
        long[] jArr2 = ((v1) eVar).f81034g;
        long[] jArr3 = ((v1) eVar2).f81034g;
        long[] jArrK = pj0.g.k();
        u1.q(jArr, jArrK);
        u1.l(jArr2, jArr3, jArrK);
        long[] jArrI = pj0.g.i();
        u1.m(jArrK, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrI = pj0.g.i();
        u1.r(this.f81034g, i11, jArrI);
        return new v1(jArrI);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f81034g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.g.K(this.f81034g);
    }

    @Override // hj0.e.a
    public int u() {
        return u1.s(this.f81034g);
    }

    public v1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f81034g = u1.d(bigInteger);
    }

    protected v1(long[] jArr) {
        this.f81034g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
