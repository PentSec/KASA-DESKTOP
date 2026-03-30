package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class z extends h.c {
    public z(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        y yVar = (y) this.f77397c;
        if (yVar.i()) {
            return dVarI.u();
        }
        y yVar2 = (y) this.f77396b;
        y yVar3 = (y) this.f77398d[0];
        int[] iArrE = pj0.f.e();
        x.i(yVar.f81053g, iArrE);
        int[] iArrE2 = pj0.f.e();
        x.i(iArrE, iArrE2);
        int[] iArrE3 = pj0.f.e();
        x.i(yVar2.f81053g, iArrE3);
        x.h(pj0.f.b(iArrE3, iArrE3, iArrE3), iArrE3);
        x.d(iArrE, yVar2.f81053g, iArrE);
        x.h(pj0.m.I(7, iArrE, 2, 0), iArrE);
        int[] iArrE4 = pj0.f.e();
        x.h(pj0.m.J(7, iArrE2, 3, 0, iArrE4), iArrE4);
        y yVar4 = new y(iArrE2);
        x.i(iArrE3, yVar4.f81053g);
        int[] iArr = yVar4.f81053g;
        x.k(iArr, iArrE, iArr);
        int[] iArr2 = yVar4.f81053g;
        x.k(iArr2, iArrE, iArr2);
        y yVar5 = new y(iArrE);
        x.k(iArrE, yVar4.f81053g, yVar5.f81053g);
        int[] iArr3 = yVar5.f81053g;
        x.d(iArr3, iArrE3, iArr3);
        int[] iArr4 = yVar5.f81053g;
        x.k(iArr4, iArrE4, iArr4);
        y yVar6 = new y(iArrE3);
        x.l(yVar.f81053g, yVar6.f81053g);
        if (!yVar3.h()) {
            int[] iArr5 = yVar6.f81053g;
            x.d(iArr5, yVar3.f81053g, iArr5);
        }
        return new z(dVarI, yVar4, yVar5, new hj0.e[]{yVar6}, this.f77399e);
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
        y yVar = (y) this.f77396b;
        y yVar2 = (y) this.f77397c;
        y yVar3 = (y) hVar.q();
        y yVar4 = (y) hVar.r();
        y yVar5 = (y) this.f77398d[0];
        y yVar6 = (y) hVar.s(0);
        int[] iArrF = pj0.f.f();
        int[] iArrE = pj0.f.e();
        int[] iArrE2 = pj0.f.e();
        int[] iArrE3 = pj0.f.e();
        boolean zH = yVar5.h();
        if (zH) {
            iArr = yVar3.f81053g;
            iArr2 = yVar4.f81053g;
        } else {
            x.i(yVar5.f81053g, iArrE2);
            x.d(iArrE2, yVar3.f81053g, iArrE);
            x.d(iArrE2, yVar5.f81053g, iArrE2);
            x.d(iArrE2, yVar4.f81053g, iArrE2);
            iArr = iArrE;
            iArr2 = iArrE2;
        }
        boolean zH2 = yVar6.h();
        if (zH2) {
            iArr3 = yVar.f81053g;
            iArr4 = yVar2.f81053g;
        } else {
            x.i(yVar6.f81053g, iArrE3);
            x.d(iArrE3, yVar.f81053g, iArrF);
            x.d(iArrE3, yVar6.f81053g, iArrE3);
            x.d(iArrE3, yVar2.f81053g, iArrE3);
            iArr3 = iArrF;
            iArr4 = iArrE3;
        }
        int[] iArrE4 = pj0.f.e();
        x.k(iArr3, iArr, iArrE4);
        x.k(iArr4, iArr2, iArrE);
        if (pj0.f.l(iArrE4)) {
            return pj0.f.l(iArrE) ? J() : dVarI.u();
        }
        x.i(iArrE4, iArrE2);
        int[] iArrE5 = pj0.f.e();
        x.d(iArrE2, iArrE4, iArrE5);
        x.d(iArrE2, iArr3, iArrE2);
        x.f(iArrE5, iArrE5);
        pj0.f.m(iArr4, iArrE5, iArrF);
        x.h(pj0.f.b(iArrE2, iArrE2, iArrE5), iArrE5);
        y yVar7 = new y(iArrE3);
        x.i(iArrE, yVar7.f81053g);
        int[] iArr5 = yVar7.f81053g;
        x.k(iArr5, iArrE5, iArr5);
        y yVar8 = new y(iArrE5);
        x.k(iArrE2, yVar7.f81053g, yVar8.f81053g);
        x.e(yVar8.f81053g, iArrE, iArrF);
        x.g(iArrF, yVar8.f81053g);
        y yVar9 = new y(iArrE4);
        if (!zH) {
            int[] iArr6 = yVar9.f81053g;
            x.d(iArr6, yVar5.f81053g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = yVar9.f81053g;
            x.d(iArr7, yVar6.f81053g, iArr7);
        }
        return new z(dVarI, yVar7, yVar8, new hj0.e[]{yVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new z(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new z(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public z(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    z(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
