package hj0;

import androidx.core.view.InputDeviceCompat;
import hj0.d;
import hj0.e;
import io.netty.util.internal.StringUtil;
import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final hj0.e[] f77394g = new hj0.e[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected hj0.d f77395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected hj0.e f77396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected hj0.e f77397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected hj0.e[] f77398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f77399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Hashtable f77400f;

    class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f77401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f77402b;

        a(boolean z11, boolean z12) {
            this.f77401a = z11;
            this.f77402b = z12;
        }

        @Override // hj0.o
        public p a(p pVar) {
            t tVar = pVar instanceof t ? (t) pVar : null;
            if (tVar == null) {
                tVar = new t();
            }
            if (tVar.b()) {
                return tVar;
            }
            if (!tVar.a()) {
                if (!this.f77401a && !h.this.C()) {
                    tVar.e();
                    return tVar;
                }
                tVar.d();
            }
            if (this.f77402b && !tVar.c()) {
                if (!h.this.D()) {
                    tVar.e();
                    return tVar;
                }
                tVar.f();
            }
            return tVar;
        }
    }

    public static abstract class b extends h {
        protected b(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
            super(dVar, eVar, eVar2);
        }

        @Override // hj0.h
        protected boolean C() {
            hj0.e eVarL;
            hj0.e eVarP;
            hj0.d dVarI = i();
            hj0.e eVar = this.f77396b;
            hj0.e eVarO = dVarI.o();
            hj0.e eVarP2 = dVarI.p();
            int iR = dVarI.r();
            if (iR != 6) {
                hj0.e eVar2 = this.f77397c;
                hj0.e eVarJ = eVar2.a(eVar).j(eVar2);
                if (iR != 0) {
                    if (iR != 1) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    hj0.e eVar3 = this.f77398d[0];
                    if (!eVar3.h()) {
                        hj0.e eVarJ2 = eVar3.j(eVar3.o());
                        eVarJ = eVarJ.j(eVar3);
                        eVarO = eVarO.j(eVar3);
                        eVarP2 = eVarP2.j(eVarJ2);
                    }
                }
                return eVarJ.equals(eVar.a(eVarO).j(eVar.o()).a(eVarP2));
            }
            hj0.e eVar4 = this.f77398d[0];
            boolean zH = eVar4.h();
            if (eVar.i()) {
                hj0.e eVarO2 = this.f77397c.o();
                if (!zH) {
                    eVarP2 = eVarP2.j(eVar4.o());
                }
                return eVarO2.equals(eVarP2);
            }
            hj0.e eVar5 = this.f77397c;
            hj0.e eVarO3 = eVar.o();
            if (zH) {
                eVarL = eVar5.o().a(eVar5).a(eVarO);
                eVarP = eVarO3.o().a(eVarP2);
            } else {
                hj0.e eVarO4 = eVar4.o();
                hj0.e eVarO5 = eVarO4.o();
                eVarL = eVar5.a(eVar4).l(eVar5, eVarO, eVarO4);
                eVarP = eVarO3.p(eVarP2, eVarO5);
            }
            return eVarL.j(eVarO3).equals(eVarP);
        }

        @Override // hj0.h
        protected boolean D() {
            BigInteger bigIntegerQ = this.f77395a.q();
            if (hj0.c.f77353c.equals(bigIntegerQ)) {
                return ((e.a) A().f().a(this.f77395a.o())).u() == 0;
            }
            if (!hj0.c.f77355e.equals(bigIntegerQ)) {
                return super.D();
            }
            h hVarA = A();
            hj0.e eVarF = hVarA.f();
            hj0.d dVar = this.f77395a;
            hj0.e eVarH = ((d.b) dVar).H(eVarF.a(dVar.o()));
            if (eVarH == null) {
                return false;
            }
            hj0.e eVarA = eVarF.j(eVarH).a(hVarA.g()).a(this.f77395a.o());
            return ((e.a) eVarA).u() == 0 || ((e.a) eVarA.a(eVarF)).u() == 0;
        }

        @Override // hj0.h
        public h E(hj0.e eVar) {
            if (u()) {
                return this;
            }
            int iJ = j();
            if (iJ == 5) {
                hj0.e eVarN = n();
                return i().j(eVarN, o().a(eVarN).d(eVar).a(eVarN.j(eVar)), p(), this.f77399e);
            }
            if (iJ != 6) {
                return super.E(eVar);
            }
            hj0.e eVarN2 = n();
            hj0.e eVarO = o();
            hj0.e eVar2 = p()[0];
            hj0.e eVarJ = eVarN2.j(eVar.o());
            return i().j(eVarJ, eVarO.a(eVarN2).a(eVarJ), new hj0.e[]{eVar2.j(eVar)}, this.f77399e);
        }

        @Override // hj0.h
        public h F(hj0.e eVar) {
            if (u()) {
                return this;
            }
            int iJ = j();
            if (iJ != 5 && iJ != 6) {
                return super.F(eVar);
            }
            hj0.e eVarN = n();
            return i().j(eVarN, o().a(eVarN).j(eVar).a(eVarN), p(), this.f77399e);
        }

        @Override // hj0.h
        public h G(h hVar) {
            return hVar.u() ? this : a(hVar.z());
        }

        public b L(int i11) {
            h hVarI;
            if (u()) {
                return this;
            }
            hj0.d dVarI = i();
            int iR = dVarI.r();
            hj0.e eVar = this.f77396b;
            if (iR == 0) {
                hVarI = dVarI.i(eVar.q(i11), this.f77397c.q(i11), this.f77399e);
            } else {
                if (iR != 1) {
                    if (iR != 5) {
                        if (iR != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                    hVarI = dVarI.i(eVar.q(i11), this.f77397c.q(i11), this.f77399e);
                }
                hVarI = dVarI.j(eVar.q(i11), this.f77397c.q(i11), new hj0.e[]{this.f77398d[0].q(i11)}, this.f77399e);
            }
            return (b) hVarI;
        }

        protected b(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }
    }

    public static abstract class c extends h {
        protected c(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
            super(dVar, eVar, eVar2);
        }

        @Override // hj0.h
        protected boolean C() {
            hj0.e eVar = this.f77396b;
            hj0.e eVar2 = this.f77397c;
            hj0.e eVarO = this.f77395a.o();
            hj0.e eVarP = this.f77395a.p();
            hj0.e eVarO2 = eVar2.o();
            int iJ = j();
            if (iJ != 0) {
                if (iJ == 1) {
                    hj0.e eVar3 = this.f77398d[0];
                    if (!eVar3.h()) {
                        hj0.e eVarO3 = eVar3.o();
                        hj0.e eVarJ = eVar3.j(eVarO3);
                        eVarO2 = eVarO2.j(eVar3);
                        eVarO = eVarO.j(eVarO3);
                        eVarP = eVarP.j(eVarJ);
                    }
                } else {
                    if (iJ != 2 && iJ != 3 && iJ != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    hj0.e eVar4 = this.f77398d[0];
                    if (!eVar4.h()) {
                        hj0.e eVarO4 = eVar4.o();
                        hj0.e eVarO5 = eVarO4.o();
                        hj0.e eVarJ2 = eVarO4.j(eVarO5);
                        eVarO = eVarO.j(eVarO5);
                        eVarP = eVarP.j(eVarJ2);
                    }
                }
            }
            return eVarO2.equals(eVar.o().a(eVarO).j(eVar).a(eVarP));
        }

        @Override // hj0.h
        public h G(h hVar) {
            return hVar.u() ? this : a(hVar.z());
        }

        @Override // hj0.h
        protected boolean h() {
            return g().s();
        }

        protected c(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }
    }

    public static class d extends b {
        public d(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) != (eVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            if (eVar != null) {
                e.c.v(this.f77396b, this.f77397c);
                if (dVar != null) {
                    e.c.v(this.f77396b, this.f77395a.o());
                }
            }
            this.f77399e = z11;
        }

        @Override // hj0.h
        public h J() {
            hj0.e eVarA;
            if (u()) {
                return this;
            }
            hj0.d dVarI = i();
            hj0.e eVarJ = this.f77396b;
            if (eVarJ.i()) {
                return dVarI.u();
            }
            int iR = dVarI.r();
            if (iR == 0) {
                hj0.e eVarA2 = this.f77397c.d(eVarJ).a(eVarJ);
                hj0.e eVarA3 = eVarA2.o().a(eVarA2).a(dVarI.o());
                return new d(dVarI, eVarA3, eVarJ.p(eVarA3, eVarA2.b()), this.f77399e);
            }
            if (iR == 1) {
                hj0.e eVarJ2 = this.f77397c;
                hj0.e eVar = this.f77398d[0];
                boolean zH = eVar.h();
                hj0.e eVarJ3 = zH ? eVarJ : eVarJ.j(eVar);
                if (!zH) {
                    eVarJ2 = eVarJ2.j(eVar);
                }
                hj0.e eVarO = eVarJ.o();
                hj0.e eVarA4 = eVarO.a(eVarJ2);
                hj0.e eVarO2 = eVarJ3.o();
                hj0.e eVarA5 = eVarA4.a(eVarJ3);
                hj0.e eVarL = eVarA5.l(eVarA4, eVarO2, dVarI.o());
                return new d(dVarI, eVarJ3.j(eVarL), eVarO.o().l(eVarJ3, eVarL, eVarA5), new hj0.e[]{eVarJ3.j(eVarO2)}, this.f77399e);
            }
            if (iR != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            hj0.e eVar2 = this.f77397c;
            hj0.e eVar3 = this.f77398d[0];
            boolean zH2 = eVar3.h();
            hj0.e eVarJ4 = zH2 ? eVar2 : eVar2.j(eVar3);
            hj0.e eVarO3 = zH2 ? eVar3 : eVar3.o();
            hj0.e eVarO4 = dVarI.o();
            hj0.e eVarJ5 = zH2 ? eVarO4 : eVarO4.j(eVarO3);
            hj0.e eVarA6 = eVar2.o().a(eVarJ4).a(eVarJ5);
            if (eVarA6.i()) {
                return new d(dVarI, eVarA6, dVarI.p().n(), this.f77399e);
            }
            hj0.e eVarO5 = eVarA6.o();
            hj0.e eVarJ6 = zH2 ? eVarA6 : eVarA6.j(eVarO3);
            hj0.e eVarP = dVarI.p();
            if (eVarP.c() < (dVarI.t() >> 1)) {
                hj0.e eVarO6 = eVar2.a(eVarJ).o();
                eVarA = eVarO6.a(eVarA6).a(eVarO3).j(eVarO6).a(eVarP.h() ? eVarJ5.a(eVarO3).o() : eVarJ5.p(eVarP, eVarO3.o())).a(eVarO5);
                if (!eVarO4.i()) {
                    if (!eVarO4.h()) {
                        eVarA = eVarA.a(eVarO4.b().j(eVarJ6));
                    }
                }
                return new d(dVarI, eVarO5, eVarA, new hj0.e[]{eVarJ6}, this.f77399e);
            }
            if (!zH2) {
                eVarJ = eVarJ.j(eVar3);
            }
            eVarA = eVarJ.p(eVarA6, eVarJ4).a(eVarO5);
            eVarA = eVarA.a(eVarJ6);
            return new d(dVarI, eVarO5, eVarA, new hj0.e[]{eVarJ6}, this.f77399e);
        }

        @Override // hj0.h
        public h K(h hVar) {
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
            if (dVarI.r() != 6) {
                return J().a(hVar);
            }
            hj0.e eVar2 = hVar.f77396b;
            hj0.e eVar3 = hVar.f77398d[0];
            if (eVar2.i() || !eVar3.h()) {
                return J().a(hVar);
            }
            hj0.e eVar4 = this.f77397c;
            hj0.e eVar5 = this.f77398d[0];
            hj0.e eVar6 = hVar.f77397c;
            hj0.e eVarO = eVar.o();
            hj0.e eVarO2 = eVar4.o();
            hj0.e eVarO3 = eVar5.o();
            hj0.e eVarA = dVarI.o().j(eVarO3).a(eVarO2).a(eVar4.j(eVar5));
            hj0.e eVarB = eVar6.b();
            hj0.e eVarL = dVarI.o().a(eVarB).j(eVarO3).a(eVarO2).l(eVarA, eVarO, eVarO3);
            hj0.e eVarJ = eVar2.j(eVarO3);
            hj0.e eVarO4 = eVarJ.a(eVarA).o();
            if (eVarO4.i()) {
                return eVarL.i() ? hVar.J() : dVarI.u();
            }
            if (eVarL.i()) {
                return new d(dVarI, eVarL, dVarI.p().n(), this.f77399e);
            }
            hj0.e eVarJ2 = eVarL.o().j(eVarJ);
            hj0.e eVarJ3 = eVarL.j(eVarO4).j(eVarO3);
            return new d(dVarI, eVarJ2, eVarL.a(eVarO4).o().l(eVarA, eVarB, eVarJ3), new hj0.e[]{eVarJ3}, this.f77399e);
        }

        @Override // hj0.h
        public h a(h hVar) {
            hj0.e eVarJ;
            hj0.e eVarJ2;
            hj0.e eVarJ3;
            hj0.e eVarA;
            hj0.e eVarN;
            hj0.e eVarA2;
            if (u()) {
                return hVar;
            }
            if (hVar.u()) {
                return this;
            }
            hj0.d dVarI = i();
            int iR = dVarI.r();
            hj0.e eVarJ4 = this.f77396b;
            hj0.e eVar = hVar.f77396b;
            if (iR == 0) {
                hj0.e eVar2 = this.f77397c;
                hj0.e eVar3 = hVar.f77397c;
                hj0.e eVarA3 = eVarJ4.a(eVar);
                hj0.e eVarA4 = eVar2.a(eVar3);
                if (eVarA3.i()) {
                    return eVarA4.i() ? J() : dVarI.u();
                }
                hj0.e eVarD = eVarA4.d(eVarA3);
                hj0.e eVarA5 = eVarD.o().a(eVarD).a(eVarA3).a(dVarI.o());
                return new d(dVarI, eVarA5, eVarD.j(eVarJ4.a(eVarA5)).a(eVarA5).a(eVar2), this.f77399e);
            }
            if (iR == 1) {
                hj0.e eVar4 = this.f77397c;
                hj0.e eVarJ5 = this.f77398d[0];
                hj0.e eVar5 = hVar.f77397c;
                hj0.e eVar6 = hVar.f77398d[0];
                boolean zH = eVar6.h();
                hj0.e eVarA6 = eVarJ5.j(eVar5).a(zH ? eVar4 : eVar4.j(eVar6));
                hj0.e eVarA7 = eVarJ5.j(eVar).a(zH ? eVarJ4 : eVarJ4.j(eVar6));
                if (eVarA7.i()) {
                    return eVarA6.i() ? J() : dVarI.u();
                }
                hj0.e eVarO = eVarA7.o();
                hj0.e eVarJ6 = eVarO.j(eVarA7);
                if (!zH) {
                    eVarJ5 = eVarJ5.j(eVar6);
                }
                hj0.e eVarA8 = eVarA6.a(eVarA7);
                hj0.e eVarA9 = eVarA8.l(eVarA6, eVarO, dVarI.o()).j(eVarJ5).a(eVarJ6);
                hj0.e eVarJ7 = eVarA7.j(eVarA9);
                if (!zH) {
                    eVarO = eVarO.j(eVar6);
                }
                return new d(dVarI, eVarJ7, eVarA6.l(eVarJ4, eVarA7, eVar4).l(eVarO, eVarA8, eVarA9), new hj0.e[]{eVarJ6.j(eVarJ5)}, this.f77399e);
            }
            if (iR != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            if (eVarJ4.i()) {
                return eVar.i() ? dVarI.u() : hVar.a(this);
            }
            hj0.e eVar7 = this.f77397c;
            hj0.e eVar8 = this.f77398d[0];
            hj0.e eVar9 = hVar.f77397c;
            hj0.e eVar10 = hVar.f77398d[0];
            boolean zH2 = eVar8.h();
            if (zH2) {
                eVarJ = eVar;
                eVarJ2 = eVar9;
            } else {
                eVarJ = eVar.j(eVar8);
                eVarJ2 = eVar9.j(eVar8);
            }
            boolean zH3 = eVar10.h();
            if (zH3) {
                eVarJ3 = eVar7;
            } else {
                eVarJ4 = eVarJ4.j(eVar10);
                eVarJ3 = eVar7.j(eVar10);
            }
            hj0.e eVarA10 = eVarJ3.a(eVarJ2);
            hj0.e eVarA11 = eVarJ4.a(eVarJ);
            if (eVarA11.i()) {
                return eVarA10.i() ? J() : dVarI.u();
            }
            if (eVar.i()) {
                h hVarA = A();
                hj0.e eVarQ = hVarA.q();
                hj0.e eVarR = hVarA.r();
                hj0.e eVarD2 = eVarR.a(eVar9).d(eVarQ);
                eVarA = eVarD2.o().a(eVarD2).a(eVarQ).a(dVarI.o());
                if (eVarA.i()) {
                    return new d(dVarI, eVarA, dVarI.p().n(), this.f77399e);
                }
                eVarA2 = eVarD2.j(eVarQ.a(eVarA)).a(eVarA).a(eVarR).d(eVarA).a(eVarA);
                eVarN = dVarI.n(hj0.c.f77352b);
            } else {
                hj0.e eVarO2 = eVarA11.o();
                hj0.e eVarJ8 = eVarA10.j(eVarJ4);
                hj0.e eVarJ9 = eVarA10.j(eVarJ);
                hj0.e eVarJ10 = eVarJ8.j(eVarJ9);
                if (eVarJ10.i()) {
                    return new d(dVarI, eVarJ10, dVarI.p().n(), this.f77399e);
                }
                hj0.e eVarJ11 = eVarA10.j(eVarO2);
                hj0.e eVarJ12 = !zH3 ? eVarJ11.j(eVar10) : eVarJ11;
                hj0.e eVarP = eVarJ9.a(eVarO2).p(eVarJ12, eVar7.a(eVar8));
                if (!zH2) {
                    eVarJ12 = eVarJ12.j(eVar8);
                }
                eVarA = eVarJ10;
                eVarN = eVarJ12;
                eVarA2 = eVarP;
            }
            return new d(dVarI, eVarA, eVarA2, new hj0.e[]{eVarN}, this.f77399e);
        }

        @Override // hj0.h
        protected h d() {
            return new d(null, f(), g(), false);
        }

        @Override // hj0.h
        protected boolean h() {
            hj0.e eVarN = n();
            if (eVarN.i()) {
                return false;
            }
            hj0.e eVarO = o();
            int iJ = j();
            return (iJ == 5 || iJ == 6) ? eVarO.s() != eVarN.s() : eVarO.d(eVarN).s();
        }

        @Override // hj0.h
        public hj0.e r() {
            int iJ = j();
            if (iJ != 5 && iJ != 6) {
                return this.f77397c;
            }
            hj0.e eVar = this.f77396b;
            hj0.e eVar2 = this.f77397c;
            if (u() || eVar.i()) {
                return eVar2;
            }
            hj0.e eVarJ = eVar2.a(eVar).j(eVar);
            if (6 != iJ) {
                return eVarJ;
            }
            hj0.e eVar3 = this.f77398d[0];
            return !eVar3.h() ? eVarJ.d(eVar3) : eVarJ;
        }

        @Override // hj0.h
        public h z() {
            if (u()) {
                return this;
            }
            hj0.e eVar = this.f77396b;
            if (eVar.i()) {
                return this;
            }
            int iJ = j();
            if (iJ == 0) {
                return new d(this.f77395a, eVar, this.f77397c.a(eVar), this.f77399e);
            }
            if (iJ == 1) {
                return new d(this.f77395a, eVar, this.f77397c.a(eVar), new hj0.e[]{this.f77398d[0]}, this.f77399e);
            }
            if (iJ == 5) {
                return new d(this.f77395a, eVar, this.f77397c.b(), this.f77399e);
            }
            if (iJ != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            hj0.e eVar2 = this.f77397c;
            hj0.e eVar3 = this.f77398d[0];
            return new d(this.f77395a, eVar, eVar2.a(eVar3), new hj0.e[]{eVar3}, this.f77399e);
        }

        d(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
            super(dVar, eVar, eVar2, eVarArr);
            this.f77399e = z11;
        }
    }

    public static class e extends c {
        public e(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) != (eVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            this.f77399e = z11;
        }

        @Override // hj0.h
        public h H() {
            if (u()) {
                return this;
            }
            hj0.e eVar = this.f77397c;
            if (eVar.i()) {
                return this;
            }
            hj0.d dVarI = i();
            int iR = dVarI.r();
            if (iR != 0) {
                return iR != 4 ? J().a(this) : Q(false).a(this);
            }
            hj0.e eVar2 = this.f77396b;
            hj0.e eVarR = R(eVar);
            hj0.e eVarO = eVarR.o();
            hj0.e eVarA = P(eVar2.o()).a(i().o());
            hj0.e eVarR2 = P(eVar2).j(eVarO).r(eVarA.o());
            if (eVarR2.i()) {
                return i().u();
            }
            hj0.e eVarG = eVarR2.j(eVarR).g();
            hj0.e eVarJ = eVarR2.j(eVarG).j(eVarA);
            hj0.e eVarR3 = eVarO.o().j(eVarG).r(eVarJ);
            hj0.e eVarA2 = eVarR3.r(eVarJ).j(eVarJ.a(eVarR3)).a(eVar2);
            return new e(dVarI, eVarA2, eVar2.r(eVarA2).j(eVarR3).r(eVar), this.f77399e);
        }

        @Override // hj0.h
        public h I(int i11) {
            hj0.e eVarO;
            if (i11 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            }
            if (i11 == 0 || u()) {
                return this;
            }
            if (i11 == 1) {
                return J();
            }
            hj0.d dVarI = i();
            hj0.e eVarJ = this.f77397c;
            if (eVarJ.i()) {
                return dVarI.u();
            }
            int iR = dVarI.r();
            hj0.e eVarO2 = dVarI.o();
            hj0.e eVarJ2 = this.f77396b;
            hj0.e[] eVarArr = this.f77398d;
            hj0.e eVarN = eVarArr.length < 1 ? dVarI.n(hj0.c.f77352b) : eVarArr[0];
            if (!eVarN.h() && iR != 0) {
                if (iR == 1) {
                    eVarO = eVarN.o();
                    eVarJ2 = eVarJ2.j(eVarN);
                    eVarJ = eVarJ.j(eVarO);
                } else if (iR == 2) {
                    eVarO = null;
                } else {
                    if (iR != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    eVarO2 = O();
                }
                eVarO2 = L(eVarN, eVarO);
            }
            int i12 = 0;
            hj0.e eVar = eVarO2;
            hj0.e eVarR = eVarJ;
            hj0.e eVar2 = eVarJ2;
            hj0.e eVarR2 = eVar;
            while (i12 < i11) {
                if (eVarR.i()) {
                    return dVarI.u();
                }
                hj0.e eVarP = P(eVar2.o());
                hj0.e eVarR3 = R(eVarR);
                hj0.e eVarJ3 = eVarR3.j(eVarR);
                hj0.e eVarR4 = R(eVar2.j(eVarJ3));
                hj0.e eVarR5 = R(eVarJ3.o());
                if (!eVarR2.i()) {
                    eVarP = eVarP.a(eVarR2);
                    eVarR2 = R(eVarR5.j(eVarR2));
                }
                hj0.e eVarR6 = eVarP.o().r(R(eVarR4));
                eVarR = eVarP.j(eVarR4.r(eVarR6)).r(eVarR5);
                eVarN = eVarN.h() ? eVarR3 : eVarR3.j(eVarN);
                i12++;
                eVar2 = eVarR6;
            }
            if (iR == 0) {
                hj0.e eVarG = eVarN.g();
                hj0.e eVarO3 = eVarG.o();
                return new e(dVarI, eVar2.j(eVarO3), eVarR.j(eVarO3.j(eVarG)), this.f77399e);
            }
            if (iR == 1) {
                return new e(dVarI, eVar2.j(eVarN), eVarR, new hj0.e[]{eVarN.j(eVarN.o())}, this.f77399e);
            }
            if (iR == 2) {
                return new e(dVarI, eVar2, eVarR, new hj0.e[]{eVarN}, this.f77399e);
            }
            if (iR == 4) {
                return new e(dVarI, eVar2, eVarR, new hj0.e[]{eVarN, eVarR2}, this.f77399e);
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        @Override // hj0.h
        public h J() {
            hj0.e eVarR;
            hj0.e eVarJ;
            if (u()) {
                return this;
            }
            hj0.d dVarI = i();
            hj0.e eVar = this.f77397c;
            if (eVar.i()) {
                return dVarI.u();
            }
            int iR = dVarI.r();
            hj0.e eVar2 = this.f77396b;
            if (iR == 0) {
                hj0.e eVarD = P(eVar2.o()).a(i().o()).d(R(eVar));
                hj0.e eVarR2 = eVarD.o().r(R(eVar2));
                return new e(dVarI, eVarR2, eVarD.j(eVar2.r(eVarR2)).r(eVar), this.f77399e);
            }
            if (iR == 1) {
                hj0.e eVar3 = this.f77398d[0];
                boolean zH = eVar3.h();
                hj0.e eVarO = dVarI.o();
                if (!eVarO.i() && !zH) {
                    eVarO = eVarO.j(eVar3.o());
                }
                hj0.e eVarA = eVarO.a(P(eVar2.o()));
                hj0.e eVarJ2 = zH ? eVar : eVar.j(eVar3);
                hj0.e eVarO2 = zH ? eVar.o() : eVarJ2.j(eVar);
                hj0.e eVarN = N(eVar2.j(eVarO2));
                hj0.e eVarR3 = eVarA.o().r(R(eVarN));
                hj0.e eVarR4 = R(eVarJ2);
                hj0.e eVarJ3 = eVarR3.j(eVarR4);
                hj0.e eVarR5 = R(eVarO2);
                return new e(dVarI, eVarJ3, eVarN.r(eVarR3).j(eVarA).r(R(eVarR5.o())), new hj0.e[]{R(zH ? R(eVarR5) : eVarR4.o()).j(eVarJ2)}, this.f77399e);
            }
            if (iR != 2) {
                if (iR == 4) {
                    return Q(true);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
            hj0.e eVar4 = this.f77398d[0];
            boolean zH2 = eVar4.h();
            hj0.e eVarO3 = eVar.o();
            hj0.e eVarO4 = eVarO3.o();
            hj0.e eVarO5 = dVarI.o();
            hj0.e eVarM = eVarO5.m();
            if (eVarM.t().equals(BigInteger.valueOf(3L))) {
                hj0.e eVarO6 = zH2 ? eVar4 : eVar4.o();
                eVarR = P(eVar2.a(eVarO6).j(eVar2.r(eVarO6)));
                eVarJ = eVarO3.j(eVar2);
            } else {
                hj0.e eVarP = P(eVar2.o());
                if (zH2) {
                    eVarR = eVarP.a(eVarO5);
                    eVarJ = eVar2.j(eVarO3);
                } else {
                    if (eVarO5.i()) {
                        eVarR = eVarP;
                    } else {
                        hj0.e eVarO7 = eVar4.o().o();
                        if (eVarM.c() < eVarO5.c()) {
                            eVarR = eVarP.r(eVarO7.j(eVarM));
                        } else {
                            eVarO5 = eVarO7.j(eVarO5);
                            eVarR = eVarP.a(eVarO5);
                        }
                    }
                    eVarJ = eVar2.j(eVarO3);
                }
            }
            hj0.e eVarN2 = N(eVarJ);
            hj0.e eVarR6 = eVarR.o().r(R(eVarN2));
            hj0.e eVarR7 = eVarN2.r(eVarR6).j(eVarR).r(M(eVarO4));
            hj0.e eVarR8 = R(eVar);
            if (!zH2) {
                eVarR8 = eVarR8.j(eVar4);
            }
            return new e(dVarI, eVarR6, eVarR7, new hj0.e[]{eVarR8}, this.f77399e);
        }

        @Override // hj0.h
        public h K(h hVar) {
            if (this == hVar) {
                return H();
            }
            if (u()) {
                return hVar;
            }
            if (hVar.u()) {
                return J();
            }
            hj0.e eVar = this.f77397c;
            if (eVar.i()) {
                return hVar;
            }
            hj0.d dVarI = i();
            int iR = dVarI.r();
            if (iR != 0) {
                return iR != 4 ? J().a(hVar) : Q(false).a(hVar);
            }
            hj0.e eVar2 = this.f77396b;
            hj0.e eVar3 = hVar.f77396b;
            hj0.e eVar4 = hVar.f77397c;
            hj0.e eVarR = eVar3.r(eVar2);
            hj0.e eVarR2 = eVar4.r(eVar);
            if (eVarR.i()) {
                return eVarR2.i() ? H() : this;
            }
            hj0.e eVarO = eVarR.o();
            hj0.e eVarR3 = eVarO.j(R(eVar2).a(eVar3)).r(eVarR2.o());
            if (eVarR3.i()) {
                return dVarI.u();
            }
            hj0.e eVarG = eVarR3.j(eVarR).g();
            hj0.e eVarJ = eVarR3.j(eVarG).j(eVarR2);
            hj0.e eVarR4 = R(eVar).j(eVarO).j(eVarR).j(eVarG).r(eVarJ);
            hj0.e eVarA = eVarR4.r(eVarJ).j(eVarJ.a(eVarR4)).a(eVar3);
            return new e(dVarI, eVarA, eVar2.r(eVarA).j(eVarR4).r(eVar), this.f77399e);
        }

        protected hj0.e L(hj0.e eVar, hj0.e eVar2) {
            hj0.e eVarO = i().o();
            if (eVarO.i() || eVar.h()) {
                return eVarO;
            }
            if (eVar2 == null) {
                eVar2 = eVar.o();
            }
            hj0.e eVarO2 = eVar2.o();
            hj0.e eVarM = eVarO.m();
            return eVarM.c() < eVarO.c() ? eVarO2.j(eVarM).m() : eVarO2.j(eVarO);
        }

        protected hj0.e M(hj0.e eVar) {
            return N(R(eVar));
        }

        protected hj0.e N(hj0.e eVar) {
            return R(R(eVar));
        }

        protected hj0.e O() {
            hj0.e[] eVarArr = this.f77398d;
            hj0.e eVar = eVarArr[1];
            if (eVar != null) {
                return eVar;
            }
            hj0.e eVarL = L(eVarArr[0], null);
            eVarArr[1] = eVarL;
            return eVarL;
        }

        protected hj0.e P(hj0.e eVar) {
            return R(eVar).a(eVar);
        }

        protected e Q(boolean z11) {
            hj0.e eVar = this.f77396b;
            hj0.e eVar2 = this.f77397c;
            hj0.e eVar3 = this.f77398d[0];
            hj0.e eVarO = O();
            hj0.e eVarA = P(eVar.o()).a(eVarO);
            hj0.e eVarR = R(eVar2);
            hj0.e eVarJ = eVarR.j(eVar2);
            hj0.e eVarR2 = R(eVar.j(eVarJ));
            hj0.e eVarR3 = eVarA.o().r(R(eVarR2));
            hj0.e eVarR4 = R(eVarJ.o());
            hj0.e eVarR5 = eVarA.j(eVarR2.r(eVarR3)).r(eVarR4);
            hj0.e eVarR6 = z11 ? R(eVarR4.j(eVarO)) : null;
            if (!eVar3.h()) {
                eVarR = eVarR.j(eVar3);
            }
            return new e(i(), eVarR3, eVarR5, new hj0.e[]{eVarR, eVarR6}, this.f77399e);
        }

        protected hj0.e R(hj0.e eVar) {
            return eVar.a(eVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0135  */
        @Override // hj0.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public hj0.h a(hj0.h r17) {
            /*
                Method dump skipped, instruction units count: 543
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: hj0.h.e.a(hj0.h):hj0.h");
        }

        @Override // hj0.h
        protected h d() {
            return new e(null, f(), g(), false);
        }

        @Override // hj0.h
        public hj0.e s(int i11) {
            return (i11 == 1 && 4 == j()) ? O() : super.s(i11);
        }

        @Override // hj0.h
        public h z() {
            if (u()) {
                return this;
            }
            hj0.d dVarI = i();
            return dVarI.r() != 0 ? new e(dVarI, this.f77396b, this.f77397c.m(), this.f77398d, this.f77399e) : new e(dVarI, this.f77396b, this.f77397c.m(), this.f77399e);
        }

        e(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
            super(dVar, eVar, eVar2, eVarArr);
            this.f77399e = z11;
        }
    }

    protected h(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
        this(dVar, eVar, eVar2, m(dVar));
    }

    protected static hj0.e[] m(hj0.d dVar) {
        int iR = dVar == null ? 0 : dVar.r();
        if (iR == 0 || iR == 5) {
            return f77394g;
        }
        hj0.e eVarN = dVar.n(hj0.c.f77352b);
        if (iR != 1 && iR != 2) {
            if (iR == 3) {
                return new hj0.e[]{eVarN, eVarN, eVarN};
            }
            if (iR == 4) {
                return new hj0.e[]{eVarN, dVar.o()};
            }
            if (iR != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new hj0.e[]{eVarN};
    }

    public h A() {
        int iJ;
        if (u() || (iJ = j()) == 0 || iJ == 5) {
            return this;
        }
        hj0.e eVarS = s(0);
        return eVarS.h() ? this : B(eVarS.g());
    }

    h B(hj0.e eVar) {
        int iJ = j();
        if (iJ != 1) {
            if (iJ == 2 || iJ == 3 || iJ == 4) {
                hj0.e eVarO = eVar.o();
                return c(eVarO, eVarO.j(eVar));
            }
            if (iJ != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return c(eVar, eVar);
    }

    protected abstract boolean C();

    protected boolean D() {
        BigInteger bigIntegerW;
        return hj0.c.f77352b.equals(this.f77395a.q()) || (bigIntegerW = this.f77395a.w()) == null || hj0.b.l(this, bigIntegerW).u();
    }

    public h E(hj0.e eVar) {
        return u() ? this : i().j(n().j(eVar), o(), p(), this.f77399e);
    }

    public h F(hj0.e eVar) {
        return u() ? this : i().j(n(), o().j(eVar), p(), this.f77399e);
    }

    public abstract h G(h hVar);

    public h H() {
        return K(this);
    }

    public h I(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        h hVarJ = this;
        while (true) {
            i11--;
            if (i11 < 0) {
                return hVarJ;
            }
            hVarJ = hVarJ.J();
        }
    }

    public abstract h J();

    public h K(h hVar) {
        return J().a(hVar);
    }

    public abstract h a(h hVar);

    protected void b() {
        if (!v()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    protected h c(hj0.e eVar, hj0.e eVar2) {
        return i().i(n().j(eVar), o().j(eVar2), this.f77399e);
    }

    protected abstract h d();

    public boolean e(h hVar) {
        h hVarA;
        if (hVar == null) {
            return false;
        }
        hj0.d dVarI = i();
        hj0.d dVarI2 = hVar.i();
        boolean z11 = dVarI == null;
        boolean z12 = dVarI2 == null;
        boolean zU = u();
        boolean zU2 = hVar.u();
        if (zU || zU2) {
            if (zU && zU2) {
                return z11 || z12 || dVarI.m(dVarI2);
            }
            return false;
        }
        if (z11 && z12) {
            hVarA = this;
        } else if (z11) {
            hVar = hVar.A();
            hVarA = this;
        } else if (z12) {
            hVarA = A();
        } else {
            if (!dVarI.m(dVarI2)) {
                return false;
            }
            h[] hVarArr = {this, dVarI.y(hVar)};
            dVarI.z(hVarArr);
            hVarA = hVarArr[0];
            hVar = hVarArr[1];
        }
        return hVarA.q().equals(hVar.q()) && hVarA.r().equals(hVar.r());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return e((h) obj);
        }
        return false;
    }

    public hj0.e f() {
        b();
        return q();
    }

    public hj0.e g() {
        b();
        return r();
    }

    protected abstract boolean h();

    public int hashCode() {
        hj0.d dVarI = i();
        int i11 = dVarI == null ? 0 : ~dVarI.hashCode();
        if (u()) {
            return i11;
        }
        h hVarA = A();
        return (i11 ^ (hVarA.q().hashCode() * 17)) ^ (hVarA.r().hashCode() * InputDeviceCompat.SOURCE_KEYBOARD);
    }

    public hj0.d i() {
        return this.f77395a;
    }

    protected int j() {
        hj0.d dVar = this.f77395a;
        if (dVar == null) {
            return 0;
        }
        return dVar.r();
    }

    public final h k() {
        return A().d();
    }

    public byte[] l(boolean z11) {
        if (u()) {
            return new byte[1];
        }
        h hVarA = A();
        byte[] bArrE = hVarA.q().e();
        if (z11) {
            byte[] bArr = new byte[bArrE.length + 1];
            bArr[0] = (byte) (hVarA.h() ? 3 : 2);
            System.arraycopy(bArrE, 0, bArr, 1, bArrE.length);
            return bArr;
        }
        byte[] bArrE2 = hVarA.r().e();
        byte[] bArr2 = new byte[bArrE.length + bArrE2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(bArrE, 0, bArr2, 1, bArrE.length);
        System.arraycopy(bArrE2, 0, bArr2, bArrE.length + 1, bArrE2.length);
        return bArr2;
    }

    public final hj0.e n() {
        return this.f77396b;
    }

    public final hj0.e o() {
        return this.f77397c;
    }

    protected final hj0.e[] p() {
        return this.f77398d;
    }

    public hj0.e q() {
        return this.f77396b;
    }

    public hj0.e r() {
        return this.f77397c;
    }

    public hj0.e s(int i11) {
        if (i11 >= 0) {
            hj0.e[] eVarArr = this.f77398d;
            if (i11 < eVarArr.length) {
                return eVarArr[i11];
            }
        }
        return null;
    }

    boolean t(boolean z11, boolean z12) {
        if (u()) {
            return true;
        }
        return !((t) i().B(this, "bc_validity", new a(z11, z12))).b();
    }

    public String toString() {
        if (u()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(n());
        stringBuffer.append(StringUtil.COMMA);
        stringBuffer.append(o());
        for (int i11 = 0; i11 < this.f77398d.length; i11++) {
            stringBuffer.append(StringUtil.COMMA);
            stringBuffer.append(this.f77398d[i11]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public boolean u() {
        if (this.f77396b != null && this.f77397c != null) {
            hj0.e[] eVarArr = this.f77398d;
            if (eVarArr.length <= 0 || !eVarArr[0].i()) {
                return false;
            }
        }
        return true;
    }

    public boolean v() {
        int iJ = j();
        return iJ == 0 || iJ == 5 || u() || this.f77398d[0].h();
    }

    public boolean w() {
        return t(false, true);
    }

    boolean x() {
        return t(false, false);
    }

    public h y(BigInteger bigInteger) {
        return i().v().a(this, bigInteger);
    }

    public abstract h z();

    protected h(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr) {
        this.f77400f = null;
        this.f77395a = dVar;
        this.f77396b = eVar;
        this.f77397c = eVar2;
        this.f77398d = eVarArr;
    }
}
