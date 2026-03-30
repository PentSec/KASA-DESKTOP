package ij0;

import hj0.e;
import hj0.h;
import pj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class d extends h.c {
    public d(hj0.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // hj0.h
    public h H() {
        return (u() || this.f77397c.i()) ? this : N(false).a(this);
    }

    @Override // hj0.h
    public h J() {
        if (u()) {
            return this;
        }
        return this.f77397c.i() ? i().u() : N(true);
    }

    @Override // hj0.h
    public h K(h hVar) {
        return this == hVar ? H() : u() ? hVar : hVar.u() ? J() : this.f77397c.i() ? hVar : N(false).a(hVar);
    }

    protected c L(c cVar, int[] iArr) {
        c cVar2 = (c) i().o();
        if (cVar.h()) {
            return cVar2;
        }
        c cVar3 = new c();
        if (iArr == null) {
            iArr = cVar3.f78583g;
            b.j(cVar.f78583g, iArr);
        }
        b.j(iArr, cVar3.f78583g);
        int[] iArr2 = cVar3.f78583g;
        b.e(iArr2, cVar2.f78583g, iArr2);
        return cVar3;
    }

    protected c M() {
        e[] eVarArr = this.f77398d;
        c cVar = (c) eVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        c cVarL = L((c) eVarArr[0], null);
        eVarArr[1] = cVarL;
        return cVarL;
    }

    protected d N(boolean z11) {
        c cVar;
        c cVar2 = (c) this.f77396b;
        c cVar3 = (c) this.f77397c;
        c cVar4 = (c) this.f77398d[0];
        c cVarM = M();
        int[] iArrH = g.h();
        b.j(cVar2.f78583g, iArrH);
        b.i(g.b(iArrH, iArrH, iArrH) + g.d(cVarM.f78583g, iArrH), iArrH);
        int[] iArrH2 = g.h();
        b.o(cVar3.f78583g, iArrH2);
        int[] iArrH3 = g.h();
        b.e(iArrH2, cVar3.f78583g, iArrH3);
        int[] iArrH4 = g.h();
        b.e(iArrH3, cVar2.f78583g, iArrH4);
        b.o(iArrH4, iArrH4);
        int[] iArrH5 = g.h();
        b.j(iArrH3, iArrH5);
        b.o(iArrH5, iArrH5);
        c cVar5 = new c(iArrH3);
        b.j(iArrH, cVar5.f78583g);
        int[] iArr = cVar5.f78583g;
        b.n(iArr, iArrH4, iArr);
        int[] iArr2 = cVar5.f78583g;
        b.n(iArr2, iArrH4, iArr2);
        c cVar6 = new c(iArrH4);
        b.n(iArrH4, cVar5.f78583g, cVar6.f78583g);
        int[] iArr3 = cVar6.f78583g;
        b.e(iArr3, iArrH, iArr3);
        int[] iArr4 = cVar6.f78583g;
        b.n(iArr4, iArrH5, iArr4);
        c cVar7 = new c(iArrH2);
        if (!g.t(cVar4.f78583g)) {
            int[] iArr5 = cVar7.f78583g;
            b.e(iArr5, cVar4.f78583g, iArr5);
        }
        if (z11) {
            cVar = new c(iArrH5);
            int[] iArr6 = cVar.f78583g;
            b.e(iArr6, cVarM.f78583g, iArr6);
            int[] iArr7 = cVar.f78583g;
            b.o(iArr7, iArr7);
        } else {
            cVar = null;
        }
        return new d(i(), cVar5, cVar6, new e[]{cVar7, cVar}, this.f77399e);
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
        c cVar3 = (c) this.f77398d[0];
        c cVar4 = (c) hVar.q();
        c cVar5 = (c) hVar.r();
        c cVar6 = (c) hVar.s(0);
        int[] iArrJ = g.j();
        int[] iArrH = g.h();
        int[] iArrH2 = g.h();
        int[] iArrH3 = g.h();
        boolean zH = cVar3.h();
        if (zH) {
            iArr = cVar4.f78583g;
            iArr2 = cVar5.f78583g;
        } else {
            b.j(cVar3.f78583g, iArrH2);
            b.e(iArrH2, cVar4.f78583g, iArrH);
            b.e(iArrH2, cVar3.f78583g, iArrH2);
            b.e(iArrH2, cVar5.f78583g, iArrH2);
            iArr = iArrH;
            iArr2 = iArrH2;
        }
        boolean zH2 = cVar6.h();
        if (zH2) {
            iArr3 = cVar.f78583g;
            iArr4 = cVar2.f78583g;
        } else {
            b.j(cVar6.f78583g, iArrH3);
            b.e(iArrH3, cVar.f78583g, iArrJ);
            b.e(iArrH3, cVar6.f78583g, iArrH3);
            b.e(iArrH3, cVar2.f78583g, iArrH3);
            iArr3 = iArrJ;
            iArr4 = iArrH3;
        }
        int[] iArrH4 = g.h();
        b.n(iArr3, iArr, iArrH4);
        b.n(iArr4, iArr2, iArrH);
        if (g.v(iArrH4)) {
            return g.v(iArrH) ? J() : dVarI.u();
        }
        int[] iArrH5 = g.h();
        b.j(iArrH4, iArrH5);
        int[] iArrH6 = g.h();
        b.e(iArrH5, iArrH4, iArrH6);
        b.e(iArrH5, iArr3, iArrH2);
        b.g(iArrH6, iArrH6);
        g.y(iArr4, iArrH6, iArrJ);
        b.i(g.b(iArrH2, iArrH2, iArrH6), iArrH6);
        c cVar7 = new c(iArrH3);
        b.j(iArrH, cVar7.f78583g);
        int[] iArr5 = cVar7.f78583g;
        b.n(iArr5, iArrH6, iArr5);
        c cVar8 = new c(iArrH6);
        b.n(iArrH2, cVar7.f78583g, cVar8.f78583g);
        b.f(cVar8.f78583g, iArrH, iArrJ);
        b.h(iArrJ, cVar8.f78583g);
        c cVar9 = new c(iArrH4);
        if (!zH) {
            int[] iArr6 = cVar9.f78583g;
            b.e(iArr6, cVar3.f78583g, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = cVar9.f78583g;
            b.e(iArr7, cVar6.f78583g, iArr7);
        }
        if (!zH || !zH2) {
            iArrH5 = null;
        }
        return new d(dVarI, cVar7, cVar8, new e[]{cVar9, L(cVar9, iArrH5)}, this.f77399e);
    }

    @Override // hj0.h
    protected h d() {
        return new d(null, f(), g());
    }

    @Override // hj0.h
    public e s(int i11) {
        return i11 == 1 ? M() : super.s(i11);
    }

    @Override // hj0.h
    public h z() {
        return u() ? this : new d(i(), this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e);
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
