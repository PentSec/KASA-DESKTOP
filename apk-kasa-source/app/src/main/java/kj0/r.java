package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class r extends h.c {
    public r(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        q qVar = (q) this.f77397c;
        if (qVar.i()) {
            return dVarI.u();
        }
        q qVar2 = (q) this.f77396b;
        q qVar3 = (q) this.f77398d[0];
        int[] iArrG = pj0.e.g();
        p.i(qVar.f80994g, iArrG);
        int[] iArrG2 = pj0.e.g();
        p.i(iArrG, iArrG2);
        int[] iArrG3 = pj0.e.g();
        p.i(qVar2.f80994g, iArrG3);
        p.h(pj0.e.b(iArrG3, iArrG3, iArrG3), iArrG3);
        p.d(iArrG, qVar2.f80994g, iArrG);
        p.h(pj0.m.I(6, iArrG, 2, 0), iArrG);
        int[] iArrG4 = pj0.e.g();
        p.h(pj0.m.J(6, iArrG2, 3, 0, iArrG4), iArrG4);
        q qVar4 = new q(iArrG2);
        p.i(iArrG3, qVar4.f80994g);
        int[] iArr = qVar4.f80994g;
        p.k(iArr, iArrG, iArr);
        int[] iArr2 = qVar4.f80994g;
        p.k(iArr2, iArrG, iArr2);
        q qVar5 = new q(iArrG);
        p.k(iArrG, qVar4.f80994g, qVar5.f80994g);
        int[] iArr3 = qVar5.f80994g;
        p.d(iArr3, iArrG3, iArr3);
        int[] iArr4 = qVar5.f80994g;
        p.k(iArr4, iArrG4, iArr4);
        q qVar6 = new q(iArrG3);
        p.l(qVar.f80994g, qVar6.f80994g);
        if (!qVar3.h()) {
            int[] iArr5 = qVar6.f80994g;
            p.d(iArr5, qVar3.f80994g, iArr5);
        }
        return new r(dVarI, qVar4, qVar5, new hj0.e[]{qVar6}, this.f77399e);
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
        q qVar = (q) this.f77396b;
        q qVar2 = (q) this.f77397c;
        q qVar3 = (q) hVar.q();
        q qVar4 = (q) hVar.r();
        q qVar5 = (q) this.f77398d[0];
        q qVar6 = (q) hVar.s(0);
        int[] iArrI = pj0.e.i();
        int[] iArrG = pj0.e.g();
        int[] iArrG2 = pj0.e.g();
        int[] iArrG3 = pj0.e.g();
        boolean zH = qVar5.h();
        if (zH) {
            iArr = qVar3.f80994g;
            iArr2 = qVar4.f80994g;
        } else {
            p.i(qVar5.f80994g, iArrG2);
            p.d(iArrG2, qVar3.f80994g, iArrG);
            p.d(iArrG2, qVar5.f80994g, iArrG2);
            p.d(iArrG2, qVar4.f80994g, iArrG2);
            iArr = iArrG;
            iArr2 = iArrG2;
        }
        boolean zH2 = qVar6.h();
        if (zH2) {
            iArr3 = qVar.f80994g;
            iArr4 = qVar2.f80994g;
        } else {
            p.i(qVar6.f80994g, iArrG3);
            p.d(iArrG3, qVar.f80994g, iArrI);
            p.d(iArrG3, qVar6.f80994g, iArrG3);
            p.d(iArrG3, qVar2.f80994g, iArrG3);
            iArr3 = iArrI;
            iArr4 = iArrG3;
        }
        int[] iArrG4 = pj0.e.g();
        p.k(iArr3, iArr, iArrG4);
        p.k(iArr4, iArr2, iArrG);
        if (pj0.e.u(iArrG4)) {
            return pj0.e.u(iArrG) ? J() : dVarI.u();
        }
        p.i(iArrG4, iArrG2);
        int[] iArrG5 = pj0.e.g();
        p.d(iArrG2, iArrG4, iArrG5);
        p.d(iArrG2, iArr3, iArrG2);
        p.f(iArrG5, iArrG5);
        pj0.e.x(iArr4, iArrG5, iArrI);
        p.h(pj0.e.b(iArrG2, iArrG2, iArrG5), iArrG5);
        q qVar7 = new q(iArrG3);
        p.i(iArrG, qVar7.f80994g);
        int[] iArr5 = qVar7.f80994g;
        p.k(iArr5, iArrG5, iArr5);
        q qVar8 = new q(iArrG5);
        p.k(iArrG2, qVar7.f80994g, qVar8.f80994g);
        p.e(qVar8.f80994g, iArrG, iArrI);
        p.g(iArrI, qVar8.f80994g);
        q qVar9 = new q(iArrG4);
        if (!zH) {
            int[] iArr6 = qVar9.f80994g;
            p.d(iArr6, qVar5.f80994g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = qVar9.f80994g;
            p.d(iArr7, qVar6.f80994g, iArr7);
        }
        return new r(dVarI, qVar7, qVar8, new hj0.e[]{qVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new r(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new r(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public r(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    r(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
