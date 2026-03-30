package kj0;

import hj0.h;

/* JADX INFO: loaded from: classes8.dex */
public class v2 extends h.b {
    public v2(hj0.d dVar, hj0.e eVar, hj0.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // hj0.h
    public hj0.h J() {
        long[] jArr;
        if (u()) {
            return this;
        }
        hj0.d dVarI = i();
        r2 r2Var = (r2) this.f77396b;
        if (r2Var.i()) {
            return dVarI.u();
        }
        r2 r2Var2 = (r2) this.f77397c;
        r2 r2Var3 = (r2) this.f77398d[0];
        long[] jArrB = pj0.l.b();
        long[] jArrB2 = pj0.l.b();
        long[] jArrP = r2Var3.h() ? null : q2.p(r2Var3.f81006g);
        long[] jArr2 = r2Var2.f81006g;
        if (jArrP == null) {
            jArr = r2Var3.f81006g;
        } else {
            q2.n(jArr2, jArrP, jArrB);
            q2.t(r2Var3.f81006g, jArrB2);
            jArr2 = jArrB;
            jArr = jArrB2;
        }
        long[] jArrB3 = pj0.l.b();
        q2.t(r2Var2.f81006g, jArrB3);
        q2.d(jArr2, jArr, jArrB3);
        if (pj0.l.g(jArrB3)) {
            return new v2(dVarI, new r2(jArrB3), u2.f81028l, this.f77399e);
        }
        long[] jArrC = pj0.l.c();
        q2.m(jArrB3, jArr2, jArrC);
        r2 r2Var4 = new r2(jArrB);
        q2.t(jArrB3, r2Var4.f81006g);
        r2 r2Var5 = new r2(jArrB3);
        if (jArrP != null) {
            long[] jArr3 = r2Var5.f81006g;
            q2.l(jArr3, jArr, jArr3);
        }
        long[] jArr4 = r2Var.f81006g;
        if (jArrP != null) {
            q2.n(jArr4, jArrP, jArrB2);
            jArr4 = jArrB2;
        }
        q2.u(jArr4, jArrC);
        q2.q(jArrC, jArrB2);
        q2.d(r2Var4.f81006g, r2Var5.f81006g, jArrB2);
        return new v2(dVarI, r2Var4, new r2(jArrB2), new hj0.e[]{r2Var5}, this.f77399e);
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
        r2 r2Var = (r2) this.f77396b;
        if (r2Var.i()) {
            return hVar;
        }
        r2 r2Var2 = (r2) hVar.n();
        r2 r2Var3 = (r2) hVar.s(0);
        if (r2Var2.i() || !r2Var3.h()) {
            return J().a(hVar);
        }
        r2 r2Var4 = (r2) this.f77397c;
        r2 r2Var5 = (r2) this.f77398d[0];
        r2 r2Var6 = (r2) hVar.o();
        long[] jArrB = pj0.l.b();
        long[] jArrB2 = pj0.l.b();
        long[] jArrB3 = pj0.l.b();
        long[] jArrB4 = pj0.l.b();
        q2.t(r2Var.f81006g, jArrB);
        q2.t(r2Var4.f81006g, jArrB2);
        q2.t(r2Var5.f81006g, jArrB3);
        q2.l(r2Var4.f81006g, r2Var5.f81006g, jArrB4);
        q2.d(jArrB3, jArrB2, jArrB4);
        long[] jArrP = q2.p(jArrB3);
        q2.n(r2Var6.f81006g, jArrP, jArrB3);
        q2.b(jArrB3, jArrB2, jArrB3);
        long[] jArrC = pj0.l.c();
        q2.m(jArrB3, jArrB4, jArrC);
        q2.o(jArrB, jArrP, jArrC);
        q2.q(jArrC, jArrB3);
        q2.n(r2Var2.f81006g, jArrP, jArrB);
        q2.b(jArrB, jArrB4, jArrB2);
        q2.t(jArrB2, jArrB2);
        if (pj0.l.g(jArrB2)) {
            return pj0.l.g(jArrB3) ? hVar.J() : dVarI.u();
        }
        if (pj0.l.g(jArrB3)) {
            return new v2(dVarI, new r2(jArrB3), u2.f81028l, this.f77399e);
        }
        r2 r2Var7 = new r2();
        q2.t(jArrB3, r2Var7.f81006g);
        long[] jArr = r2Var7.f81006g;
        q2.l(jArr, jArrB, jArr);
        r2 r2Var8 = new r2(jArrB);
        q2.l(jArrB3, jArrB2, r2Var8.f81006g);
        long[] jArr2 = r2Var8.f81006g;
        q2.n(jArr2, jArrP, jArr2);
        r2 r2Var9 = new r2(jArrB2);
        q2.b(jArrB3, jArrB2, r2Var9.f81006g);
        long[] jArr3 = r2Var9.f81006g;
        q2.t(jArr3, jArr3);
        pj0.m.T(18, jArrC);
        q2.m(r2Var9.f81006g, jArrB4, jArrC);
        q2.f(r2Var6.f81006g, jArrB4);
        q2.m(jArrB4, r2Var8.f81006g, jArrC);
        q2.q(jArrC, r2Var9.f81006g);
        return new v2(dVarI, r2Var7, r2Var9, new hj0.e[]{r2Var8}, this.f77399e);
    }

    @Override // hj0.h
    public hj0.h a(hj0.h hVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3;
        if (u()) {
            return hVar;
        }
        if (hVar.u()) {
            return this;
        }
        hj0.d dVarI = i();
        r2 r2Var4 = (r2) this.f77396b;
        r2 r2Var5 = (r2) hVar.n();
        if (r2Var4.i()) {
            return r2Var5.i() ? dVarI.u() : hVar.a(this);
        }
        r2 r2Var6 = (r2) this.f77397c;
        r2 r2Var7 = (r2) this.f77398d[0];
        r2 r2Var8 = (r2) hVar.o();
        r2 r2Var9 = (r2) hVar.s(0);
        long[] jArrB = pj0.l.b();
        long[] jArrB2 = pj0.l.b();
        long[] jArrB3 = pj0.l.b();
        long[] jArrB4 = pj0.l.b();
        long[] jArrP = r2Var7.h() ? null : q2.p(r2Var7.f81006g);
        if (jArrP == null) {
            jArr = r2Var5.f81006g;
            jArr2 = r2Var8.f81006g;
        } else {
            q2.n(r2Var5.f81006g, jArrP, jArrB2);
            q2.n(r2Var8.f81006g, jArrP, jArrB4);
            jArr = jArrB2;
            jArr2 = jArrB4;
        }
        long[] jArrP2 = r2Var9.h() ? null : q2.p(r2Var9.f81006g);
        long[] jArr4 = r2Var4.f81006g;
        if (jArrP2 == null) {
            jArr3 = r2Var6.f81006g;
        } else {
            q2.n(jArr4, jArrP2, jArrB);
            q2.n(r2Var6.f81006g, jArrP2, jArrB3);
            jArr4 = jArrB;
            jArr3 = jArrB3;
        }
        q2.b(jArr3, jArr2, jArrB3);
        q2.b(jArr4, jArr, jArrB4);
        if (pj0.l.g(jArrB4)) {
            return pj0.l.g(jArrB3) ? J() : dVarI.u();
        }
        if (r2Var5.i()) {
            hj0.h hVarA = A();
            r2 r2Var10 = (r2) hVarA.q();
            hj0.e eVarR = hVarA.r();
            hj0.e eVarD = eVarR.a(r2Var8).d(r2Var10);
            r2Var = (r2) eVarD.o().a(eVarD).a(r2Var10).b();
            if (r2Var.i()) {
                return new v2(dVarI, r2Var, u2.f81028l, this.f77399e);
            }
            r2 r2Var11 = (r2) eVarD.j(r2Var10.a(r2Var)).a(r2Var).a(eVarR).d(r2Var).a(r2Var);
            r2Var3 = (r2) dVarI.n(hj0.c.f77352b);
            r2Var2 = r2Var11;
        } else {
            q2.t(jArrB4, jArrB4);
            long[] jArrP3 = q2.p(jArrB3);
            q2.n(jArr4, jArrP3, jArrB);
            q2.n(jArr, jArrP3, jArrB2);
            r2 r2Var12 = new r2(jArrB);
            q2.l(jArrB, jArrB2, r2Var12.f81006g);
            if (r2Var12.i()) {
                return new v2(dVarI, r2Var12, u2.f81028l, this.f77399e);
            }
            r2 r2Var13 = new r2(jArrB3);
            q2.n(jArrB4, jArrP3, r2Var13.f81006g);
            if (jArrP2 != null) {
                long[] jArr5 = r2Var13.f81006g;
                q2.n(jArr5, jArrP2, jArr5);
            }
            long[] jArrC = pj0.l.c();
            q2.b(jArrB2, jArrB4, jArrB4);
            q2.u(jArrB4, jArrC);
            q2.b(r2Var6.f81006g, r2Var7.f81006g, jArrB4);
            q2.m(jArrB4, r2Var13.f81006g, jArrC);
            r2 r2Var14 = new r2(jArrB4);
            q2.q(jArrC, r2Var14.f81006g);
            if (jArrP != null) {
                long[] jArr6 = r2Var13.f81006g;
                q2.n(jArr6, jArrP, jArr6);
            }
            r2Var = r2Var12;
            r2Var2 = r2Var14;
            r2Var3 = r2Var13;
        }
        return new v2(dVarI, r2Var, r2Var2, new hj0.e[]{r2Var3}, this.f77399e);
    }

    @Override // hj0.h
    protected hj0.h d() {
        return new v2(null, f(), g());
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
        return new v2(this.f77395a, eVar, eVar2.a(eVar3), new hj0.e[]{eVar3}, this.f77399e);
    }

    public v2(hj0.d dVar, hj0.e eVar, hj0.e eVar2, boolean z11) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f77399e = z11;
    }

    v2(hj0.d dVar, hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f77399e = z11;
    }
}
