package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class h0 extends h.c {
    public h0(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        g0 g0Var = (g0) this.f77397c;
        if (g0Var.i()) {
            return dVarI.u();
        }
        g0 g0Var2 = (g0) this.f77396b;
        g0 g0Var3 = (g0) this.f77398d[0];
        int[] iArrH = pj0.g.h();
        f0.i(g0Var.f80918g, iArrH);
        int[] iArrH2 = pj0.g.h();
        f0.i(iArrH, iArrH2);
        int[] iArrH3 = pj0.g.h();
        f0.i(g0Var2.f80918g, iArrH3);
        f0.h(pj0.g.b(iArrH3, iArrH3, iArrH3), iArrH3);
        f0.d(iArrH, g0Var2.f80918g, iArrH);
        f0.h(pj0.m.I(8, iArrH, 2, 0), iArrH);
        int[] iArrH4 = pj0.g.h();
        f0.h(pj0.m.J(8, iArrH2, 3, 0, iArrH4), iArrH4);
        g0 g0Var4 = new g0(iArrH2);
        f0.i(iArrH3, g0Var4.f80918g);
        int[] iArr = g0Var4.f80918g;
        f0.k(iArr, iArrH, iArr);
        int[] iArr2 = g0Var4.f80918g;
        f0.k(iArr2, iArrH, iArr2);
        g0 g0Var5 = new g0(iArrH);
        f0.k(iArrH, g0Var4.f80918g, g0Var5.f80918g);
        int[] iArr3 = g0Var5.f80918g;
        f0.d(iArr3, iArrH3, iArr3);
        int[] iArr4 = g0Var5.f80918g;
        f0.k(iArr4, iArrH4, iArr4);
        g0 g0Var6 = new g0(iArrH3);
        f0.l(g0Var.f80918g, g0Var6.f80918g);
        if (!g0Var3.h()) {
            int[] iArr5 = g0Var6.f80918g;
            f0.d(iArr5, g0Var3.f80918g, iArr5);
        }
        return new h0(dVarI, g0Var4, g0Var5, new hj0.e[]{g0Var6}, this.f77399e);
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
        g0 g0Var = (g0) this.f77396b;
        g0 g0Var2 = (g0) this.f77397c;
        g0 g0Var3 = (g0) hVar.q();
        g0 g0Var4 = (g0) hVar.r();
        g0 g0Var5 = (g0) this.f77398d[0];
        g0 g0Var6 = (g0) hVar.s(0);
        int[] iArrJ = pj0.g.j();
        int[] iArrH = pj0.g.h();
        int[] iArrH2 = pj0.g.h();
        int[] iArrH3 = pj0.g.h();
        boolean zH = g0Var5.h();
        if (zH) {
            iArr = g0Var3.f80918g;
            iArr2 = g0Var4.f80918g;
        } else {
            f0.i(g0Var5.f80918g, iArrH2);
            f0.d(iArrH2, g0Var3.f80918g, iArrH);
            f0.d(iArrH2, g0Var5.f80918g, iArrH2);
            f0.d(iArrH2, g0Var4.f80918g, iArrH2);
            iArr = iArrH;
            iArr2 = iArrH2;
        }
        boolean zH2 = g0Var6.h();
        if (zH2) {
            iArr3 = g0Var.f80918g;
            iArr4 = g0Var2.f80918g;
        } else {
            f0.i(g0Var6.f80918g, iArrH3);
            f0.d(iArrH3, g0Var.f80918g, iArrJ);
            f0.d(iArrH3, g0Var6.f80918g, iArrH3);
            f0.d(iArrH3, g0Var2.f80918g, iArrH3);
            iArr3 = iArrJ;
            iArr4 = iArrH3;
        }
        int[] iArrH4 = pj0.g.h();
        f0.k(iArr3, iArr, iArrH4);
        f0.k(iArr4, iArr2, iArrH);
        if (pj0.g.v(iArrH4)) {
            return pj0.g.v(iArrH) ? J() : dVarI.u();
        }
        f0.i(iArrH4, iArrH2);
        int[] iArrH5 = pj0.g.h();
        f0.d(iArrH2, iArrH4, iArrH5);
        f0.d(iArrH2, iArr3, iArrH2);
        f0.f(iArrH5, iArrH5);
        pj0.g.y(iArr4, iArrH5, iArrJ);
        f0.h(pj0.g.b(iArrH2, iArrH2, iArrH5), iArrH5);
        g0 g0Var7 = new g0(iArrH3);
        f0.i(iArrH, g0Var7.f80918g);
        int[] iArr5 = g0Var7.f80918g;
        f0.k(iArr5, iArrH5, iArr5);
        g0 g0Var8 = new g0(iArrH5);
        f0.k(iArrH2, g0Var7.f80918g, g0Var8.f80918g);
        f0.e(g0Var8.f80918g, iArrH, iArrJ);
        f0.g(iArrJ, g0Var8.f80918g);
        g0 g0Var9 = new g0(iArrH4);
        if (!zH) {
            int[] iArr6 = g0Var9.f80918g;
            f0.d(iArr6, g0Var5.f80918g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = g0Var9.f80918g;
            f0.d(iArr7, g0Var6.f80918g, iArr7);
        }
        return new h0(dVarI, g0Var7, g0Var8, new hj0.e[]{g0Var9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new h0(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new h0(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public h0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    h0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
