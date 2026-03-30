package kj0;

import androidx.databinding.library.baseAdapters.BR;
import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class p1 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80992g;

    public p1() {
        this.f80992g = pj0.g.i();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        o1.a(this.f80992g, ((p1) eVar).f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrI = pj0.g.i();
        o1.c(this.f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            return pj0.g.n(this.f80992g, ((p1) obj).f80992g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return BR.speedTagVisible;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrI = pj0.g.i();
        o1.j(this.f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.g.u(this.f80992g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80992g, 0, 4) ^ 1930015;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.g.w(this.f80992g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrI = pj0.g.i();
        o1.k(this.f80992g, ((p1) eVar).f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80992g;
        long[] jArr2 = ((p1) eVar).f80992g;
        long[] jArr3 = ((p1) eVar2).f80992g;
        long[] jArr4 = ((p1) eVar3).f80992g;
        long[] jArrK = pj0.g.k();
        o1.l(jArr, jArr2, jArrK);
        o1.l(jArr3, jArr4, jArrK);
        long[] jArrI = pj0.g.i();
        o1.m(jArrK, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrI = pj0.g.i();
        o1.o(this.f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrI = pj0.g.i();
        o1.p(this.f80992g, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80992g;
        long[] jArr2 = ((p1) eVar).f80992g;
        long[] jArr3 = ((p1) eVar2).f80992g;
        long[] jArrK = pj0.g.k();
        o1.q(jArr, jArrK);
        o1.l(jArr2, jArr3, jArrK);
        long[] jArrI = pj0.g.i();
        o1.m(jArrK, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrI = pj0.g.i();
        o1.r(this.f80992g, i11, jArrI);
        return new p1(jArrI);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80992g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.g.K(this.f80992g);
    }

    @Override // hj0.e.a
    public int u() {
        return o1.s(this.f80992g);
    }

    public p1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f80992g = o1.d(bigInteger);
    }

    protected p1(long[] jArr) {
        this.f80992g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
