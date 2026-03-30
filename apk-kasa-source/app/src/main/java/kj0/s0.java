package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class s0 extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f81012h = q0.f80995j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f81013g;

    public s0() {
        this.f81013g = pj0.m.l(17);
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrL = pj0.m.l(17);
        r0.a(this.f81013g, ((s0) eVar).f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrL = pj0.m.l(17);
        r0.b(this.f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrL = pj0.m.l(17);
        pj0.b.d(r0.f81005a, ((s0) eVar).f81013g, iArrL);
        r0.f(iArrL, this.f81013g, iArrL);
        return new s0(iArrL);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0) {
            return pj0.m.p(17, this.f81013g, ((s0) obj).f81013g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f81012h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrL = pj0.m.l(17);
        pj0.b.d(r0.f81005a, this.f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.m.x(17, this.f81013g);
    }

    public int hashCode() {
        return f81012h.hashCode() ^ org.bouncycastle.util.a.z(this.f81013g, 0, 17);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.m.y(17, this.f81013g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrL = pj0.m.l(17);
        r0.f(this.f81013g, ((s0) eVar).f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrL = pj0.m.l(17);
        r0.g(this.f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f81013g;
        if (pj0.m.y(17, iArr) || pj0.m.x(17, iArr)) {
            return this;
        }
        int[] iArrL = pj0.m.l(17);
        int[] iArrL2 = pj0.m.l(17);
        r0.k(iArr, 519, iArrL);
        r0.j(iArrL, iArrL2);
        if (pj0.m.p(17, iArr, iArrL2)) {
            return new s0(iArrL);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrL = pj0.m.l(17);
        r0.j(this.f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrL = pj0.m.l(17);
        r0.l(this.f81013g, ((s0) eVar).f81013g, iArrL);
        return new s0(iArrL);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.m.r(this.f81013g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.m.R(17, this.f81013g);
    }

    public s0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f81012h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f81013g = r0.c(bigInteger);
    }

    protected s0(int[] iArr) {
        this.f81013g = iArr;
    }
}
