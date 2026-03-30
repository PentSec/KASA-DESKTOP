package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class l2 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80959g;

    public l2() {
        this.f80959g = pj0.j.b();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrB = pj0.j.b();
        k2.a(this.f80959g, ((l2) eVar).f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrB = pj0.j.b();
        k2.c(this.f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l2) {
            return pj0.j.d(this.f80959g, ((l2) obj).f80959g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return 409;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrB = pj0.j.b();
        k2.j(this.f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.j.f(this.f80959g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80959g, 0, 7) ^ 4090087;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.j.g(this.f80959g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrB = pj0.j.b();
        k2.k(this.f80959g, ((l2) eVar).f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80959g;
        long[] jArr2 = ((l2) eVar).f80959g;
        long[] jArr3 = ((l2) eVar2).f80959g;
        long[] jArr4 = ((l2) eVar3).f80959g;
        long[] jArrM = pj0.m.m(13);
        k2.l(jArr, jArr2, jArrM);
        k2.l(jArr3, jArr4, jArrM);
        long[] jArrB = pj0.j.b();
        k2.m(jArrM, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrB = pj0.j.b();
        k2.o(this.f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrB = pj0.j.b();
        k2.p(this.f80959g, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80959g;
        long[] jArr2 = ((l2) eVar).f80959g;
        long[] jArr3 = ((l2) eVar2).f80959g;
        long[] jArrM = pj0.m.m(13);
        k2.q(jArr, jArrM);
        k2.l(jArr2, jArr3, jArrM);
        long[] jArrB = pj0.j.b();
        k2.m(jArrM, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrB = pj0.j.b();
        k2.r(this.f80959g, i11, jArrB);
        return new l2(jArrB);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80959g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.j.h(this.f80959g);
    }

    @Override // hj0.e.a
    public int u() {
        return k2.s(this.f80959g);
    }

    public l2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f80959g = k2.d(bigInteger);
    }

    protected l2(long[] jArr) {
        this.f80959g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
