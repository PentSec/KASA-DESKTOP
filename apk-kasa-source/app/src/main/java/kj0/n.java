package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class n extends h.c {
    public n(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        m mVar = (m) this.f77397c;
        if (mVar.i()) {
            return dVarI.u();
        }
        m mVar2 = (m) this.f77396b;
        m mVar3 = (m) this.f77398d[0];
        int[] iArrD = pj0.d.d();
        int[] iArrD2 = pj0.d.d();
        int[] iArrD3 = pj0.d.d();
        l.i(mVar.f80961g, iArrD3);
        int[] iArrD4 = pj0.d.d();
        l.i(iArrD3, iArrD4);
        boolean zH = mVar3.h();
        int[] iArr = mVar3.f80961g;
        if (!zH) {
            l.i(iArr, iArrD2);
            iArr = iArrD2;
        }
        l.k(mVar2.f80961g, iArr, iArrD);
        l.a(mVar2.f80961g, iArr, iArrD2);
        l.d(iArrD2, iArrD, iArrD2);
        l.h(pj0.d.b(iArrD2, iArrD2, iArrD2), iArrD2);
        l.d(iArrD3, mVar2.f80961g, iArrD3);
        l.h(pj0.m.I(5, iArrD3, 2, 0), iArrD3);
        l.h(pj0.m.J(5, iArrD4, 3, 0, iArrD), iArrD);
        m mVar4 = new m(iArrD4);
        l.i(iArrD2, mVar4.f80961g);
        int[] iArr2 = mVar4.f80961g;
        l.k(iArr2, iArrD3, iArr2);
        int[] iArr3 = mVar4.f80961g;
        l.k(iArr3, iArrD3, iArr3);
        m mVar5 = new m(iArrD3);
        l.k(iArrD3, mVar4.f80961g, mVar5.f80961g);
        int[] iArr4 = mVar5.f80961g;
        l.d(iArr4, iArrD2, iArr4);
        int[] iArr5 = mVar5.f80961g;
        l.k(iArr5, iArrD, iArr5);
        m mVar6 = new m(iArrD2);
        l.l(mVar.f80961g, mVar6.f80961g);
        if (!zH) {
            int[] iArr6 = mVar6.f80961g;
            l.d(iArr6, mVar3.f80961g, iArr6);
        }
        return new n(dVarI, mVar4, mVar5, new hj0.e[]{mVar6}, this.f77399e);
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
        m mVar = (m) this.f77396b;
        m mVar2 = (m) this.f77397c;
        m mVar3 = (m) hVar.q();
        m mVar4 = (m) hVar.r();
        m mVar5 = (m) this.f77398d[0];
        m mVar6 = (m) hVar.s(0);
        int[] iArrE = pj0.d.e();
        int[] iArrD = pj0.d.d();
        int[] iArrD2 = pj0.d.d();
        int[] iArrD3 = pj0.d.d();
        boolean zH = mVar5.h();
        if (zH) {
            iArr = mVar3.f80961g;
            iArr2 = mVar4.f80961g;
        } else {
            l.i(mVar5.f80961g, iArrD2);
            l.d(iArrD2, mVar3.f80961g, iArrD);
            l.d(iArrD2, mVar5.f80961g, iArrD2);
            l.d(iArrD2, mVar4.f80961g, iArrD2);
            iArr = iArrD;
            iArr2 = iArrD2;
        }
        boolean zH2 = mVar6.h();
        if (zH2) {
            iArr3 = mVar.f80961g;
            iArr4 = mVar2.f80961g;
        } else {
            l.i(mVar6.f80961g, iArrD3);
            l.d(iArrD3, mVar.f80961g, iArrE);
            l.d(iArrD3, mVar6.f80961g, iArrD3);
            l.d(iArrD3, mVar2.f80961g, iArrD3);
            iArr3 = iArrE;
            iArr4 = iArrD3;
        }
        int[] iArrD4 = pj0.d.d();
        l.k(iArr3, iArr, iArrD4);
        l.k(iArr4, iArr2, iArrD);
        if (pj0.d.k(iArrD4)) {
            return pj0.d.k(iArrD) ? J() : dVarI.u();
        }
        l.i(iArrD4, iArrD2);
        int[] iArrD5 = pj0.d.d();
        l.d(iArrD2, iArrD4, iArrD5);
        l.d(iArrD2, iArr3, iArrD2);
        l.f(iArrD5, iArrD5);
        pj0.d.l(iArr4, iArrD5, iArrE);
        l.h(pj0.d.b(iArrD2, iArrD2, iArrD5), iArrD5);
        m mVar7 = new m(iArrD3);
        l.i(iArrD, mVar7.f80961g);
        int[] iArr5 = mVar7.f80961g;
        l.k(iArr5, iArrD5, iArr5);
        m mVar8 = new m(iArrD5);
        l.k(iArrD2, mVar7.f80961g, mVar8.f80961g);
        l.e(mVar8.f80961g, iArrD, iArrE);
        l.g(iArrE, mVar8.f80961g);
        m mVar9 = new m(iArrD4);
        if (!zH) {
            int[] iArr6 = mVar9.f80961g;
            l.d(iArr6, mVar5.f80961g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = mVar9.f80961g;
            l.d(iArr7, mVar6.f80961g, iArr7);
        }
        return new n(dVarI, mVar7, mVar8, new hj0.e[]{mVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new n(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new n(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public n(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    n(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
