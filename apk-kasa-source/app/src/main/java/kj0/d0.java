package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class d0 extends h.c {
    public d0(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        c0 c0Var = (c0) this.f77397c;
        if (c0Var.i()) {
            return dVarI.u();
        }
        c0 c0Var2 = (c0) this.f77396b;
        c0 c0Var3 = (c0) this.f77398d[0];
        int[] iArrE = pj0.f.e();
        int[] iArrE2 = pj0.f.e();
        int[] iArrE3 = pj0.f.e();
        b0.j(c0Var.f80884g, iArrE3);
        int[] iArrE4 = pj0.f.e();
        b0.j(iArrE3, iArrE4);
        boolean zH = c0Var3.h();
        int[] iArr = c0Var3.f80884g;
        if (!zH) {
            b0.j(iArr, iArrE2);
            iArr = iArrE2;
        }
        b0.m(c0Var2.f80884g, iArr, iArrE);
        b0.a(c0Var2.f80884g, iArr, iArrE2);
        b0.e(iArrE2, iArrE, iArrE2);
        b0.i(pj0.f.b(iArrE2, iArrE2, iArrE2), iArrE2);
        b0.e(iArrE3, c0Var2.f80884g, iArrE3);
        b0.i(pj0.m.I(7, iArrE3, 2, 0), iArrE3);
        b0.i(pj0.m.J(7, iArrE4, 3, 0, iArrE), iArrE);
        c0 c0Var4 = new c0(iArrE4);
        b0.j(iArrE2, c0Var4.f80884g);
        int[] iArr2 = c0Var4.f80884g;
        b0.m(iArr2, iArrE3, iArr2);
        int[] iArr3 = c0Var4.f80884g;
        b0.m(iArr3, iArrE3, iArr3);
        c0 c0Var5 = new c0(iArrE3);
        b0.m(iArrE3, c0Var4.f80884g, c0Var5.f80884g);
        int[] iArr4 = c0Var5.f80884g;
        b0.e(iArr4, iArrE2, iArr4);
        int[] iArr5 = c0Var5.f80884g;
        b0.m(iArr5, iArrE, iArr5);
        c0 c0Var6 = new c0(iArrE2);
        b0.n(c0Var.f80884g, c0Var6.f80884g);
        if (!zH) {
            int[] iArr6 = c0Var6.f80884g;
            b0.e(iArr6, c0Var3.f80884g, iArr6);
        }
        return new d0(dVarI, c0Var4, c0Var5, new hj0.e[]{c0Var6}, this.f77399e);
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
        c0 c0Var = (c0) this.f77396b;
        c0 c0Var2 = (c0) this.f77397c;
        c0 c0Var3 = (c0) hVar.q();
        c0 c0Var4 = (c0) hVar.r();
        c0 c0Var5 = (c0) this.f77398d[0];
        c0 c0Var6 = (c0) hVar.s(0);
        int[] iArrF = pj0.f.f();
        int[] iArrE = pj0.f.e();
        int[] iArrE2 = pj0.f.e();
        int[] iArrE3 = pj0.f.e();
        boolean zH = c0Var5.h();
        if (zH) {
            iArr = c0Var3.f80884g;
            iArr2 = c0Var4.f80884g;
        } else {
            b0.j(c0Var5.f80884g, iArrE2);
            b0.e(iArrE2, c0Var3.f80884g, iArrE);
            b0.e(iArrE2, c0Var5.f80884g, iArrE2);
            b0.e(iArrE2, c0Var4.f80884g, iArrE2);
            iArr = iArrE;
            iArr2 = iArrE2;
        }
        boolean zH2 = c0Var6.h();
        if (zH2) {
            iArr3 = c0Var.f80884g;
            iArr4 = c0Var2.f80884g;
        } else {
            b0.j(c0Var6.f80884g, iArrE3);
            b0.e(iArrE3, c0Var.f80884g, iArrF);
            b0.e(iArrE3, c0Var6.f80884g, iArrE3);
            b0.e(iArrE3, c0Var2.f80884g, iArrE3);
            iArr3 = iArrF;
            iArr4 = iArrE3;
        }
        int[] iArrE4 = pj0.f.e();
        b0.m(iArr3, iArr, iArrE4);
        b0.m(iArr4, iArr2, iArrE);
        if (pj0.f.l(iArrE4)) {
            return pj0.f.l(iArrE) ? J() : dVarI.u();
        }
        b0.j(iArrE4, iArrE2);
        int[] iArrE5 = pj0.f.e();
        b0.e(iArrE2, iArrE4, iArrE5);
        b0.e(iArrE2, iArr3, iArrE2);
        b0.g(iArrE5, iArrE5);
        pj0.f.m(iArr4, iArrE5, iArrF);
        b0.i(pj0.f.b(iArrE2, iArrE2, iArrE5), iArrE5);
        c0 c0Var7 = new c0(iArrE3);
        b0.j(iArrE, c0Var7.f80884g);
        int[] iArr5 = c0Var7.f80884g;
        b0.m(iArr5, iArrE5, iArr5);
        c0 c0Var8 = new c0(iArrE5);
        b0.m(iArrE2, c0Var7.f80884g, c0Var8.f80884g);
        b0.f(c0Var8.f80884g, iArrE, iArrF);
        b0.h(iArrF, c0Var8.f80884g);
        c0 c0Var9 = new c0(iArrE4);
        if (!zH) {
            int[] iArr6 = c0Var9.f80884g;
            b0.e(iArr6, c0Var5.f80884g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = c0Var9.f80884g;
            b0.e(iArr7, c0Var6.f80884g, iArr7);
        }
        return new d0(dVarI, c0Var7, c0Var8, new hj0.e[]{c0Var9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new d0(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new d0(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public d0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    d0(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
