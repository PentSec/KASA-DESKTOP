package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class j extends h.c {
    public j(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        i iVar = (i) this.f77397c;
        if (iVar.i()) {
            return dVarI.u();
        }
        i iVar2 = (i) this.f77396b;
        i iVar3 = (i) this.f77398d[0];
        int[] iArrD = pj0.d.d();
        int[] iArrD2 = pj0.d.d();
        int[] iArrD3 = pj0.d.d();
        h.i(iVar.f80929g, iArrD3);
        int[] iArrD4 = pj0.d.d();
        h.i(iArrD3, iArrD4);
        boolean zH = iVar3.h();
        int[] iArr = iVar3.f80929g;
        if (!zH) {
            h.i(iArr, iArrD2);
            iArr = iArrD2;
        }
        h.k(iVar2.f80929g, iArr, iArrD);
        h.a(iVar2.f80929g, iArr, iArrD2);
        h.d(iArrD2, iArrD, iArrD2);
        h.h(pj0.d.b(iArrD2, iArrD2, iArrD2), iArrD2);
        h.d(iArrD3, iVar2.f80929g, iArrD3);
        h.h(pj0.m.I(5, iArrD3, 2, 0), iArrD3);
        h.h(pj0.m.J(5, iArrD4, 3, 0, iArrD), iArrD);
        i iVar4 = new i(iArrD4);
        h.i(iArrD2, iVar4.f80929g);
        int[] iArr2 = iVar4.f80929g;
        h.k(iArr2, iArrD3, iArr2);
        int[] iArr3 = iVar4.f80929g;
        h.k(iArr3, iArrD3, iArr3);
        i iVar5 = new i(iArrD3);
        h.k(iArrD3, iVar4.f80929g, iVar5.f80929g);
        int[] iArr4 = iVar5.f80929g;
        h.d(iArr4, iArrD2, iArr4);
        int[] iArr5 = iVar5.f80929g;
        h.k(iArr5, iArrD, iArr5);
        i iVar6 = new i(iArrD2);
        h.l(iVar.f80929g, iVar6.f80929g);
        if (!zH) {
            int[] iArr6 = iVar6.f80929g;
            h.d(iArr6, iVar3.f80929g, iArr6);
        }
        return new j(dVarI, iVar4, iVar5, new hj0.e[]{iVar6}, this.f77399e);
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
        i iVar = (i) this.f77396b;
        i iVar2 = (i) this.f77397c;
        i iVar3 = (i) hVar.q();
        i iVar4 = (i) hVar.r();
        i iVar5 = (i) this.f77398d[0];
        i iVar6 = (i) hVar.s(0);
        int[] iArrE = pj0.d.e();
        int[] iArrD = pj0.d.d();
        int[] iArrD2 = pj0.d.d();
        int[] iArrD3 = pj0.d.d();
        boolean zH = iVar5.h();
        if (zH) {
            iArr = iVar3.f80929g;
            iArr2 = iVar4.f80929g;
        } else {
            h.i(iVar5.f80929g, iArrD2);
            h.d(iArrD2, iVar3.f80929g, iArrD);
            h.d(iArrD2, iVar5.f80929g, iArrD2);
            h.d(iArrD2, iVar4.f80929g, iArrD2);
            iArr = iArrD;
            iArr2 = iArrD2;
        }
        boolean zH2 = iVar6.h();
        if (zH2) {
            iArr3 = iVar.f80929g;
            iArr4 = iVar2.f80929g;
        } else {
            h.i(iVar6.f80929g, iArrD3);
            h.d(iArrD3, iVar.f80929g, iArrE);
            h.d(iArrD3, iVar6.f80929g, iArrD3);
            h.d(iArrD3, iVar2.f80929g, iArrD3);
            iArr3 = iArrE;
            iArr4 = iArrD3;
        }
        int[] iArrD4 = pj0.d.d();
        h.k(iArr3, iArr, iArrD4);
        h.k(iArr4, iArr2, iArrD);
        if (pj0.d.k(iArrD4)) {
            return pj0.d.k(iArrD) ? J() : dVarI.u();
        }
        h.i(iArrD4, iArrD2);
        int[] iArrD5 = pj0.d.d();
        h.d(iArrD2, iArrD4, iArrD5);
        h.d(iArrD2, iArr3, iArrD2);
        h.f(iArrD5, iArrD5);
        pj0.d.l(iArr4, iArrD5, iArrE);
        h.h(pj0.d.b(iArrD2, iArrD2, iArrD5), iArrD5);
        i iVar7 = new i(iArrD3);
        h.i(iArrD, iVar7.f80929g);
        int[] iArr5 = iVar7.f80929g;
        h.k(iArr5, iArrD5, iArr5);
        i iVar8 = new i(iArrD5);
        h.k(iArrD2, iVar7.f80929g, iVar8.f80929g);
        h.e(iVar8.f80929g, iArrD, iArrE);
        h.g(iArrE, iVar8.f80929g);
        i iVar9 = new i(iArrD4);
        if (!zH) {
            int[] iArr6 = iVar9.f80929g;
            h.d(iArr6, iVar5.f80929g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = iVar9.f80929g;
            h.d(iArr7, iVar6.f80929g, iArr7);
        }
        return new j(dVarI, iVar7, iVar8, new hj0.e[]{iVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new j(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new j(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public j(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    j(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
