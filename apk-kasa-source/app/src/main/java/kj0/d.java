package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class d extends h.c {
    public d(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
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
        c cVar = (c) this.f77397c;
        if (cVar.i()) {
            return dVarI.u();
        }
        c cVar2 = (c) this.f77396b;
        c cVar3 = (c) this.f77398d[0];
        int[] iArrE = pj0.c.e();
        int[] iArrE2 = pj0.c.e();
        int[] iArrE3 = pj0.c.e();
        b.j(cVar.f80882g, iArrE3);
        int[] iArrE4 = pj0.c.e();
        b.j(iArrE3, iArrE4);
        boolean zH = cVar3.h();
        int[] iArr = cVar3.f80882g;
        if (!zH) {
            b.j(iArr, iArrE2);
            iArr = iArrE2;
        }
        b.m(cVar2.f80882g, iArr, iArrE);
        b.a(cVar2.f80882g, iArr, iArrE2);
        b.e(iArrE2, iArrE, iArrE2);
        b.i(pj0.c.b(iArrE2, iArrE2, iArrE2), iArrE2);
        b.e(iArrE3, cVar2.f80882g, iArrE3);
        b.i(pj0.m.I(4, iArrE3, 2, 0), iArrE3);
        b.i(pj0.m.J(4, iArrE4, 3, 0, iArrE), iArrE);
        c cVar4 = new c(iArrE4);
        b.j(iArrE2, cVar4.f80882g);
        int[] iArr2 = cVar4.f80882g;
        b.m(iArr2, iArrE3, iArr2);
        int[] iArr3 = cVar4.f80882g;
        b.m(iArr3, iArrE3, iArr3);
        c cVar5 = new c(iArrE3);
        b.m(iArrE3, cVar4.f80882g, cVar5.f80882g);
        int[] iArr4 = cVar5.f80882g;
        b.e(iArr4, iArrE2, iArr4);
        int[] iArr5 = cVar5.f80882g;
        b.m(iArr5, iArrE, iArr5);
        c cVar6 = new c(iArrE2);
        b.n(cVar.f80882g, cVar6.f80882g);
        if (!zH) {
            int[] iArr6 = cVar6.f80882g;
            b.e(iArr6, cVar3.f80882g, iArr6);
        }
        return new d(dVarI, cVar4, cVar5, new hj0.e[]{cVar6}, this.f77399e);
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
        c cVar = (c) this.f77396b;
        c cVar2 = (c) this.f77397c;
        c cVar3 = (c) hVar.q();
        c cVar4 = (c) hVar.r();
        c cVar5 = (c) this.f77398d[0];
        c cVar6 = (c) hVar.s(0);
        int[] iArrG = pj0.c.g();
        int[] iArrE = pj0.c.e();
        int[] iArrE2 = pj0.c.e();
        int[] iArrE3 = pj0.c.e();
        boolean zH = cVar5.h();
        if (zH) {
            iArr = cVar3.f80882g;
            iArr2 = cVar4.f80882g;
        } else {
            b.j(cVar5.f80882g, iArrE2);
            b.e(iArrE2, cVar3.f80882g, iArrE);
            b.e(iArrE2, cVar5.f80882g, iArrE2);
            b.e(iArrE2, cVar4.f80882g, iArrE2);
            iArr = iArrE;
            iArr2 = iArrE2;
        }
        boolean zH2 = cVar6.h();
        if (zH2) {
            iArr3 = cVar.f80882g;
            iArr4 = cVar2.f80882g;
        } else {
            b.j(cVar6.f80882g, iArrE3);
            b.e(iArrE3, cVar.f80882g, iArrG);
            b.e(iArrE3, cVar6.f80882g, iArrE3);
            b.e(iArrE3, cVar2.f80882g, iArrE3);
            iArr3 = iArrG;
            iArr4 = iArrE3;
        }
        int[] iArrE4 = pj0.c.e();
        b.m(iArr3, iArr, iArrE4);
        b.m(iArr4, iArr2, iArrE);
        if (pj0.c.q(iArrE4)) {
            return pj0.c.q(iArrE) ? J() : dVarI.u();
        }
        b.j(iArrE4, iArrE2);
        int[] iArrE5 = pj0.c.e();
        b.e(iArrE2, iArrE4, iArrE5);
        b.e(iArrE2, iArr3, iArrE2);
        b.g(iArrE5, iArrE5);
        pj0.c.s(iArr4, iArrE5, iArrG);
        b.i(pj0.c.b(iArrE2, iArrE2, iArrE5), iArrE5);
        c cVar7 = new c(iArrE3);
        b.j(iArrE, cVar7.f80882g);
        int[] iArr5 = cVar7.f80882g;
        b.m(iArr5, iArrE5, iArr5);
        c cVar8 = new c(iArrE5);
        b.m(iArrE2, cVar7.f80882g, cVar8.f80882g);
        b.f(cVar8.f80882g, iArrE, iArrG);
        b.h(iArrG, cVar8.f80882g);
        c cVar9 = new c(iArrE4);
        if (!zH) {
            int[] iArr6 = cVar9.f80882g;
            b.e(iArr6, cVar5.f80882g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = cVar9.f80882g;
            b.e(iArr7, cVar6.f80882g, iArr7);
        }
        return new d(dVarI, cVar7, cVar8, new hj0.e[]{cVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new d(null, f(), g());
    }

    @Override // hj0.h
    public hj0.h z() {
        return u() ? this : new d(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public d(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    d(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
