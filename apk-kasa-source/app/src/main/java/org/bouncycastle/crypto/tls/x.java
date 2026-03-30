package org.bouncycastle.crypto.tls;

import androidx.core.view.InputDeviceCompat;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
class x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f85212u = 16384;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d1 f85213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f85214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OutputStream f85215c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m0 f85217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m0 f85218f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f85222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f85223k;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f85230r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f85231s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f85232t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m0 f85216d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g0 f85219g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g0 f85220h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g0 f85221i = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteArrayOutputStream f85224l = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private s0 f85225m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private hk0.a f85226n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private w f85227o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w f85228p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f85229q = true;

    class a extends hk0.a {
        a() {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            x.this.f85225m.update(bArr, i11, i12);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f85234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f85235b;

        private b() {
            this.f85234a = 0L;
            this.f85235b = false;
        }

        synchronized long a(short s11) throws TlsFatalAlert {
            long j11;
            if (this.f85235b) {
                throw new TlsFatalAlert(s11);
            }
            j11 = this.f85234a;
            long j12 = 1 + j11;
            this.f85234a = j12;
            if (j12 == 0) {
                this.f85235b = true;
            }
            return j11;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    x(d1 d1Var, InputStream inputStream, OutputStream outputStream) {
        a aVar = null;
        this.f85217e = null;
        this.f85218f = null;
        this.f85222j = new b(aVar);
        this.f85223k = new b(aVar);
        this.f85213a = d1Var;
        this.f85214b = inputStream;
        this.f85215c = outputStream;
        x0 x0Var = new x0();
        this.f85217e = x0Var;
        this.f85218f = x0Var;
    }

    private static void b(int i11, int i12, short s11) throws IOException {
        if (i11 > i12) {
            throw new TlsFatalAlert(s11);
        }
    }

    private static void c(short s11, short s12) throws IOException {
        switch (s11) {
            case 20:
            case 21:
            case 22:
            case 23:
                return;
            default:
                throw new TlsFatalAlert(s12);
        }
    }

    private byte[] g() {
        byte[] byteArray = this.f85224l.toByteArray();
        this.f85224l.reset();
        return byteArray;
    }

    byte[] d(short s11, InputStream inputStream, int i11) throws IOException {
        byte[] bArrX = i1.X(i11, inputStream);
        byte[] bArrA = this.f85220h.a(this.f85222j.a((short) 10), s11, bArrX, 0, bArrX.length);
        b(bArrA.length, this.f85231s, (short) 22);
        OutputStream outputStreamA = this.f85217e.a(this.f85224l);
        if (outputStreamA != this.f85224l) {
            outputStreamA.write(bArrA, 0, bArrA.length);
            outputStreamA.flush();
            bArrA = g();
        }
        b(bArrA.length, this.f85230r, (short) 30);
        if (bArrA.length >= 1 || s11 == 23) {
            return bArrA;
        }
        throw new TlsFatalAlert((short) 47);
    }

    void e() throws IOException {
        m0 m0Var = this.f85217e;
        m0 m0Var2 = this.f85216d;
        if (m0Var == m0Var2 && this.f85218f == m0Var2) {
            g0 g0Var = this.f85220h;
            g0 g0Var2 = this.f85219g;
            if (g0Var == g0Var2 && this.f85221i == g0Var2) {
                this.f85216d = null;
                this.f85219g = null;
                return;
            }
        }
        throw new TlsFatalAlert((short) 40);
    }

    void f() throws IOException {
        this.f85215c.flush();
    }

    s0 h() {
        return this.f85225m;
    }

    OutputStream i() {
        return this.f85226n;
    }

    int j() {
        return this.f85230r;
    }

    w k() {
        return this.f85227o;
    }

    void l(n0 n0Var) {
        w0 w0Var = new w0(n0Var);
        this.f85220h = w0Var;
        this.f85221i = w0Var;
        p pVar = new p();
        this.f85225m = pVar;
        pVar.a(n0Var);
        t(f85212u);
    }

    void m() {
        this.f85225m = this.f85225m.e();
    }

    s0 n() {
        s0 s0Var = this.f85225m;
        this.f85225m = s0Var.d();
        return s0Var;
    }

    boolean o() throws IOException {
        byte[] bArrV = i1.V(5, this.f85214b);
        if (bArrV == null) {
            return false;
        }
        short sI0 = i1.i0(bArrV, 0);
        c(sI0, (short) 10);
        if (this.f85229q) {
            w wVarL0 = i1.l0(bArrV, 1);
            w wVar = this.f85227o;
            if (wVar == null) {
                this.f85227o = wVarL0;
            } else if (!wVarL0.a(wVar)) {
                throw new TlsFatalAlert((short) 47);
            }
        } else if ((i1.m0(bArrV, 1) & InputDeviceCompat.SOURCE_ANY) != 768) {
            throw new TlsFatalAlert((short) 47);
        }
        int iC0 = i1.c0(bArrV, 3);
        b(iC0, this.f85232t, (short) 22);
        byte[] bArrD = d(sI0, this.f85214b, iC0);
        this.f85213a.I(sI0, bArrD, 0, bArrD.length);
        return true;
    }

    void p() throws IOException {
        g0 g0Var;
        m0 m0Var = this.f85216d;
        if (m0Var == null || (g0Var = this.f85219g) == null) {
            throw new TlsFatalAlert((short) 40);
        }
        this.f85217e = m0Var;
        this.f85220h = g0Var;
        this.f85222j = new b(null);
    }

    void q() {
        try {
            this.f85214b.close();
        } catch (IOException unused) {
        }
        try {
            this.f85215c.close();
        } catch (IOException unused2) {
        }
    }

    void r() throws IOException {
        g0 g0Var;
        m0 m0Var = this.f85216d;
        if (m0Var == null || (g0Var = this.f85219g) == null) {
            throw new TlsFatalAlert((short) 40);
        }
        this.f85218f = m0Var;
        this.f85221i = g0Var;
        this.f85223k = new b(null);
    }

    void s(m0 m0Var, g0 g0Var) {
        this.f85216d = m0Var;
        this.f85219g = g0Var;
    }

    void t(int i11) {
        this.f85230r = i11;
        int i12 = i11 + 1024;
        this.f85231s = i12;
        this.f85232t = i12 + 1024;
    }

    void u(w wVar) {
        this.f85228p = wVar;
    }

    void v(short s11, byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArrB;
        if (this.f85228p == null) {
            return;
        }
        c(s11, (short) 80);
        b(i12, this.f85230r, (short) 80);
        if (i12 < 1 && s11 != 23) {
            throw new TlsFatalAlert((short) 80);
        }
        OutputStream outputStreamB = this.f85218f.b(this.f85224l);
        long jA = this.f85223k.a((short) 80);
        if (outputStreamB == this.f85224l) {
            bArrB = this.f85221i.b(jA, s11, bArr, i11, i12);
        } else {
            outputStreamB.write(bArr, i11, i12);
            outputStreamB.flush();
            byte[] bArrG = g();
            b(bArrG.length, i12 + 1024, (short) 80);
            bArrB = this.f85221i.b(jA, s11, bArrG, 0, bArrG.length);
        }
        b(bArrB.length, this.f85232t, (short) 80);
        byte[] bArr2 = new byte[bArrB.length + 5];
        i1.F0(s11, bArr2, 0);
        i1.L0(this.f85228p, bArr2, 1);
        i1.u0(bArrB.length, bArr2, 3);
        System.arraycopy(bArrB, 0, bArr2, 5, bArrB.length);
        this.f85215c.write(bArr2);
        this.f85215c.flush();
    }
}
