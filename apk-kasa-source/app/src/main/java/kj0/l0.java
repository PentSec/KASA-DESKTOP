package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class l0 extends h.c {
    public l0(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // hj0.h
    public hj0.h H() {
        return (u() || this.f77397c.i()) ? this : J().a(this);
    }

    @Override // hj0.h
    public hj0.h J() {
        if (u()) {
            return this;
        }
        hj0.d dVarI = i();
        k0 k0Var = (k0) this.f77397c;
        if (k0Var.i()) {
            return dVarI.u();
        }
        k0 k0Var2 = (k0) this.f77396b;
        k0 k0Var3 = (k0) this.f77398d[0];
        int[] iArrH = pj0.g.h();
        int[] iArrH2 = pj0.g.h();
        int[] iArrH3 = pj0.g.h();
        j0.j(k0Var.f80951g, iArrH3);
        int[] iArrH4 = pj0.g.h();
        j0.j(iArrH3, iArrH4);
        boolean zH = k0Var3.h();
        int[] iArr = k0Var3.f80951g;
        if (!zH) {
            j0.j(iArr, iArrH2);
            iArr = iArrH2;
        }
        j0.m(k0Var2.f80951g, iArr, iArrH);
        j0.a(k0Var2.f80951g, iArr, iArrH2);
        j0.e(iArrH2, iArrH, iArrH2);
        j0.i(pj0.g.b(iArrH2, iArrH2, iArrH2), iArrH2);
        j0.e(iArrH3, k0Var2.f80951g, iArrH3);
        j0.i(pj0.m.I(8, iArrH3, 2, 0), iArrH3);
        j0.i(pj0.m.J(8, iArrH4, 3, 0, iArrH), iArrH);
        k0 k0Var4 = new k0(iArrH4);
        j0.j(iArrH2, k0Var4.f80951g);
        int[] iArr2 = k0Var4.f80951g;
        j0.m(iArr2, iArrH3, iArr2);
        int[] iArr3 = k0Var4.f80951g;
        j0.m(iArr3, iArrH3, iArr3);
        k0 k0Var5 = new k0(iArrH3);
        j0.m(iArrH3, k0Var4.f80951g, k0Var5.f80951g);
        int[] iArr4 = k0Var5.f80951g;
        j0.e(iArr4, iArrH2, iArr4);
        int[] iArr5 = k0Var5.f80951g;
        j0.m(iArr5, iArrH, iArr5);
        k0 k0Var6 = new k0(iArrH2);
        j0.n(k0Var.f80951g, k0Var6.f80951g);
        if (!zH) {
            int[] iArr6 = k0Var6.f80951g;
            j0.e(iArr6, k0Var3.f80951g, iArr6);
        }
        return new l0(dVarI, k0Var4, k0Var5, new hj0.e[]{k0Var6}, this.f77399e);
    }

    @Override // hj0.h
    public hj0.h K(hj0.h hVar) {
        return this == hVar ? H() : u() ? hVar : hVar.u() ? J() : this.f77397c.i() ? hVar : J().a(hVar);
    }

    @Override // hj0.h
    public hj0.h a(hj0.h hVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (u()) {
            return hVar;
        }
        if (hVar.u()) {
            return this;
        }
        if (this == hVar) {
            return J();
        }
        hj0.d dVarI = i();
        k0 k0Var = (k0) this.f77396b;
        k0 k0Var2 = (k0) this.f77397c;
        k0 k0Var3 = (k0) hVar.q();
        k0 k0Var4 = (k0) hVar.r();
        k0 k0Var5 = (k0) this.f77398d[0];
        k0 k0Var6 = (k0) hVar.s(0);
        int[] iArrJ = pj0.g.j();
        int[] iArrH = pj0.g.h();
        int[] iArrH2 = pj0.g.h();
        int[] iArrH3 = pj0.g.h();
        boolean zH = k0Var5.h();
        if (zH) {
            iArr = k0Var3.f80951g;
            iArr2 = k0Var4.f80951g;
        } else {
            j0.j(k0Var5.f80951g, iArrH2);
            j0.e(iArrH2, k0Var3.f80951g, iArrH);
            j0.e(iArrH2, k0Var5.f80951g, iArrH2);
            j0.e(iArrH2, k0Var4.f80951g, iArrH2);
            iArr = iArrH;
            iArr2 = iArrH2;
        }
        boolean zH2 = k0Var6.h();
        if (zH2) {
            iArr3 = k0Var.f80951g;
            iArr4 = k0Var2.f80951g;
        } else {
            j0.j(k0Var6.f80951g, iArrH3);
            j0.e(iArrH3, k0Var.f80951g, iArrJ);
            j0.e(iArrH3, k0Var6.f80951g, iArrH3);
            j0.e(iArrH3, k0Var2.f80951g, iArrH3);
            iArr3 = iArrJ;
            iArr4 = iArrH3;
        }
        int[] iArrH4 = pj0.g.h();
        j0.m(iArr3, iArr, iArrH4);
        j0.m(iArr4, iArr2, iArrH);
        if (pj0.g.v(iArrH4)) {
            return pj0.g.v(iArrH) ? J() : dVarI.u();
        }
        j0.j(iArrH4, iArrH2);
        int[] iArrH5 = pj0.g.h();
        j0.e(iArrH2, iArrH4, iArrH5);
        j0.e(iArrH2, iArr3, iArrH2);
        j0.g(iArrH5, iArrH5);
        pj0.g.y(iArr4, iArrH5, iArrJ);
        j0.i(pj0.g.b(iArrH2, iArrH2, iArrH5), iArrH5);
        k0 k0Var7 = new k0(iArrH3);
        j0.j(iArrH, k0Var7.f80951g);
        int[] iArr5 = k0Var7.f80951g;
        j0.m(iArr5, iArrH5, iArr5);
        k0 k0Var8 = new k0(iArrH5);
        j0.m(iArrH2, k0Var7.f80951g, k0Var8.f80951g);
        j0.f(k0Var8.f80951g, iArrH, iArrJ);
        j0.h(iArrJ, k0Var8.f80951g);
        k0 k0Var9 = new k0(iArrH4);
        if (!zH) {
            int[] iArr6 = k0Var9.f80951g;
            j0.e(iArr6, k0Var5.f80951g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = k0Var9.f80951g;
            j0.e(iArr7, k0Var6.f80951g, iArr7);
        }
        return new l0(dVarI, k0Var7, k0Var8, new hj0.e[]{k0Var9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new l0(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new l0(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public l0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    l0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
