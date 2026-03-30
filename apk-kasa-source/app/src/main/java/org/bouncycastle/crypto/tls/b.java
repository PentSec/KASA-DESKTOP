package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends e implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected h0 f85049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected j0 f85050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Vector f85051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int[] f85052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected short[] f85053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected short[] f85054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f85055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected short f85056h;

    public b(h0 h0Var) {
        this.f85049a = h0Var;
    }

    protected boolean A(Integer num, byte[] bArr) throws IOException {
        int iIntValue = num.intValue();
        if (iIntValue == 10) {
            q0.w(bArr);
            return true;
        }
        if (iIntValue != 11) {
            return false;
        }
        q0.x(bArr);
        return true;
    }

    protected void B(Hashtable hashtable, Integer num) throws IOException {
        byte[] bArrB = i1.B(hashtable, num);
        if (bArrB != null && !A(num, bArrB)) {
            throw new TlsFatalAlert((short) 47);
        }
    }

    public w C() {
        return w.f85202d;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public w a() {
        return w.f85204f;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void b(short s11) {
        this.f85056h = s11;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public short[] f() {
        return new short[]{0};
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public f1 g() {
        return null;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void j(int i11) {
        this.f85055g = i11;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public Hashtable l() throws IOException {
        Hashtable hashtableD = null;
        if (i1.K(this.f85050b.a())) {
            this.f85051c = i1.z();
            hashtableD = r0.d(null);
            i1.c(hashtableD, this.f85051c);
        }
        if (!q0.e(c())) {
            return hashtableD;
        }
        this.f85052d = new int[]{23, 24};
        this.f85053e = new short[]{0, 1, 2};
        Hashtable hashtableD2 = r0.d(hashtableD);
        q0.a(hashtableD2, this.f85052d);
        q0.b(hashtableD2, this.f85053e);
        return hashtableD2;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public boolean m() {
        return false;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public Vector n() throws IOException {
        return null;
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void o(j0 j0Var) {
        this.f85050b = j0Var;
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public m0 p() throws IOException {
        if (this.f85056h == 0) {
            return new x0();
        }
        throw new TlsFatalAlert((short) 80);
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void q(Hashtable hashtable) throws IOException {
        if (hashtable != null) {
            B(hashtable, i1.f85149e);
            B(hashtable, q0.f85178a);
            if (q0.q(this.f85055g)) {
                this.f85054f = q0.o(hashtable);
            } else {
                B(hashtable, q0.f85179b);
            }
            B(hashtable, r0.f85185e);
        }
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public w s() {
        return a();
    }

    @Override // org.bouncycastle.crypto.tls.c1
    public g0 t() throws IOException {
        return this.f85049a.a(this.f85050b, i1.A(this.f85055g), i1.E(this.f85055g));
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void u(w wVar) throws IOException {
        if (!C().h(wVar)) {
            throw new TlsFatalAlert((short) 70);
        }
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void w(Vector vector) throws IOException {
        if (vector != null) {
            throw new TlsFatalAlert((short) 10);
        }
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void h(byte[] bArr) {
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public void k(u uVar) throws IOException {
    }
}
