package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b2 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80880g;

    public b2() {
        this.f80880g = pj0.g.i();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        a2.a(this.f80880g, ((b2) eVar).f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrI = pj0.g.i();
        a2.c(this.f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            return pj0.g.n(this.f80880g, ((b2) obj).f80880g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 239;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrI = pj0.g.i();
        a2.j(this.f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.g.u(this.f80880g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80880g, 0, 4) ^ 23900158;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.g.w(this.f80880g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        a2.k(this.f80880g, ((b2) eVar).f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80880g;
        long[] jArr2 = ((b2) eVar).f80880g;
        long[] jArr3 = ((b2) eVar2).f80880g;
        long[] jArr4 = ((b2) eVar3).f80880g;
        long[] jArrK = pj0.g.k();
        a2.l(jArr, jArr2, jArrK);
        a2.l(jArr3, jArr4, jArrK);
        long[] jArrI = pj0.g.i();
        a2.m(jArrK, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrI = pj0.g.i();
        a2.o(this.f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrI = pj0.g.i();
        a2.p(this.f80880g, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80880g;
        long[] jArr2 = ((b2) eVar).f80880g;
        long[] jArr3 = ((b2) eVar2).f80880g;
        long[] jArrK = pj0.g.k();
        a2.q(jArr, jArrK);
        a2.l(jArr2, jArr3, jArrK);
        long[] jArrI = pj0.g.i();
        a2.m(jArrK, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrI = pj0.g.i();
        a2.r(this.f80880g, i11, jArrI);
        return new b2(jArrI);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80880g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.g.K(this.f80880g);
    }

    @Override // hj0.e.a
    public int u() {
        return a2.s(this.f80880g);
    }

    public b2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f80880g = a2.d(bigInteger);
    }

    protected b2(long[] jArr) {
        this.f80880g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
