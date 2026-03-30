package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.crypto.tls.d1;

/* JADX INFO: loaded from: classes8.dex */
public class l0 extends d1 {
    protected i0 E;
    k0 F;
    protected byte[] G;
    protected u0 H;
    protected j I;
    protected i J;

    public l0(InputStream inputStream, OutputStream outputStream, SecureRandom secureRandom) {
        super(inputStream, outputStream, secureRandom);
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
    }

    @Override // org.bouncycastle.crypto.tls.d1
    protected void A(short s11, ByteArrayInputStream byteArrayInputStream) throws IOException {
        if (this.f85117w) {
            if (s11 != 20 || this.f85116v != 2) {
                throw new TlsFatalAlert((short) 10);
            }
            F(byteArrayInputStream);
            this.f85116v = (short) 15;
            R();
            S();
            this.f85116v = (short) 13;
            h();
            return;
        }
        if (s11 == 0) {
            d1.c(byteArrayInputStream);
            if (this.f85116v == 16) {
                O();
                return;
            }
            return;
        }
        if (s11 == 2) {
            if (this.f85116v != 1) {
                throw new TlsFatalAlert((short) 10);
            }
            c0(byteArrayInputStream);
            this.f85116v = (short) 2;
            this.f85098d.m();
            b();
            if (this.f85117w) {
                this.f85110p.f85248f = org.bouncycastle.util.a.g(this.f85109o.e());
                this.f85098d.s(t().p(), t().t());
                return;
            } else {
                B();
                byte[] bArr = this.G;
                if (bArr.length > 0) {
                    this.f85108n = new g1(bArr, null);
                    return;
                }
                return;
            }
        }
        if (s11 == 4) {
            if (this.f85116v != 13) {
                throw new TlsFatalAlert((short) 10);
            }
            if (!this.A) {
                throw new TlsFatalAlert((short) 10);
            }
            B();
            b0(byteArrayInputStream);
            this.f85116v = (short) 14;
            return;
        }
        if (s11 == 20) {
            short s12 = this.f85116v;
            if (s12 != 13) {
                if (s12 != 14) {
                    throw new TlsFatalAlert((short) 10);
                }
            } else if (this.A) {
                throw new TlsFatalAlert((short) 10);
            }
            F(byteArrayInputStream);
            this.f85116v = (short) 15;
            h();
            return;
        }
        if (s11 == 22) {
            if (this.f85116v != 4) {
                throw new TlsFatalAlert((short) 10);
            }
            if (!this.f85120z) {
                throw new TlsFatalAlert((short) 10);
            }
            this.I = j.b(byteArrayInputStream);
            d1.c(byteArrayInputStream);
            this.f85116v = (short) 5;
            return;
        }
        if (s11 == 23) {
            if (this.f85116v != 2) {
                throw new TlsFatalAlert((short) 10);
            }
            a0(d1.N(byteArrayInputStream));
            return;
        }
        switch (s11) {
            case 11:
                short s13 = this.f85116v;
                if (s13 == 2) {
                    a0(null);
                } else if (s13 != 3) {
                    throw new TlsFatalAlert((short) 10);
                }
                this.f85111q = h.c(byteArrayInputStream);
                d1.c(byteArrayInputStream);
                h hVar = this.f85111q;
                if (hVar == null || hVar.b()) {
                    this.f85120z = false;
                }
                this.H.d(this.f85111q);
                this.E.i();
                throw null;
            case 12:
                short s14 = this.f85116v;
                if (s14 != 2) {
                    if (s14 != 3) {
                        if (s14 != 4 && s14 != 5) {
                            throw new TlsFatalAlert((short) 10);
                        }
                    }
                    this.H.g(byteArrayInputStream);
                    d1.c(byteArrayInputStream);
                    this.f85116v = (short) 6;
                    return;
                }
                a0(null);
                this.H.f();
                this.H.g(byteArrayInputStream);
                d1.c(byteArrayInputStream);
                this.f85116v = (short) 6;
                return;
            case 13:
                short s15 = this.f85116v;
                if (s15 == 4 || s15 == 5) {
                    this.H.h();
                } else if (s15 != 6) {
                    throw new TlsFatalAlert((short) 10);
                }
                throw new TlsFatalAlert((short) 40);
            case 14:
                switch (this.f85116v) {
                    case 2:
                        a0(null);
                    case 3:
                        this.H.f();
                    case 4:
                    case 5:
                        this.H.h();
                    case 6:
                    case 7:
                        d1.c(byteArrayInputStream);
                        this.f85116v = (short) 8;
                        this.f85098d.h().j();
                        Vector vectorN = this.E.n();
                        if (vectorN != null) {
                            T(vectorN);
                        }
                        this.f85116v = (short) 9;
                        if (this.J != null) {
                            throw null;
                        }
                        this.H.b();
                        this.f85116v = (short) 10;
                        e0();
                        this.f85116v = (short) 11;
                        if (i1.J(n())) {
                            d1.l(n(), this.H);
                        }
                        s0 s0VarN = this.f85098d.n();
                        this.f85110p.f85251i = d1.p(n(), s0VarN, null);
                        if (!i1.J(n())) {
                            d1.l(n(), this.H);
                        }
                        this.f85098d.s(t().p(), t().t());
                        R();
                        S();
                        this.f85116v = (short) 13;
                        return;
                    default:
                        throw new TlsFatalAlert((short) 10);
                }
                break;
            default:
                throw new TlsFatalAlert((short) 10);
        }
    }

