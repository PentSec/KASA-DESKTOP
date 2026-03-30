package jj0;

import hj0.e;
import hj0.h;
import pj0.g;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public class d extends h.c {
    public d(hj0.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // hj0.h
    public h H() {
        return (u() || this.f77397c.i()) ? this : J().a(this);
    }

    @Override // hj0.h
    public h J() {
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
        int[] iArrH = g.h();
        int[] iArrH2 = g.h();
        int[] iArrH3 = g.h();
        b.j(cVar.f80181g, iArrH3);
        int[] iArrH4 = g.h();
        b.j(iArrH3, iArrH4);
        boolean zH = cVar3.h();
        int[] iArr = cVar3.f80181g;
        if (!zH) {
            b.j(iArr, iArrH2);
            iArr = iArrH2;
        }
        b.m(cVar2.f80181g, iArr, iArrH);
        b.a(cVar2.f80181g, iArr, iArrH2);
        b.e(iArrH2, iArrH, iArrH2);
        b.i(g.b(iArrH2, iArrH2, iArrH2), iArrH2);
        b.e(iArrH3, cVar2.f80181g, iArrH3);
        b.i(m.I(8, iArrH3, 2, 0), iArrH3);
        b.i(m.J(8, iArrH4, 3, 0, iArrH), iArrH);
        c cVar4 = new c(iArrH4);
        b.j(iArrH2, cVar4.f80181g);
        int[] iArr2 = cVar4.f80181g;
        b.m(iArr2, iArrH3, iArr2);
        int[] iArr3 = cVar4.f80181g;
        b.m(iArr3, iArrH3, iArr3);
        c cVar5 = new c(iArrH3);
        b.m(iArrH3, cVar4.f80181g, cVar5.f80181g);
        int[] iArr4 = cVar5.f80181g;
        b.e(iArr4, iArrH2, iArr4);
        int[] iArr5 = cVar5.f80181g;
        b.m(iArr5, iArrH, iArr5);
        c cVar6 = new c(iArrH2);
        b.n(cVar.f80181g, cVar6.f80181g);
        if (!zH) {
            int[] iArr6 = cVar6.f80181g;
            b.e(iArr6, cVar3.f80181g, iArr6);
        }
        return new d(dVarI, cVar4, cVar5, new e[]{cVar6}, this.f77399e);
    }

    @Override // hj0.h
    public h K(h hVar) {
        return this == hVar ? H() : u() ? hVar : hVar.u() ? J() : this.f77397c.i() ? hVar : J().a(hVar);
    }

    @Override // hj0.h
    public h a(h hVar) {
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
        int[] iArrJ = g.j();
        int[] iArrH = g.h();
        int[] iArrH2 = g.h();
        int[] iArrH3 = g.h();
        boolean zH = cVar5.h();
        if (zH) {
            iArr = cVar3.f80181g;
            iArr2 = cVar4.f80181g;
        } else {
            b.j(cVar5.f80181g, iArrH2);
            b.e(iArrH2, cVar3.f80181g, iArrH);
            b.e(iArrH2, cVar5.f80181g, iArrH2);
            b.e(iArrH2, cVar4.f80181g, iArrH2);
            iArr = iArrH;
            iArr2 = iArrH2;
        }
        boolean zH2 = cVar6.h();
        if (zH2) {
            iArr3 = cVar.f80181g;
            iArr4 = cVar2.f80181g;
        } else {
            b.j(cVar6.f80181g, iArrH3);
            b.e(iArrH3, cVar.f80181g, iArrJ);
            b.e(iArrH3, cVar6.f80181g, iArrH3);
            b.e(iArrH3, cVar2.f80181g, iArrH3);
            iArr3 = iArrJ;
            iArr4 = iArrH3;
        }
        int[] iArrH4 = g.h();
        b.m(iArr3, iArr, iArrH4);
        b.m(iArr4, iArr2, iArrH);
        if (g.v(iArrH4)) {
            return g.v(iArrH) ? J() : dVarI.u();
        }
        b.j(iArrH4, iArrH2);
        int[] iArrH5 = g.h();
        b.e(iArrH2, iArrH4, iArrH5);
        b.e(iArrH2, iArr3, iArrH2);
        b.g(iArrH5, iArrH5);
        g.y(iArr4, iArrH5, iArrJ);
        b.i(g.b(iArrH2, iArrH2, iArrH5), iArrH5);
        c cVar7 = new c(iArrH3);
        b.j(iArrH, cVar7.f80181g);
        int[] iArr5 = cVar7.f80181g;
        b.m(iArr5, iArrH5, iArr5);
        c cVar8 = new c(iArrH5);
        b.m(iArrH2, cVar7.f80181g, cVar8.f80181g);
        b.f(cVar8.f80181g, iArrH, iArrJ);
        b.h(iArrJ, cVar8.f80181g);
        c cVar9 = new c(iArrH4);
        if (!zH) {
            int[] iArr6 = cVar9.f80181g;
            b.e(iArr6, cVar5.f80181g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = cVar9.f80181g;
            b.e(iArr7, cVar6.f80181g, iArr7);
        }
        return new d(dVarI, cVar7, cVar8, new e[]{cVar9}, this.f77399e);
    }

    @Override // hj0.h
    protected h d() {
        return new d(null, f(), g());
    }

    @Override // hj0.h
    public h z() {
        return u() ? this : new d(this.f77395a, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
    }

    public d(hj0.d dVar, e eVar, e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    d(hj0.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
