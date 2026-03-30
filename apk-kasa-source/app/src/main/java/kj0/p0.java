package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class p0 extends h.c {
    public p0(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        o0 o0Var = (o0) this.f77397c;
        if (o0Var.i()) {
            return dVarI.u();
        }
        o0 o0Var2 = (o0) this.f77396b;
        o0 o0Var3 = (o0) this.f77398d[0];
        int[] iArrL = pj0.m.l(12);
        int[] iArrL2 = pj0.m.l(12);
        int[] iArrL3 = pj0.m.l(12);
        n0.j(o0Var.f80984g, iArrL3);
        int[] iArrL4 = pj0.m.l(12);
        n0.j(iArrL3, iArrL4);
        boolean zH = o0Var3.h();
        int[] iArr = o0Var3.f80984g;
        if (!zH) {
            n0.j(iArr, iArrL2);
            iArr = iArrL2;
        }
        n0.m(o0Var2.f80984g, iArr, iArrL);
        n0.a(o0Var2.f80984g, iArr, iArrL2);
        n0.f(iArrL2, iArrL, iArrL2);
        n0.i(pj0.m.c(12, iArrL2, iArrL2, iArrL2), iArrL2);
        n0.f(iArrL3, o0Var2.f80984g, iArrL3);
        n0.i(pj0.m.I(12, iArrL3, 2, 0), iArrL3);
        n0.i(pj0.m.J(12, iArrL4, 3, 0, iArrL), iArrL);
        o0 o0Var4 = new o0(iArrL4);
        n0.j(iArrL2, o0Var4.f80984g);
        int[] iArr2 = o0Var4.f80984g;
        n0.m(iArr2, iArrL3, iArr2);
        int[] iArr3 = o0Var4.f80984g;
        n0.m(iArr3, iArrL3, iArr3);
        o0 o0Var5 = new o0(iArrL3);
        n0.m(iArrL3, o0Var4.f80984g, o0Var5.f80984g);
        int[] iArr4 = o0Var5.f80984g;
        n0.f(iArr4, iArrL2, iArr4);
        int[] iArr5 = o0Var5.f80984g;
        n0.m(iArr5, iArrL, iArr5);
        o0 o0Var6 = new o0(iArrL2);
        n0.n(o0Var.f80984g, o0Var6.f80984g);
        if (!zH) {
            int[] iArr6 = o0Var6.f80984g;
            n0.f(iArr6, o0Var3.f80984g, iArr6);
        }
        return new p0(dVarI, o0Var4, o0Var5, new hj0.e[]{o0Var6}, this.f77399e);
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
        o0 o0Var = (o0) this.f77396b;
        o0 o0Var2 = (o0) this.f77397c;
        o0 o0Var3 = (o0) hVar.q();
        o0 o0Var4 = (o0) hVar.r();
        o0 o0Var5 = (o0) this.f77398d[0];
        o0 o0Var6 = (o0) hVar.s(0);
        int[] iArrL = pj0.m.l(24);
        int[] iArrL2 = pj0.m.l(24);
        int[] iArrL3 = pj0.m.l(12);
        int[] iArrL4 = pj0.m.l(12);
        boolean zH = o0Var5.h();
        if (zH) {
            iArr = o0Var3.f80984g;
            iArr2 = o0Var4.f80984g;
        } else {
            n0.j(o0Var5.f80984g, iArrL3);
            n0.f(iArrL3, o0Var3.f80984g, iArrL2);
            n0.f(iArrL3, o0Var5.f80984g, iArrL3);
            n0.f(iArrL3, o0Var4.f80984g, iArrL3);
            iArr = iArrL2;
            iArr2 = iArrL3;
        }
        boolean zH2 = o0Var6.h();
        if (zH2) {
            iArr3 = o0Var.f80984g;
            iArr4 = o0Var2.f80984g;
        } else {
            n0.j(o0Var6.f80984g, iArrL4);
            n0.f(iArrL4, o0Var.f80984g, iArrL);
            n0.f(iArrL4, o0Var6.f80984g, iArrL4);
            n0.f(iArrL4, o0Var2.f80984g, iArrL4);
            iArr3 = iArrL;
            iArr4 = iArrL4;
        }
        int[] iArrL5 = pj0.m.l(12);
        n0.m(iArr3, iArr, iArrL5);
        int[] iArrL6 = pj0.m.l(12);
        n0.m(iArr4, iArr2, iArrL6);
        if (pj0.m.y(12, iArrL5)) {
            return pj0.m.y(12, iArrL6) ? J() : dVarI.u();
        }
        n0.j(iArrL5, iArrL3);
        int[] iArrL7 = pj0.m.l(12);
        n0.f(iArrL3, iArrL5, iArrL7);
        n0.f(iArrL3, iArr3, iArrL3);
        n0.g(iArrL7, iArrL7);
        pj0.i.a(iArr4, iArrL7, iArrL);
        n0.i(pj0.m.c(12, iArrL3, iArrL3, iArrL7), iArrL7);
        o0 o0Var7 = new o0(iArrL4);
        n0.j(iArrL6, o0Var7.f80984g);
        int[] iArr5 = o0Var7.f80984g;
        n0.m(iArr5, iArrL7, iArr5);
        o0 o0Var8 = new o0(iArrL7);
        n0.m(iArrL3, o0Var7.f80984g, o0Var8.f80984g);
        pj0.i.a(o0Var8.f80984g, iArrL6, iArrL2);
        n0.b(iArrL, iArrL2, iArrL);
        n0.h(iArrL, o0Var8.f80984g);
        o0 o0Var9 = new o0(iArrL5);
        if (!zH) {
            int[] iArr6 = o0Var9.f80984g;
            n0.f(iArr6, o0Var5.f80984g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = o0Var9.f80984g;
            n0.f(iArr7, o0Var6.f80984g, iArr7);
        }
        return new p0(dVarI, o0Var7, o0Var8, new hj0.e[]{o0Var9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new p0(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new p0(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public p0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    p0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