    public void Z(i0 i0Var) throws IOException {
        a0 a0VarC;
        if (i0Var == null) {
            throw new IllegalArgumentException("'tlsClient' cannot be null");
        }
        if (this.E != null) {
            throw new IllegalStateException("'connect' can only be called once");
        }
        this.E = i0Var;
        z zVar = new z();
        this.f85110p = zVar;
        zVar.f85243a = 1;
        this.F = new k0(this.f85099e, this.f85110p);
        this.f85110p.f85249g = d1.i(i0Var.z(), this.F.d());
        this.E.o(this.F);
        this.f85098d.l(this.F);
        f1 f1VarG = i0Var.g();
        if (f1VarG != null && f1VarG.b() && (a0VarC = f1VarG.c()) != null && a0VarC.f()) {
            this.f85108n = f1VarG;
            this.f85109o = a0VarC;
        }
        d0();
        this.f85116v = (short) 1;
        d();
    }

    protected void a0(Vector vector) throws IOException {
        this.E.w(vector);
        this.f85116v = (short) 3;
        u0 u0VarR = this.E.r();
        this.H = u0VarR;
        u0VarR.a(n());
    }

    protected void b0(ByteArrayInputStream byteArrayInputStream) throws IOException {
        u uVarA = u.a(byteArrayInputStream);
        d1.c(byteArrayInputStream);
        this.E.k(uVarA);
    }

