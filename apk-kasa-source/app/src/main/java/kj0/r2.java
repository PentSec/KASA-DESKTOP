package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class r2 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f81006g;

    public r2() {
        this.f81006g = pj0.l.b();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrB = pj0.l.b();
        q2.b(this.f81006g, ((r2) eVar).f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrB = pj0.l.b();
        q2.f(this.f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2) {
            return pj0.l.d(this.f81006g, ((r2) obj).f81006g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 571;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrB = pj0.l.b();
        q2.k(this.f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.l.f(this.f81006g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f81006g, 0, 9) ^ 5711052;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.l.g(this.f81006g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrB = pj0.l.b();
        q2.l(this.f81006g, ((r2) eVar).f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f81006g;
        long[] jArr2 = ((r2) eVar).f81006g;
        long[] jArr3 = ((r2) eVar2).f81006g;
        long[] jArr4 = ((r2) eVar3).f81006g;
        long[] jArrC = pj0.l.c();
        q2.m(jArr, jArr2, jArrC);
        q2.m(jArr3, jArr4, jArrC);
        long[] jArrB = pj0.l.b();
        q2.q(jArrC, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrB = pj0.l.b();
        q2.s(this.f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrB = pj0.l.b();
        q2.t(this.f81006g, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f81006g;
        long[] jArr2 = ((r2) eVar).f81006g;
        long[] jArr3 = ((r2) eVar2).f81006g;
        long[] jArrC = pj0.l.c();
        q2.u(jArr, jArrC);
        q2.m(jArr2, jArr3, jArrC);
        long[] jArrB = pj0.l.b();
        q2.q(jArrC, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrB = pj0.l.b();
        q2.v(this.f81006g, i11, jArrB);
        return new r2(jArrB);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f81006g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.l.h(this.f81006g);
    }

    @Override // hj0.e.a
    public int u() {
        return q2.w(this.f81006g);
    }

    public r2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f81006g = q2.g(bigInteger);
    }

    protected r2(long[] jArr) {
        this.f81006g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
