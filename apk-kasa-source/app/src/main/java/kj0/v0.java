package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class v0 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f81033g;

    public v0() {
        this.f81033g = pj0.c.f();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrF = pj0.c.f();
        u0.a(this.f81033g, ((v0) eVar).f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrF = pj0.c.f();
        u0.c(this.f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            return pj0.c.j(this.f81033g, ((v0) obj).f81033g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 113;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrF = pj0.c.f();
        u0.h(this.f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.c.p(this.f81033g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f81033g, 0, 2) ^ 113009;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.c.r(this.f81033g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrF = pj0.c.f();
        u0.i(this.f81033g, ((v0) eVar).f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f81033g;
        long[] jArr2 = ((v0) eVar).f81033g;
        long[] jArr3 = ((v0) eVar2).f81033g;
        long[] jArr4 = ((v0) eVar3).f81033g;
        long[] jArrH = pj0.c.h();
        u0.j(jArr, jArr2, jArrH);
        u0.j(jArr3, jArr4, jArrH);
        long[] jArrF = pj0.c.f();
        u0.k(jArrH, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrF = pj0.c.f();
        u0.m(this.f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrF = pj0.c.f();
        u0.n(this.f81033g, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f81033g;
        long[] jArr2 = ((v0) eVar).f81033g;
        long[] jArr3 = ((v0) eVar2).f81033g;
        long[] jArrH = pj0.c.h();
        u0.o(jArr, jArrH);
        u0.j(jArr2, jArr3, jArrH);
        long[] jArrF = pj0.c.f();
        u0.k(jArrH, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrF = pj0.c.f();
        u0.p(this.f81033g, i11, jArrF);
        return new v0(jArrF);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f81033g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.c.y(this.f81033g);
    }

    @Override // hj0.e.a
    public int u() {
        return u0.q(this.f81033g);
    }

    public v0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f81033g = u0.d(bigInteger);
    }

    protected v0(long[] jArr) {
        this.f81033g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