    protected void c0(ByteArrayInputStream byteArrayInputStream) throws IOException {
        f1 f1Var;
        w wVarK0 = i1.k0(byteArrayInputStream);
        if (wVarK0.g()) {
            throw new TlsFatalAlert((short) 47);
        }
        if (!wVarK0.a(this.f85098d.k())) {
            throw new TlsFatalAlert((short) 47);
        }
        if (!wVarK0.h(n().a())) {
            throw new TlsFatalAlert((short) 47);
        }
        this.f85098d.u(wVarK0);
        o().i(wVarK0);
        this.E.u(wVarK0);
        this.f85110p.f85250h = i1.X(32, byteArrayInputStream);
        byte[] bArrA0 = i1.a0(byteArrayInputStream);
        this.G = bArrA0;
        if (bArrA0.length > 32) {
            throw new TlsFatalAlert((short) 47);
        }
        this.E.h(bArrA0);
        byte[] bArr = this.G;
        boolean z11 = false;
        this.f85117w = bArr.length > 0 && (f1Var = this.f85108n) != null && org.bouncycastle.util.a.c(bArr, f1Var.a());
        int iB0 = i1.b0(byteArrayInputStream);
        if (!org.bouncycastle.util.a.p(this.f85112r, iB0) || iB0 == 0 || l.a(iB0) || !i1.P(iB0, n().b())) {
            throw new TlsFatalAlert((short) 47);
        }
        this.E.j(iB0);
        short sH0 = i1.h0(byteArrayInputStream);
        if (!org.bouncycastle.util.a.q(this.f85113s, sH0)) {
            throw new TlsFatalAlert((short) 47);
        }
        this.E.b(sH0);
        this.f85115u = d1.M(byteArrayInputStream);
        this.f85110p.f85257o = !i1.J(this.F) && r0.g(this.f85115u);
        if (!this.f85110p.l() && (this.f85117w || this.E.y())) {
            throw new TlsFatalAlert((short) 40);
        }
        Hashtable hashtable = this.f85115u;
        if (hashtable != null) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                Integer num = (Integer) enumerationKeys.nextElement();
                if (!num.equals(d1.C) && i1.B(this.f85114t, num) == null) {
                    throw new TlsFatalAlert((short) 110);
                }
            }
        }
        byte[] bArrB = i1.B(this.f85115u, d1.C);
        if (bArrB != null) {
            this.f85119y = true;
            if (!org.bouncycastle.util.a.o(bArrB, d1.j(i1.f85145a))) {
                throw new TlsFatalAlert((short) 40);
            }
        }
        this.E.d(this.f85119y);
        Hashtable hashtable2 = this.f85114t;
        Hashtable hashtableG = this.f85115u;
        if (this.f85117w) {
            if (iB0 != this.f85109o.c() || sH0 != this.f85109o.d()) {
                throw new TlsFatalAlert((short) 47);
            }
            hashtableG = this.f85109o.g();
            hashtable2 = null;
        }
        z zVar = this.f85110p;
        zVar.f85244b = iB0;
        zVar.f85245c = sH0;
        if (hashtableG != null && !hashtableG.isEmpty()) {
            boolean zF = r0.f(hashtableG);
            if (zF && !i1.I(iB0)) {
                throw new TlsFatalAlert((short) 47);
            }
            z zVar2 = this.f85110p;
            zVar2.f85256n = zF;
            zVar2.f85254l = H(hashtable2, hashtableG, (short) 47);
            this.f85110p.f85255m = r0.h(hashtableG);
            this.f85120z = !this.f85117w && i1.G(hashtableG, r0.f85187g, (short) 47);
            if (!this.f85117w && i1.G(hashtableG, d1.D, (short) 47)) {
                z11 = true;
            }
            this.A = z11;
        }
        if (hashtable2 != null) {
            this.E.q(hashtableG);
        }
        this.f85110p.f85246d = d1.s(n(), this.f85110p.b());
        this.f85110p.f85247e = 12;
    }

    protected void d0() throws IOException {
        byte[] bArrA;
        a0 a0Var;
        this.f85098d.u(this.E.s());
        w wVarA = this.E.a();
        if (wVarA.g()) {
            throw new TlsFatalAlert((short) 80);
        }
        o().g(wVarA);
        byte[] bArr = i1.f85145a;
        f1 f1Var = this.f85108n;
        if (f1Var == null || (bArrA = f1Var.a()) == null || bArrA.length > 32) {
            bArrA = bArr;
        }
        boolean zM = this.E.m();
        this.f85112r = this.E.c();
        this.f85113s = this.E.f();
        if (bArrA.length <= 0 || (a0Var = this.f85109o) == null || (a0Var.f() && org.bouncycastle.util.a.p(this.f85112r, this.f85109o.c()) && org.bouncycastle.util.a.q(this.f85113s, this.f85109o.d()))) {
            bArr = bArrA;
        }
        this.f85114t = r0.d(this.E.l());
        if (!wVarA.i()) {
            r0.a(this.f85114t);
        }
        d1.a aVar = new d1.a(this, (short) 1);
        i1.K0(wVarA, aVar);
        aVar.write(this.f85110p.c());
        i1.s0(bArr, aVar);
        boolean z11 = i1.B(this.f85114t, d1.C) == null;
        boolean z12 = !org.bouncycastle.util.a.p(this.f85112r, 255);
        if (z11 && z12) {
            this.f85112r = org.bouncycastle.util.a.a(this.f85112r, 255);
        }
        if (zM && !org.bouncycastle.util.a.p(this.f85112r, 22016)) {
            this.f85112r = org.bouncycastle.util.a.a(this.f85112r, 22016);
        }
        i1.x0(this.f85112r, aVar);
        i1.I0(this.f85113s, aVar);
        d1.V(aVar, this.f85114t);
        aVar.a();
    }

    protected void e0() throws IOException {
        d1.a aVar = new d1.a(this, (short) 16);
        this.H.c(aVar);
        aVar.a();
    }

    @Override // org.bouncycastle.crypto.tls.d1
    protected void f() {
        super.f();
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
    }

    @Override // org.bouncycastle.crypto.tls.d1
    protected n0 n() {
        return this.F;
    }

    @Override // org.bouncycastle.crypto.tls.d1
    c o() {
        return this.F;
    }

    @Override // org.bouncycastle.crypto.tls.d1
    protected c1 t() {
        return this.E;
    }
}
