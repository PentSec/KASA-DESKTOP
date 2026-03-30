package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class i extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80928h = g.f80912j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80929g;

    public i() {
        this.f80929g = pj0.d.d();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        h.a(this.f80929g, ((i) eVar).f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrD = pj0.d.d();
        h.b(this.f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        pj0.b.d(h.f80924a, ((i) eVar).f80929g, iArrD);
        h.d(iArrD, this.f80929g, iArrD);
        return new i(iArrD);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return pj0.d.f(this.f80929g, ((i) obj).f80929g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80928h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrD = pj0.d.d();
        pj0.b.d(h.f80924a, this.f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.d.j(this.f80929g);
    }

    public int hashCode() {
        return f80928h.hashCode() ^ org.bouncycastle.util.a.z(this.f80929g, 0, 5);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.d.k(this.f80929g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        h.d(this.f80929g, ((i) eVar).f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrD = pj0.d.d();
        h.f(this.f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80929g;
        if (pj0.d.k(iArr) || pj0.d.j(iArr)) {
            return this;
        }
        int[] iArrD = pj0.d.d();
        h.i(iArr, iArrD);
        h.d(iArrD, iArr, iArrD);
        int[] iArrD2 = pj0.d.d();
        h.j(iArrD, 2, iArrD2);
        h.d(iArrD2, iArrD, iArrD2);
        h.j(iArrD2, 4, iArrD);
        h.d(iArrD, iArrD2, iArrD);
        h.j(iArrD, 8, iArrD2);
        h.d(iArrD2, iArrD, iArrD2);
        h.j(iArrD2, 16, iArrD);
        h.d(iArrD, iArrD2, iArrD);
        h.j(iArrD, 32, iArrD2);
        h.d(iArrD2, iArrD, iArrD2);
        h.j(iArrD2, 64, iArrD);
        h.d(iArrD, iArrD2, iArrD);
        h.i(iArrD, iArrD2);
        h.d(iArrD2, iArr, iArrD2);
        h.j(iArrD2, 29, iArrD2);
        h.i(iArrD2, iArrD);
        if (pj0.d.f(iArr, iArrD)) {
            return new i(iArrD2);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrD = pj0.d.d();
        h.i(this.f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrD = pj0.d.d();
        h.k(this.f80929g, ((i) eVar).f80929g, iArrD);
        return new i(iArrD);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.d.h(this.f80929g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.d.u(this.f80929g);
    }

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80928h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f80929g = h.c(bigInteger);
    }

    protected i(int[] iArr) {
        this.f80929g = iArr;
    }
}
