package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class p2 extends h.b {
    public p2(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // hj0.h
    public hj0.h J() {
        if (u()) {
            return this;
        }
        hj0.d dVarI = i();
        hj0.e eVarJ = this.f77396b;
        if (eVarJ.i()) {
            return dVarI.u();
        }
        hj0.e eVar = this.f77397c;
        hj0.e eVar2 = this.f77398d[0];
        boolean zH = eVar2.h();
        hj0.e eVarJ2 = zH ? eVar : eVar.j(eVar2);
        hj0.e eVarO = zH ? eVar2 : eVar2.o();
        hj0.e eVarA = eVar.o().a(eVarJ2).a(eVarO);
        if (eVarA.i()) {
            return new p2(dVarI, eVarA, dVarI.p().n(), this.f77399e);
        }
        hj0.e eVarO2 = eVarA.o();
        hj0.e eVarJ3 = zH ? eVarA : eVarA.j(eVarO);
        if (!zH) {
            eVarJ = eVarJ.j(eVar2);
        }
        return new p2(dVarI, eVarO2, eVarJ.p(eVarA, eVarJ2).a(eVarO2).a(eVarJ3), new hj0.e[]{eVarJ3}, this.f77399e);
    }

    @Override // hj0.h
    public hj0.h K(hj0.h hVar) {
        if (u()) {
            return hVar;
        }
        if (hVar.u()) {
            return J();
        }
        hj0.d dVarI = i();
        hj0.e eVar = this.f77396b;
        if (eVar.i()) {
            return hVar;
        }
        hj0.e eVarN = hVar.n();
        hj0.e eVarS = hVar.s(0);
        if (eVarN.i() || !eVarS.h()) {
            return J().a(hVar);
        }
        hj0.e eVar2 = this.f77397c;
        hj0.e eVar3 = this.f77398d[0];
        hj0.e eVarO = hVar.o();
        hj0.e eVarO2 = eVar.o();
        hj0.e eVarO3 = eVar2.o();
        hj0.e eVarO4 = eVar3.o();
        hj0.e eVarA = eVarO4.a(eVarO3).a(eVar2.j(eVar3));
        hj0.e eVarL = eVarO.j(eVarO4).a(eVarO3).l(eVarA, eVarO2, eVarO4);
        hj0.e eVarJ = eVarN.j(eVarO4);
        hj0.e eVarO5 = eVarJ.a(eVarA).o();
        if (eVarO5.i()) {
            return eVarL.i() ? hVar.J() : dVarI.u();
        }
        if (eVarL.i()) {
            return new p2(dVarI, eVarL, dVarI.p().n(), this.f77399e);
        }
        hj0.e eVarJ2 = eVarL.o().j(eVarJ);
        hj0.e eVarJ3 = eVarL.j(eVarO5).j(eVarO4);
        return new p2(dVarI, eVarJ2, eVarL.a(eVarO5).o().l(eVarA, eVarO.b(), eVarJ3), new hj0.e[]{eVarJ3}, this.f77399e);
    }

    @Override // hj0.h
    public hj0.h a(hj0.h hVar) {
        hj0.e eVarJ;
        hj0.e eVarJ2;
        hj0.e eVarJ3;
        hj0.e eVarB;
        hj0.e eVar;
        hj0.e eVarN;
        if (u()) {
            return hVar;
        }
        if (hVar.u()) {
            return this;
        }
        hj0.d dVarI = i();
        hj0.e eVarJ4 = this.f77396b;
        hj0.e eVarN2 = hVar.n();
        if (eVarJ4.i()) {
            return eVarN2.i() ? dVarI.u() : hVar.a(this);
        }
        hj0.e eVar2 = this.f77397c;
        hj0.e eVar3 = this.f77398d[0];
        hj0.e eVarO = hVar.o();
        hj0.e eVarS = hVar.s(0);
        boolean zH = eVar3.h();
        if (zH) {
            eVarJ = eVarN2;
            eVarJ2 = eVarO;
        } else {
            eVarJ = eVarN2.j(eVar3);
            eVarJ2 = eVarO.j(eVar3);
        }
        boolean zH2 = eVarS.h();
        if (zH2) {
            eVarJ3 = eVar2;
        } else {
            eVarJ4 = eVarJ4.j(eVarS);
            eVarJ3 = eVar2.j(eVarS);
        }
        hj0.e eVarA = eVarJ3.a(eVarJ2);
        hj0.e eVarA2 = eVarJ4.a(eVarJ);
        if (eVarA2.i()) {
            return eVarA.i() ? J() : dVarI.u();
        }
        if (eVarN2.i()) {
            hj0.h hVarA = A();
            hj0.e eVarQ = hVarA.q();
            hj0.e eVarR = hVarA.r();
            hj0.e eVarD = eVarR.a(eVarO).d(eVarQ);
            eVarB = eVarD.o().a(eVarD).a(eVarQ).b();
            if (eVarB.i()) {
                return new p2(dVarI, eVarB, dVarI.p().n(), this.f77399e);
            }
            hj0.e eVarA3 = eVarD.j(eVarQ.a(eVarB)).a(eVarB).a(eVarR).d(eVarB).a(eVarB);
            eVarN = dVarI.n(hj0.c.f77352b);
            eVar = eVarA3;
        } else {
            hj0.e eVarO2 = eVarA2.o();
            hj0.e eVarJ5 = eVarA.j(eVarJ4);
            hj0.e eVarJ6 = eVarA.j(eVarJ);
            hj0.e eVarJ7 = eVarJ5.j(eVarJ6);
            if (eVarJ7.i()) {
                return new p2(dVarI, eVarJ7, dVarI.p().n(), this.f77399e);
            }
            hj0.e eVarJ8 = eVarA.j(eVarO2);
            hj0.e eVarJ9 = !zH2 ? eVarJ8.j(eVarS) : eVarJ8;
            hj0.e eVarP = eVarJ6.a(eVarO2).p(eVarJ9, eVar2.a(eVar3));
            if (!zH) {
                eVarJ9 = eVarJ9.j(eVar3);
            }
            eVarB = eVarJ7;
            eVar = eVarP;
            eVarN = eVarJ9;
        }
        return new p2(dVarI, eVarB, eVar, new hj0.e[]{eVarN}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new p2(null, f(), g());
    }

    @Override // hj0.h
    protected boolean h() {
        hj0.e eVarN = n();
        return (eVarN.i() || o().s() == eVarN.s()) ? false : true;
    }

    @Override // hj0.h
    public hj0.e r() {
        hj0.e eVar = this.f77396b;
        hj0.e eVar2 = this.f77397c;
        if (u() || eVar.i()) {
            return eVar2;
        }
        hj0.e eVarJ = eVar2.a(eVar).j(eVar);
        hj0.e eVar3 = this.f77398d[0];
        return !eVar3.h() ? eVarJ.d(eVar3) : eVarJ;
    }

    @Override // hj0.h
    public hj0.h z() {
        if (u()) {
            return this;
        }
        hj0.e eVar = this.f77396b;
        if (eVar.i()) {
            return this;
        }
        hj0.e eVar2 = this.f77397c;
        hj0.e eVar3 = this.f77398d[0];
        return new p2(this.f77395a, eVar, eVar2.a(eVar3), new hj0.e[]{eVar3}, this.f77399e);
    }

    public p2(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    p2(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
