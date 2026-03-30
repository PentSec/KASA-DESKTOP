package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class c extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f80881h = a.f80862j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f80882g;

    public c() {
        this.f80882g = pj0.c.e();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrE = pj0.c.e();
        b.a(this.f80882g, ((c) eVar).f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrE = pj0.c.e();
        b.b(this.f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrE = pj0.c.e();
        pj0.b.d(b.f80873a, ((c) eVar).f80882g, iArrE);
        b.e(iArrE, this.f80882g, iArrE);
        return new c(iArrE);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return pj0.c.i(this.f80882g, ((c) obj).f80882g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f80881h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrE = pj0.c.e();
        pj0.b.d(b.f80873a, this.f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.c.o(this.f80882g);
    }

    public int hashCode() {
        return f80881h.hashCode() ^ org.bouncycastle.util.a.z(this.f80882g, 0, 4);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.c.q(this.f80882g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrE = pj0.c.e();
        b.e(this.f80882g, ((c) eVar).f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrE = pj0.c.e();
        b.g(this.f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f80882g;
        if (pj0.c.q(iArr) || pj0.c.o(iArr)) {
            return this;
        }
        int[] iArrE = pj0.c.e();
        b.j(iArr, iArrE);
        b.e(iArrE, iArr, iArrE);
        int[] iArrE2 = pj0.c.e();
        b.k(iArrE, 2, iArrE2);
        b.e(iArrE2, iArrE, iArrE2);
        int[] iArrE3 = pj0.c.e();
        b.k(iArrE2, 4, iArrE3);
        b.e(iArrE3, iArrE2, iArrE3);
        b.k(iArrE3, 2, iArrE2);
        b.e(iArrE2, iArrE, iArrE2);
        b.k(iArrE2, 10, iArrE);
        b.e(iArrE, iArrE2, iArrE);
        b.k(iArrE, 10, iArrE3);
        b.e(iArrE3, iArrE2, iArrE3);
        b.j(iArrE3, iArrE2);
        b.e(iArrE2, iArr, iArrE2);
        b.k(iArrE2, 95, iArrE2);
        b.j(iArrE2, iArrE3);
        if (pj0.c.i(iArr, iArrE3)) {
            return new c(iArrE2);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrE = pj0.c.e();
        b.j(this.f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrE = pj0.c.e();
        b.m(this.f80882g, ((c) eVar).f80882g, iArrE);
        return new c(iArrE);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.c.m(this.f80882g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.c.x(this.f80882g);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f80881h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f80882g = b.d(bigInteger);
    }

    protected c(int[] iArr) {
        this.f80882g = iArr;
    }
}
