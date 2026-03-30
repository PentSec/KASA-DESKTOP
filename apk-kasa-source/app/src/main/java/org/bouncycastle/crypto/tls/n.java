package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class n extends a {
    @Override // org.bouncycastle.crypto.tls.h0
    public g0 a(n0 n0Var, int i11, int i12) throws IOException {
        if (i11 == 0) {
            return t(n0Var, i12);
        }
        if (i11 == 2) {
            return u(n0Var, 16, i12);
        }
        if (i11 == 103) {
            return o(n0Var, 16, 12);
        }
        if (i11 == 104) {
            return o(n0Var, 32, 12);
        }
        switch (i11) {
            case 7:
                return r(n0Var, i12);
            case 8:
                return g(n0Var, 16, i12);
            case 9:
                return g(n0Var, 32, i12);
            case 10:
                return n(n0Var, 16, 16);
            case 11:
                return n(n0Var, 32, 16);
            case 12:
                return j(n0Var, 16, i12);
            case 13:
                return j(n0Var, 32, i12);
            case 14:
                return x(n0Var, i12);
            case 15:
                return m(n0Var, 16, 16);
            case 16:
                return m(n0Var, 16, 8);
            case 17:
                return m(n0Var, 32, 16);
            case 18:
                return m(n0Var, 32, 8);
            case 19:
                return p(n0Var, 16, 16);
            case 20:
                return p(n0Var, 32, 16);
            case 21:
                return l(n0Var);
            default:
                throw new TlsFatalAlert((short) 80);
        }
    }

    protected si0.a b() {
        return new si0.c(h());
    }

    protected si0.a c() {
        return new si0.d(h());
    }

    protected si0.a d() {
        return new si0.e(h(), h());
    }

    protected si0.a e() {
        return new si0.d(k());
    }

    protected org.bouncycastle.crypto.c f() {
        return new si0.b(h());
    }

    protected f0 g(n0 n0Var, int i11, int i12) throws IOException {
        return new f0(n0Var, f(), f(), s(i12), s(i12), i11);
    }

    protected org.bouncycastle.crypto.c h() {
        return new pi0.a();
    }

    protected org.bouncycastle.crypto.c i() {
        return new si0.b(k());
    }

    protected f0 j(n0 n0Var, int i11, int i12) throws IOException {
        return new f0(n0Var, i(), i(), s(i12), s(i12), i11);
    }

    protected org.bouncycastle.crypto.c k() {
        return new pi0.b();
    }

    protected g0 l(n0 n0Var) throws IOException {
        return new k(n0Var);
    }

    protected d0 m(n0 n0Var, int i11, int i12) throws IOException {
        return new d0(n0Var, b(), b(), i11, i12);
    }

    protected d0 n(n0 n0Var, int i11, int i12) throws IOException {
        return new d0(n0Var, c(), c(), i11, i12);
    }

    protected d0 o(n0 n0Var, int i11, int i12) throws IOException {
        return new d0(n0Var, d(), d(), i11, i12, 2);
    }

    protected d0 p(n0 n0Var, int i11, int i12) throws IOException {
        return new d0(n0Var, e(), e(), i11, i12);
    }

    protected org.bouncycastle.crypto.c q() {
        return new si0.b(new pi0.f());
    }

    protected f0 r(n0 n0Var, int i11) throws IOException {
        return new f0(n0Var, q(), q(), s(i11), s(i11), 24);
    }

    protected org.bouncycastle.crypto.g s(int i11) throws IOException {
        if (i11 == 0) {
            return null;
        }
        if (i11 == 1) {
            return i1.n((short) 1);
        }
        if (i11 == 2) {
            return i1.n((short) 2);
        }
        if (i11 == 3) {
            return i1.n((short) 4);
        }
        if (i11 == 4) {
            return i1.n((short) 5);
        }
        if (i11 == 5) {
            return i1.n((short) 6);
        }
        throw new TlsFatalAlert((short) 80);
    }

    protected w0 t(n0 n0Var, int i11) throws IOException {
        return new w0(n0Var, s(i11), s(i11));
    }

    protected h1 u(n0 n0Var, int i11, int i12) throws IOException {
        return new h1(n0Var, v(), v(), s(i12), s(i12), i11, false);
    }

    protected org.bouncycastle.crypto.m v() {
        return new pi0.g();
    }

    protected org.bouncycastle.crypto.c w() {
        return new si0.b(new pi0.j());
    }

    protected f0 x(n0 n0Var, int i11) throws IOException {
        return new f0(n0Var, w(), w(), s(i11), s(i11), 16);
    }
}
