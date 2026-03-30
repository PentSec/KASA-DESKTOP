package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class t0 extends h.c {
    public t0(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        s0 s0Var = (s0) this.f77397c;
        if (s0Var.i()) {
            return dVarI.u();
        }
        s0 s0Var2 = (s0) this.f77396b;
        s0 s0Var3 = (s0) this.f77398d[0];
        int[] iArrL = pj0.m.l(17);
        int[] iArrL2 = pj0.m.l(17);
        int[] iArrL3 = pj0.m.l(17);
        r0.j(s0Var.f81013g, iArrL3);
        int[] iArrL4 = pj0.m.l(17);
        r0.j(iArrL3, iArrL4);
        boolean zH = s0Var3.h();
        int[] iArr = s0Var3.f81013g;
        if (!zH) {
            r0.j(iArr, iArrL2);
            iArr = iArrL2;
        }
        r0.l(s0Var2.f81013g, iArr, iArrL);
        r0.a(s0Var2.f81013g, iArr, iArrL2);
        r0.f(iArrL2, iArrL, iArrL2);
        pj0.m.c(17, iArrL2, iArrL2, iArrL2);
        r0.i(iArrL2);
        r0.f(iArrL3, s0Var2.f81013g, iArrL3);
        pj0.m.I(17, iArrL3, 2, 0);
        r0.i(iArrL3);
        pj0.m.J(17, iArrL4, 3, 0, iArrL);
        r0.i(iArrL);
        s0 s0Var4 = new s0(iArrL4);
        r0.j(iArrL2, s0Var4.f81013g);
        int[] iArr2 = s0Var4.f81013g;
        r0.l(iArr2, iArrL3, iArr2);
        int[] iArr3 = s0Var4.f81013g;
        r0.l(iArr3, iArrL3, iArr3);
        s0 s0Var5 = new s0(iArrL3);
        r0.l(iArrL3, s0Var4.f81013g, s0Var5.f81013g);
        int[] iArr4 = s0Var5.f81013g;
        r0.f(iArr4, iArrL2, iArr4);
        int[] iArr5 = s0Var5.f81013g;
        r0.l(iArr5, iArrL, iArr5);
        s0 s0Var6 = new s0(iArrL2);
        r0.m(s0Var.f81013g, s0Var6.f81013g);
        if (!zH) {
            int[] iArr6 = s0Var6.f81013g;
            r0.f(iArr6, s0Var3.f81013g, iArr6);
        }
        return new t0(dVarI, s0Var4, s0Var5, new hj0.e[]{s0Var6}, this.f77399e);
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
        s0 s0Var = (s0) this.f77396b;
        s0 s0Var2 = (s0) this.f77397c;
        s0 s0Var3 = (s0) hVar.q();
        s0 s0Var4 = (s0) hVar.r();
        s0 s0Var5 = (s0) this.f77398d[0];
        s0 s0Var6 = (s0) hVar.s(0);
        int[] iArrL = pj0.m.l(17);
        int[] iArrL2 = pj0.m.l(17);
        int[] iArrL3 = pj0.m.l(17);
        int[] iArrL4 = pj0.m.l(17);
        boolean zH = s0Var5.h();
        if (zH) {
            iArr = s0Var3.f81013g;
            iArr2 = s0Var4.f81013g;
        } else {
            r0.j(s0Var5.f81013g, iArrL3);
            r0.f(iArrL3, s0Var3.f81013g, iArrL2);
            r0.f(iArrL3, s0Var5.f81013g, iArrL3);
            r0.f(iArrL3, s0Var4.f81013g, iArrL3);
            iArr = iArrL2;
            iArr2 = iArrL3;
        }
        boolean zH2 = s0Var6.h();
        if (zH2) {
            iArr3 = s0Var.f81013g;
            iArr4 = s0Var2.f81013g;
        } else {
            r0.j(s0Var6.f81013g, iArrL4);
            r0.f(iArrL4, s0Var.f81013g, iArrL);
            r0.f(iArrL4, s0Var6.f81013g, iArrL4);
            r0.f(iArrL4, s0Var2.f81013g, iArrL4);
            iArr3 = iArrL;
            iArr4 = iArrL4;
        }
        int[] iArrL5 = pj0.m.l(17);
        r0.l(iArr3, iArr, iArrL5);
        r0.l(iArr4, iArr2, iArrL2);
        if (pj0.m.y(17, iArrL5)) {
            return pj0.m.y(17, iArrL2) ? J() : dVarI.u();
        }
        r0.j(iArrL5, iArrL3);
        int[] iArrL6 = pj0.m.l(17);
        r0.f(iArrL3, iArrL5, iArrL6);
        r0.f(iArrL3, iArr3, iArrL3);
        r0.f(iArr4, iArrL6, iArrL);
        s0 s0Var7 = new s0(iArrL4);
        r0.j(iArrL2, s0Var7.f81013g);
        int[] iArr5 = s0Var7.f81013g;
        r0.a(iArr5, iArrL6, iArr5);
        int[] iArr6 = s0Var7.f81013g;
        r0.l(iArr6, iArrL3, iArr6);
        int[] iArr7 = s0Var7.f81013g;
        r0.l(iArr7, iArrL3, iArr7);
        s0 s0Var8 = new s0(iArrL6);
        r0.l(iArrL3, s0Var7.f81013g, s0Var8.f81013g);
        r0.f(s0Var8.f81013g, iArrL2, iArrL2);
        r0.l(iArrL2, iArrL, s0Var8.f81013g);
        s0 s0Var9 = new s0(iArrL5);
        if (!zH) {
            int[] iArr8 = s0Var9.f81013g;
            r0.f(iArr8, s0Var5.f81013g, iArr8);
        }
        if (!zH2) {
            int[] iArr9 = s0Var9.f81013g;
            r0.f(iArr9, s0Var6.f81013g, iArr9);
        }
        return new t0(dVarI, s0Var7, s0Var8, new hj0.e[]{s0Var9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new t0(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new t0(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public t0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    t0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
