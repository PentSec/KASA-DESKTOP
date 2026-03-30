package kj0;

import hj0.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class y extends e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f81051h = w.f81035j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f81052i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f81053g;

    public y() {
        this.f81053g = pj0.f.e();
    }

    @Override // hj0.e
    public hj0.e a(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        x.a(this.f81053g, ((y) eVar).f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public hj0.e b() {
        int[] iArrE = pj0.f.e();
        x.b(this.f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public hj0.e d(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        pj0.b.d(x.f81048a, ((y) eVar).f81053g, iArrE);
        x.d(iArrE, this.f81053g, iArrE);
        return new y(iArrE);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            return pj0.f.g(this.f81053g, ((y) obj).f81053g);
        }
        return false;
    }

    @Override // hj0.e
    public int f() {
        return f81051h.bitLength();
    }

    @Override // hj0.e
    public hj0.e g() {
        int[] iArrE = pj0.f.e();
        pj0.b.d(x.f81048a, this.f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public boolean h() {
        return pj0.f.k(this.f81053g);
    }

    public int hashCode() {
        return f81051h.hashCode() ^ org.bouncycastle.util.a.z(this.f81053g, 0, 7);
    }

    @Override // hj0.e
    public boolean i() {
        return pj0.f.l(this.f81053g);
    }

    @Override // hj0.e
    public hj0.e j(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        x.d(this.f81053g, ((y) eVar).f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public hj0.e m() {
        int[] iArrE = pj0.f.e();
        x.f(this.f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public hj0.e n() {
        int[] iArr = this.f81053g;
        if (pj0.f.l(iArr) || pj0.f.k(iArr)) {
            return this;
        }
        int[] iArrE = pj0.f.e();
        x.i(iArr, iArrE);
        x.d(iArrE, iArr, iArrE);
        x.i(iArrE, iArrE);
        x.d(iArrE, iArr, iArrE);
        int[] iArrE2 = pj0.f.e();
        x.i(iArrE, iArrE2);
        x.d(iArrE2, iArr, iArrE2);
        int[] iArrE3 = pj0.f.e();
        x.j(iArrE2, 4, iArrE3);
        x.d(iArrE3, iArrE2, iArrE3);
        int[] iArrE4 = pj0.f.e();
        x.j(iArrE3, 3, iArrE4);
        x.d(iArrE4, iArrE, iArrE4);
        x.j(iArrE4, 8, iArrE4);
        x.d(iArrE4, iArrE3, iArrE4);
        x.j(iArrE4, 4, iArrE3);
        x.d(iArrE3, iArrE2, iArrE3);
        x.j(iArrE3, 19, iArrE2);
        x.d(iArrE2, iArrE4, iArrE2);
        int[] iArrE5 = pj0.f.e();
        x.j(iArrE2, 42, iArrE5);
        x.d(iArrE5, iArrE2, iArrE5);
        x.j(iArrE5, 23, iArrE2);
        x.d(iArrE2, iArrE3, iArrE2);
        x.j(iArrE2, 84, iArrE3);
        x.d(iArrE3, iArrE5, iArrE3);
        x.j(iArrE3, 20, iArrE3);
        x.d(iArrE3, iArrE4, iArrE3);
        x.j(iArrE3, 3, iArrE3);
        x.d(iArrE3, iArr, iArrE3);
        x.j(iArrE3, 2, iArrE3);
        x.d(iArrE3, iArr, iArrE3);
        x.j(iArrE3, 4, iArrE3);
        x.d(iArrE3, iArrE, iArrE3);
        x.i(iArrE3, iArrE3);
        x.i(iArrE3, iArrE5);
        if (pj0.f.g(iArr, iArrE5)) {
            return new y(iArrE3);
        }
        x.d(iArrE3, f81052i, iArrE3);
        x.i(iArrE3, iArrE5);
        if (pj0.f.g(iArr, iArrE5)) {
            return new y(iArrE3);
        }
        return null;
    }

    @Override // hj0.e
    public hj0.e o() {
        int[] iArrE = pj0.f.e();
        x.i(this.f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public hj0.e r(hj0.e eVar) {
        int[] iArrE = pj0.f.e();
        x.k(this.f81053g, ((y) eVar).f81053g, iArrE);
        return new y(iArrE);
    }

    @Override // hj0.e
    public boolean s() {
        return pj0.f.i(this.f81053g, 0) == 1;
    }

    @Override // hj0.e
    public BigInteger t() {
        return pj0.f.u(this.f81053g);
    }

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f81051h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f81053g = x.c(bigInteger);
    }

    protected y(int[] iArr) {
        this.f81053g = iArr;
    }
}
