package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class v extends h.c {
    public v(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        u uVar = (u) this.f77397c;
        if (uVar.i()) {
            return dVarI.u();
        }
        u uVar2 = (u) this.f77396b;
        u uVar3 = (u) this.f77398d[0];
        int[] iArrG = pj0.e.g();
        int[] iArrG2 = pj0.e.g();
        int[] iArrG3 = pj0.e.g();
        t.j(uVar.f81026g, iArrG3);
        int[] iArrG4 = pj0.e.g();
        t.j(iArrG3, iArrG4);
        boolean zH = uVar3.h();
        int[] iArr = uVar3.f81026g;
        if (!zH) {
            t.j(iArr, iArrG2);
            iArr = iArrG2;
        }
        t.m(uVar2.f81026g, iArr, iArrG);
        t.a(uVar2.f81026g, iArr, iArrG2);
        t.e(iArrG2, iArrG, iArrG2);
        t.i(pj0.e.b(iArrG2, iArrG2, iArrG2), iArrG2);
        t.e(iArrG3, uVar2.f81026g, iArrG3);
        t.i(pj0.m.I(6, iArrG3, 2, 0), iArrG3);
        t.i(pj0.m.J(6, iArrG4, 3, 0, iArrG), iArrG);
        u uVar4 = new u(iArrG4);
        t.j(iArrG2, uVar4.f81026g);
        int[] iArr2 = uVar4.f81026g;
        t.m(iArr2, iArrG3, iArr2);
        int[] iArr3 = uVar4.f81026g;
        t.m(iArr3, iArrG3, iArr3);
        u uVar5 = new u(iArrG3);
        t.m(iArrG3, uVar4.f81026g, uVar5.f81026g);
        int[] iArr4 = uVar5.f81026g;
        t.e(iArr4, iArrG2, iArr4);
        int[] iArr5 = uVar5.f81026g;
        t.m(iArr5, iArrG, iArr5);
        u uVar6 = new u(iArrG2);
        t.n(uVar.f81026g, uVar6.f81026g);
        if (!zH) {
            int[] iArr6 = uVar6.f81026g;
            t.e(iArr6, uVar3.f81026g, iArr6);
        }
        return new v(dVarI, uVar4, uVar5, new hj0.e[]{uVar6}, this.f77399e);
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
        u uVar = (u) this.f77396b;
        u uVar2 = (u) this.f77397c;
        u uVar3 = (u) hVar.q();
        u uVar4 = (u) hVar.r();
        u uVar5 = (u) this.f77398d[0];
        u uVar6 = (u) hVar.s(0);
        int[] iArrI = pj0.e.i();
        int[] iArrG = pj0.e.g();
        int[] iArrG2 = pj0.e.g();
        int[] iArrG3 = pj0.e.g();
        boolean zH = uVar5.h();
        if (zH) {
            iArr = uVar3.f81026g;
            iArr2 = uVar4.f81026g;
        } else {
            t.j(uVar5.f81026g, iArrG2);
            t.e(iArrG2, uVar3.f81026g, iArrG);
            t.e(iArrG2, uVar5.f81026g, iArrG2);
            t.e(iArrG2, uVar4.f81026g, iArrG2);
            iArr = iArrG;
            iArr2 = iArrG2;
        }
        boolean zH2 = uVar6.h();
        if (zH2) {
            iArr3 = uVar.f81026g;
            iArr4 = uVar2.f81026g;
        } else {
            t.j(uVar6.f81026g, iArrG3);
            t.e(iArrG3, uVar.f81026g, iArrI);
            t.e(iArrG3, uVar6.f81026g, iArrG3);
            t.e(iArrG3, uVar2.f81026g, iArrG3);
            iArr3 = iArrI;
            iArr4 = iArrG3;
        }
        int[] iArrG4 = pj0.e.g();
        t.m(iArr3, iArr, iArrG4);
        t.m(iArr4, iArr2, iArrG);
        if (pj0.e.u(iArrG4)) {
            return pj0.e.u(iArrG) ? J() : dVarI.u();
        }
        t.j(iArrG4, iArrG2);
        int[] iArrG5 = pj0.e.g();
        t.e(iArrG2, iArrG4, iArrG5);
        t.e(iArrG2, iArr3, iArrG2);
        t.g(iArrG5, iArrG5);
        pj0.e.x(iArr4, iArrG5, iArrI);
        t.i(pj0.e.b(iArrG2, iArrG2, iArrG5), iArrG5);
        u uVar7 = new u(iArrG3);
        t.j(iArrG, uVar7.f81026g);
        int[] iArr5 = uVar7.f81026g;
        t.m(iArr5, iArrG5, iArr5);
        u uVar8 = new u(iArrG5);
        t.m(iArrG2, uVar7.f81026g, uVar8.f81026g);
        t.f(uVar8.f81026g, iArrG, iArrI);
        t.h(iArrI, uVar8.f81026g);
        u uVar9 = new u(iArrG4);
        if (!zH) {
            int[] iArr6 = uVar9.f81026g;
            t.e(iArr6, uVar5.f81026g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = uVar9.f81026g;
            t.e(iArr7, uVar6.f81026g, iArr7);
        }
        return new v(dVarI, uVar7, uVar8, new hj0.e[]{uVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new v(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new v(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public v(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    v(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
