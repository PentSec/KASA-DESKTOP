package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class f2 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80911g;

    public f2() {
        this.f80911g = pj0.h.b();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrB = pj0.h.b();
        e2.a(this.f80911g, ((f2) eVar).f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrB = pj0.h.b();
        e2.c(this.f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f2) {
            return pj0.h.d(this.f80911g, ((f2) obj).f80911g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 283;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrB = pj0.h.b();
        e2.j(this.f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.h.f(this.f80911g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80911g, 0, 5) ^ 2831275;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.h.g(this.f80911g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrB = pj0.h.b();
        e2.k(this.f80911g, ((f2) eVar).f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80911g;
        long[] jArr2 = ((f2) eVar).f80911g;
        long[] jArr3 = ((f2) eVar2).f80911g;
        long[] jArr4 = ((f2) eVar3).f80911g;
        long[] jArrM = pj0.m.m(9);
        e2.l(jArr, jArr2, jArrM);
        e2.l(jArr3, jArr4, jArrM);
        long[] jArrB = pj0.h.b();
        e2.m(jArrM, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrB = pj0.h.b();
        e2.o(this.f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrB = pj0.h.b();
        e2.p(this.f80911g, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80911g;
        long[] jArr2 = ((f2) eVar).f80911g;
        long[] jArr3 = ((f2) eVar2).f80911g;
        long[] jArrM = pj0.m.m(9);
        e2.q(jArr, jArrM);
        e2.l(jArr2, jArr3, jArrM);
        long[] jArrB = pj0.h.b();
        e2.m(jArrM, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrB = pj0.h.b();
        e2.r(this.f80911g, i11, jArrB);
        return new f2(jArrB);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80911g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.h.h(this.f80911g);
    }

    @Override // hj0.e.a
    public int u() {
        return e2.s(this.f80911g);
    }

    public f2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f80911g = e2.d(bigInteger);
    }

    protected f2(long[] jArr) {
        this.f80911g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
