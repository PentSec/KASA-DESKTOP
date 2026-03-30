package kj0;

import androidx.databinding.library.baseAdapters.BR;
import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b1 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80879g;

    public b1() {
        this.f80879g = pj0.e.h();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrH = pj0.e.h();
        a1.a(this.f80879g, ((b1) eVar).f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrH = pj0.e.h();
        a1.c(this.f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1) {
            return pj0.e.m(this.f80879g, ((b1) obj).f80879g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return BR.macAddress;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrH = pj0.e.h();
        a1.i(this.f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.e.t(this.f80879g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80879g, 0, 3) ^ 131832;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.e.v(this.f80879g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrH = pj0.e.h();
        a1.j(this.f80879g, ((b1) eVar).f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80879g;
        long[] jArr2 = ((b1) eVar).f80879g;
        long[] jArr3 = ((b1) eVar2).f80879g;
        long[] jArr4 = ((b1) eVar3).f80879g;
        long[] jArrM = pj0.m.m(5);
        a1.k(jArr, jArr2, jArrM);
        a1.k(jArr3, jArr4, jArrM);
        long[] jArrH = pj0.e.h();
        a1.l(jArrM, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrH = pj0.e.h();
        a1.n(this.f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrH = pj0.e.h();
        a1.o(this.f80879g, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80879g;
        long[] jArr2 = ((b1) eVar).f80879g;
        long[] jArr3 = ((b1) eVar2).f80879g;
        long[] jArrM = pj0.m.m(5);
        a1.p(jArr, jArrM);
        a1.k(jArr2, jArr3, jArrM);
        long[] jArrH = pj0.e.h();
        a1.l(jArrM, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrH = pj0.e.h();
        a1.q(this.f80879g, i11, jArrH);
        return new b1(jArrH);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80879g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.e.I(this.f80879g);
    }

    @Override // hj0.e.a
    public int u() {
        return a1.r(this.f80879g);
    }

    public b1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f80879g = a1.d(bigInteger);
    }

    protected b1(long[] jArr) {
        this.f80879g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
