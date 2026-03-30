package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.crypto.tls.a0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d1 {
    protected static final Integer C = org.bouncycastle.util.d.b(65281);
    protected static final Integer D = org.bouncycastle.util.d.b(35);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    x f85098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected SecureRandom f85099e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f85095a = new g(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f85096b = new g(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f85097c = new g(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t0 f85100f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y0 f85101g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f85102h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f85103i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f85104j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f85105k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile int f85106l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f85107m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected f1 f85108n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected a0 f85109o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected z f85110p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected h f85111q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int[] f85112r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected short[] f85113s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected Hashtable f85114t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected Hashtable f85115u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected short f85116v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f85117w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f85118x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f85119y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f85120z = false;
    protected boolean A = false;
    protected boolean B = true;

    class a extends ByteArrayOutputStream {
        a(d1 d1Var, short s11) throws IOException {
            this(s11, 60);
        }

        void a() throws IOException {
            int i11 = ((ByteArrayOutputStream) this).count - 4;
            i1.j(i11);
            i1.A0(i11, ((ByteArrayOutputStream) this).buf, 1);
            d1.this.W(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count);
            ((ByteArrayOutputStream) this).buf = null;
        }

        a(short s11, int i11) throws IOException {
            super(i11 + 4);
            i1.E0(s11, this);
            ((ByteArrayOutputStream) this).count += 3;
        }
    }

    public d1(InputStream inputStream, OutputStream outputStream, SecureRandom secureRandom) {
        this.f85098d = new x(this, inputStream, outputStream);
        this.f85099e = secureRandom;
    }

    private void C() throws IOException {
        while (this.f85096b.b() >= 2) {
            byte[] bArrI = this.f85096b.i(2, 0);
            u(bArrI[0], bArrI[1]);
        }
    }

    private void E(byte[] bArr, int i11, int i12) throws IOException {
        for (int i13 = 0; i13 < i12; i13++) {
            if (i1.i0(bArr, i11 + i13) != 1) {
                throw new TlsFatalAlert((short) 50);
            }
            if (this.f85118x || this.f85096b.b() > 0 || this.f85097c.b() > 0) {
                throw new TlsFatalAlert((short) 10);
            }
            this.f85098d.p();
            this.f85118x = true;
            w();
        }
    }

    private void G(g gVar) throws IOException {
        while (gVar.b() >= 4) {
            byte[] bArr = new byte[4];
            gVar.e(bArr, 0, 4, 0);
            short sI0 = i1.i0(bArr, 0);
            int iF0 = i1.f0(bArr, 1);
            int i11 = iF0 + 4;
            if (gVar.b() < i11) {
                return;
            }
            if (sI0 != 0) {
                if (20 == sI0) {
                    e(true);
                    n0 n0VarN = n();
                    if (this.f85107m == null && n0VarN.e().e() != null) {
                        this.f85107m = k(!n0VarN.isServer());
                    }
                } else {
                    e(this.f85116v == 16);
                }
                gVar.c(this.f85098d.i(), i11);
            }
            gVar.g(4);
            A(sI0, gVar.f(iF0));
        }
    }

    protected static Hashtable M(ByteArrayInputStream byteArrayInputStream) throws IOException {
        if (byteArrayInputStream.available() < 1) {
            return null;
        }
        byte[] bArrY = i1.Y(byteArrayInputStream);
        c(byteArrayInputStream);
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrY);
        Hashtable hashtable = new Hashtable();
        while (byteArrayInputStream2.available() > 0) {
            if (hashtable.put(org.bouncycastle.util.d.b(i1.b0(byteArrayInputStream2)), i1.Y(byteArrayInputStream2)) != null) {
                throw new TlsFatalAlert((short) 47);
            }
        }
        return hashtable;
    }

    protected static Vector N(ByteArrayInputStream byteArrayInputStream) throws IOException {
        byte[] bArrZ = i1.Z(byteArrayInputStream);
        c(byteArrayInputStream);
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrZ);
        Vector vector = new Vector();
        while (byteArrayInputStream2.available() > 0) {
            vector.addElement(new c0(i1.b0(byteArrayInputStream2), i1.Y(byteArrayInputStream2)));
        }
        return vector;
    }

    protected static void V(OutputStream outputStream, Hashtable hashtable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        X(byteArrayOutputStream, hashtable, true);
        X(byteArrayOutputStream, hashtable, false);
        i1.q0(byteArrayOutputStream.toByteArray(), outputStream);
    }

    protected static void X(OutputStream outputStream, Hashtable hashtable, boolean z11) throws IOException {
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            int iIntValue = num.intValue();
            byte[] bArr = (byte[]) hashtable.get(num);
            if (z11 == (bArr.length == 0)) {
                i1.i(iIntValue);
                i1.t0(iIntValue, outputStream);
                i1.q0(bArr, outputStream);
            }
        }
    }

    protected static void Y(OutputStream outputStream, Vector vector) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 < vector.size(); i11++) {
            c0 c0Var = (c0) vector.elementAt(i11);
            int iB = c0Var.b();
            i1.i(iB);
            i1.t0(iB, byteArrayOutputStream);
            i1.q0(c0Var.a(), byteArrayOutputStream);
        }
        i1.r0(byteArrayOutputStream.toByteArray(), outputStream);
    }

    protected static void c(ByteArrayInputStream byteArrayInputStream) throws IOException {
        if (byteArrayInputStream.available() > 0) {
            throw new TlsFatalAlert((short) 50);
        }
    }

    protected static byte[] i(boolean z11, org.bouncycastle.crypto.prng.g gVar) {
        byte[] bArr = new byte[32];
        gVar.c(bArr);
        if (z11) {
            i1.p0(bArr, 0);
        }
        return bArr;
    }

    protected static byte[] j(byte[] bArr) throws IOException {
        return i1.q(bArr);
    }

    protected static void l(n0 n0Var, u0 u0Var) throws IOException {
        byte[] bArrE = u0Var.e();
        try {
            n0Var.e().f85248f = i1.f(n0Var, bArrE);
        } finally {
            if (bArrE != null) {
                org.bouncycastle.util.a.u(bArrE, (byte) 0);
            }
        }
    }

    protected static byte[] p(n0 n0Var, s0 s0Var, byte[] bArr) {
        org.bouncycastle.crypto.g gVarH = s0Var.h();
        if (bArr != null && i1.J(n0Var)) {
            gVarH.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[gVarH.g()];
        gVarH.doFinal(bArr2, 0);
        return bArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static int s(org.bouncycastle.crypto.tls.n0 r4, int r5) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.d1.s(org.bouncycastle.crypto.tls.n0, int):int");
    }

    protected abstract void A(short s11, ByteArrayInputStream byteArrayInputStream) throws IOException;

    protected void B() {
        a0 a0Var = this.f85109o;
        if (a0Var != null) {
            a0Var.a();
            this.f85109o = null;
        }
        f1 f1Var = this.f85108n;
        if (f1Var != null) {
            f1Var.invalidate();
            this.f85108n = null;
        }
    }

    protected void F(ByteArrayInputStream byteArrayInputStream) throws IOException {
        byte[] bArr = this.f85107m;
        if (bArr == null) {
            throw new TlsFatalAlert((short) 80);
        }
        byte[] bArrX = i1.X(bArr.length, byteArrayInputStream);
        c(byteArrayInputStream);
        if (!org.bouncycastle.util.a.o(this.f85107m, bArrX)) {
            throw new TlsFatalAlert((short) 51);
        }
    }

    protected short H(Hashtable hashtable, Hashtable hashtable2, short s11) throws IOException {
        short sE = r0.e(hashtable2);
        if (sE < 0 || (s.a(sE) && (this.f85117w || sE == r0.e(hashtable)))) {
            return sE;
        }
        throw new TlsFatalAlert(s11);
    }

    protected void I(short s11, byte[] bArr, int i11, int i12) throws IOException {
        switch (s11) {
            case 20:
                E(bArr, i11, i12);
                return;
            case 21:
                this.f85096b.a(bArr, i11, i12);
                C();
                return;
            case 22:
                if (this.f85097c.b() > 0) {
                    this.f85097c.a(bArr, i11, i12);
                    G(this.f85097c);
                    return;
                }
                g gVar = new g(bArr, i11, i12);
                G(gVar);
                int iB = gVar.b();
                if (iB > 0) {
                    this.f85097c.a(bArr, (i11 + i12) - iB, iB);
                    return;
                }
                return;
            case 23:
                if (!this.f85104j) {
                    throw new TlsFatalAlert((short) 10);
                }
                this.f85095a.a(bArr, i11, i12);
                D();
                return;
            default:
                throw new TlsFatalAlert((short) 80);
        }
    }

    protected void J(short s11, String str, Throwable th2) throws IOException {
        t().e((short) 2, s11, str, th2);
        try {
            this.f85098d.v((short) 21, new byte[]{2, (byte) s11}, 0, 2);
        } catch (Exception unused) {
        }
    }

    protected void K(short s11, String str) throws IOException {
        t().e((short) 1, s11, str, null);
        Q((short) 21, new byte[]{1, (byte) s11}, 0, 2);
    }

    protected int L(byte[] bArr, int i11, int i12) throws IOException {
        if (i12 < 1) {
            return 0;
        }
        while (this.f85095a.b() == 0) {
            if (this.f85102h) {
                if (this.f85103i) {
                    throw new IOException("Cannot read application data on failed TLS connection");
                }
                if (this.f85104j) {
                    return -1;
                }
                throw new IllegalStateException("Cannot read application data until initial handshake completed.");
            }
            P();
        }
        int iMin = Math.min(i12, this.f85095a.b());
        this.f85095a.h(bArr, i11, iMin, 0);
        return iMin;
    }

    protected void O() throws IOException {
        if (i1.J(n())) {
            throw new TlsFatalAlert((short) 40);
        }
        K((short) 100, "Renegotiation not supported");
    }

    protected void P() throws IOException {
        try {
            if (this.f85098d.o()) {
                return;
            }
            if (!this.f85104j) {
                throw new TlsFatalAlert((short) 40);
            }
            z();
            throw new TlsNoCloseNotifyException();
        } catch (RuntimeException e11) {
            y((short) 80, "Failed to read record", e11);
            throw new TlsFatalAlert((short) 80, e11);
        } catch (TlsFatalAlert e12) {
            y(e12.getAlertDescription(), "Failed to read record", e12);
            throw e12;
        } catch (TlsFatalAlertReceived e13) {
            throw e13;
        } catch (IOException e14) {
            y((short) 80, "Failed to read record", e14);
            throw e14;
        }
    }

    protected void Q(short s11, byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f85098d.v(s11, bArr, i11, i12);
        } catch (RuntimeException e11) {
            y((short) 80, "Failed to write record", e11);
            throw new TlsFatalAlert((short) 80, e11);
        } catch (TlsFatalAlert e12) {
            y(e12.getAlertDescription(), "Failed to write record", e12);
            throw e12;
        } catch (IOException e13) {
            y((short) 80, "Failed to write record", e13);
            throw e13;
        }
    }

    protected void R() throws IOException {
        Q((short) 20, new byte[]{1}, 0, 1);
        this.f85098d.r();
    }

    protected void S() throws IOException {
        byte[] bArrK = k(n().isServer());
        a aVar = new a((short) 20, bArrK.length);
        aVar.write(bArrK);
        aVar.a();
    }

    protected void T(Vector vector) throws IOException {
        a aVar = new a(this, (short) 23);
        Y(aVar, vector);
        aVar.a();
    }

    protected void U(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f85102h) {
            throw new IOException("Cannot write application data on closed/failed TLS connection");
        }
        while (i12 > 0) {
            if (this.f85105k) {
                int i13 = this.f85106l;
                if (i13 == 1) {
                    Q((short) 23, i1.f85145a, 0, 0);
                } else if (i13 != 2) {
                    Q((short) 23, bArr, i11, 1);
                    i11++;
                    i12--;
                } else {
                    this.f85105k = false;
                    Q((short) 23, i1.f85145a, 0, 0);
                }
            }
            if (i12 > 0) {
                int iMin = Math.min(i12, this.f85098d.j());
                Q((short) 23, bArr, i11, iMin);
                i11 += iMin;
                i12 -= iMin;
            }
        }
    }

    protected void W(byte[] bArr, int i11, int i12) throws IOException {
        if (i12 < 4) {
            throw new TlsFatalAlert((short) 80);
        }
        if (i1.i0(bArr, i11) != 0) {
            this.f85098d.i().write(bArr, i11, i12);
        }
        int i13 = 0;
        do {
            int iMin = Math.min(i12 - i13, this.f85098d.j());
            Q((short) 22, bArr, i11 + i13, iMin);
            i13 += iMin;
        } while (i13 < i12);
    }

    protected int a() {
        return this.f85095a.b();
    }

    protected void b() throws IOException {
        short s11 = this.f85110p.f85254l;
        if (s11 >= 0) {
            if (!s.a(s11)) {
                throw new TlsFatalAlert((short) 80);
            }
            this.f85098d.t(1 << (this.f85110p.f85254l + 8));
        }
    }

    protected void d() throws IOException {
        if (this.B) {
            while (this.f85116v != 16) {
                if (this.f85102h) {
                    throw new TlsFatalAlert((short) 80);
                }
                P();
            }
        }
    }

    protected void e(boolean z11) throws IOException {
        if (z11 != this.f85118x) {
            throw new TlsFatalAlert((short) 10);
        }
    }

    protected void f() {
        byte[] bArr = this.f85107m;
        if (bArr != null) {
            org.bouncycastle.util.a.u(bArr, (byte) 0);
            this.f85107m = null;
        }
        this.f85110p.a();
        this.f85111q = null;
        this.f85112r = null;
        this.f85113s = null;
        this.f85114t = null;
        this.f85115u = null;
        this.f85117w = false;
        this.f85118x = false;
        this.f85119y = false;
        this.f85120z = false;
        this.A = false;
    }

    public void g() throws IOException {
        x(true);
    }

    protected void h() throws IOException {
        try {
            this.f85116v = (short) 16;
            this.f85096b.j();
            this.f85097c.j();
            this.f85098d.e();
            this.f85105k = !i1.M(n());
            if (!this.f85104j) {
                this.f85104j = true;
                if (this.B) {
                    this.f85100f = new t0(this);
                    this.f85101g = new y0(this);
                }
            }
            if (this.f85108n != null) {
                if (this.f85109o == null) {
                    this.f85109o = new a0.b().b(this.f85110p.b()).c(this.f85110p.d()).d(this.f85110p.l()).e(this.f85110p.e()).g(this.f85111q).f(this.f85110p.f()).h(this.f85110p.h()).i(this.f85115u).a();
                    this.f85108n = new g1(this.f85108n.a(), this.f85109o);
                }
                o().h(this.f85108n);
            }
            t().x();
        } finally {
            f();
        }
    }

    protected byte[] k(boolean z11) {
        n0 n0VarN = n();
        return i1.h(n0VarN, z11 ? "server finished" : "client finished", p(n0VarN, this.f85098d.h(), z11 ? i1.f85151g : i1.f85150f));
    }

    protected void m() throws IOException {
        this.f85098d.f();
    }

    protected abstract n0 n();

    abstract c o();

    public InputStream q() {
        if (this.B) {
            return this.f85100f;
        }
        throw new IllegalStateException("Cannot use InputStream in non-blocking mode! Use offerInput() instead.");
    }

    public OutputStream r() {
        if (this.B) {
            return this.f85101g;
        }
        throw new IllegalStateException("Cannot use OutputStream in non-blocking mode! Use offerOutput() instead.");
    }

    protected abstract c1 t();

    protected void u(short s11, short s12) throws IOException {
        t().v(s11, s12);
        if (s11 == 1) {
            v(s12);
        } else {
            z();
            throw new TlsFatalAlertReceived(s12);
        }
    }

    protected void v(short s11) throws IOException {
        if (s11 == 0) {
            if (!this.f85104j) {
                throw new TlsFatalAlert((short) 40);
            }
            x(false);
        }
    }

    protected void x(boolean z11) throws IOException {
        if (this.f85102h) {
            return;
        }
        this.f85102h = true;
        if (z11 && !this.f85104j) {
            K((short) 90, "User canceled handshake");
        }
        K((short) 0, "Connection closed");
        this.f85098d.q();
        if (this.f85104j) {
            return;
        }
        f();
    }

    protected void y(short s11, String str, Throwable th2) throws IOException {
        if (this.f85102h) {
            return;
        }
        J(s11, str, th2);
        z();
    }

    protected void z() {
        this.f85102h = true;
        this.f85103i = true;
        B();
        this.f85098d.q();
        if (this.f85104j) {
            return;
        }
        f();
    }

    private void D() {
    }

    protected void w() throws IOException {
    }
}
