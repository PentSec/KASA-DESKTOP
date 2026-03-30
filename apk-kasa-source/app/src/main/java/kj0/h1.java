package kj0;

import androidx.databinding.library.baseAdapters.BR;
import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class h1 extends e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long[] f80927g;

    public h1() {
        this.f80927g = pj0.e.h();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        long[] jArrH = pj0.e.h();
        g1.a(this.f80927g, ((h1) eVar).f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e b() {
        long[] jArrH = pj0.e.h();
        g1.c(this.f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        return j(eVar.g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h1) {
            return pj0.e.m(this.f80927g, ((h1) obj).f80927g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return BR.presenter;
    }

    @Override // hj0.e
    public hj0.e g() {
        long[] jArrH = pj0.e.h();
        g1.i(this.f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.e.t(this.f80927g);
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A(this.f80927g, 0, 3) ^ 163763;
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.e.v(this.f80927g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        long[] jArrH = pj0.e.h();
        g1.j(this.f80927g, ((h1) eVar).f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e k(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        return l(eVar, eVar2, eVar3);
    }

    @Override // hj0.e
    public hj0.e l(hj0.e eVar, hj0.e eVar2, hj0.e eVar3) {
        long[] jArr = this.f80927g;
        long[] jArr2 = ((h1) eVar).f80927g;
        long[] jArr3 = ((h1) eVar2).f80927g;
        long[] jArr4 = ((h1) eVar3).f80927g;
        long[] jArrJ = pj0.e.j();
        g1.k(jArr, jArr2, jArrJ);
        g1.k(jArr3, jArr4, jArrJ);
        long[] jArrH = pj0.e.h();
        g1.l(jArrJ, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e n() {
        long[] jArrH = pj0.e.h();
        g1.n(this.f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e o() {
        long[] jArrH = pj0.e.h();
        g1.o(this.f80927g, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e p(hj0.e eVar, hj0.e eVar2) {
        long[] jArr = this.f80927g;
        long[] jArr2 = ((h1) eVar).f80927g;
        long[] jArr3 = ((h1) eVar2).f80927g;
        long[] jArrJ = pj0.e.j();
        g1.p(jArr, jArrJ);
        g1.k(jArr2, jArr3, jArrJ);
        long[] jArrH = pj0.e.h();
        g1.l(jArrJ, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e q(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArrH = pj0.e.h();
        g1.q(this.f80927g, i11, jArrH);
        return new h1(jArrH);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        return a(eVar);
    }

    @Override // hj0.e
    public boolean s() {
        return (this.f80927g[0] & 1) != 0;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.e.I(this.f80927g);
    }

    @Override // hj0.e.a
    public int u() {
        return g1.r(this.f80927g);
    }

    public h1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f80927g = g1.d(bigInteger);
    }

    protected h1(long[] jArr) {
        this.f80927g = jArr;
    }

    @Override // hj0.e
    public hj0.e m() {
        return this;
    }
}
