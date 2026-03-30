package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class b1 extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected z0 f85059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected p0 f85060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected vi0.e f85061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int[] f85062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected short[] f85063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected short[] f85064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected byte[] f85065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected byte[] f85066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected vi0.f f85067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected vi0.g f85068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected vi0.s f85069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected vi0.t f85070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected vi0.b f85071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected vi0.j0 f85072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected byte[] f85073r;

    public b1(int i11, Vector vector, z0 z0Var, a1 a1Var, p0 p0Var, vi0.e eVar, int[] iArr, short[] sArr, short[] sArr2) {
        super(i11, vector);
        this.f85065j = null;
        this.f85066k = null;
        this.f85067l = null;
        this.f85068m = null;
        this.f85069n = null;
        this.f85070o = null;
        this.f85071p = null;
        this.f85072q = null;
        if (i11 != 24) {
            switch (i11) {
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException("unsupported key exchange algorithm");
            }
        }
        this.f85059d = z0Var;
        this.f85060e = p0Var;
        this.f85061f = eVar;
        this.f85062g = iArr;
        this.f85063h = sArr;
        this.f85064i = sArr2;
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public void c(OutputStream outputStream) throws IOException {
        byte[] bArr = this.f85065j;
        if (bArr == null) {
            this.f85059d.b();
        } else {
            this.f85059d.c(bArr);
        }
        byte[] bArrA = this.f85059d.a();
        if (bArrA == null) {
            throw new TlsFatalAlert((short) 80);
        }
        byte[] bArrD = this.f85059d.d();
        this.f85066k = bArrD;
        if (bArrD == null) {
            throw new TlsFatalAlert((short) 80);
        }
        i1.q0(bArrA, outputStream);
        this.f85086c.e().f85252j = org.bouncycastle.util.a.g(bArrA);
        int i11 = this.f85084a;
        if (i11 == 14) {
            this.f85067l = o0.e(this.f85086c.c(), this.f85061f, outputStream);
        } else if (i11 == 24) {
            this.f85069n = q0.l(this.f85086c.c(), this.f85064i, this.f85070o.b(), outputStream);
        } else if (i11 == 15) {
            this.f85073r = e1.a(this.f85086c, this.f85072q, outputStream);
        }
    }

    @Override // org.bouncycastle.crypto.tls.d, org.bouncycastle.crypto.tls.u0
    public void d(h hVar) throws IOException {
        if (this.f85084a != 15) {
            throw new TlsFatalAlert((short) 10);
        }
        if (hVar.b()) {
            throw new TlsFatalAlert((short) 42);
        }
        ii0.h hVarA = hVar.a(0);
        try {
            vi0.b bVarB = xi0.c.b(hVarA.o());
            this.f85071p = bVarB;
            if (bVarB.a()) {
                throw new TlsFatalAlert((short) 80);
            }
            this.f85072q = k((vi0.j0) this.f85071p);
            i1.n0(hVarA, 32);
            super.d(hVar);
        } catch (RuntimeException e11) {
            throw new TlsFatalAlert((short) 43, e11);
        }
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public byte[] e() throws IOException {
        byte[] bArrJ = j(this.f85066k.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArrJ.length + 4 + this.f85066k.length);
        i1.q0(bArrJ, byteArrayOutputStream);
        i1.q0(this.f85066k, byteArrayOutputStream);
        org.bouncycastle.util.a.u(this.f85066k, (byte) 0);
        this.f85066k = null;
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public void f() throws IOException {
        if (this.f85084a == 15) {
            throw new TlsFatalAlert((short) 10);
        }
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public void g(InputStream inputStream) throws IOException {
        this.f85065j = i1.Y(inputStream);
        int i11 = this.f85084a;
        if (i11 == 14) {
            this.f85061f = o0.h(this.f85060e, inputStream);
            this.f85068m = new vi0.g(o0.f(inputStream), this.f85061f);
        } else if (i11 == 24) {
            this.f85070o = q0.z(q0.j(this.f85063h, q0.v(this.f85062g, this.f85063h, inputStream), i1.a0(inputStream)));
        }
    }

    @Override // org.bouncycastle.crypto.tls.d
    public boolean i() {
        int i11 = this.f85084a;
        return i11 == 14 || i11 == 24;
    }

    protected byte[] j(int i11) throws IOException {
        int i12 = this.f85084a;
        if (i12 == 14) {
            vi0.f fVar = this.f85067l;
            if (fVar != null) {
                return o0.a(this.f85068m, fVar);
            }
            throw new TlsFatalAlert((short) 80);
        }
        if (i12 != 24) {
            return i12 == 15 ? this.f85073r : new byte[i11];
        }
        vi0.s sVar = this.f85069n;
        if (sVar != null) {
            return q0.c(this.f85070o, sVar);
        }
        throw new TlsFatalAlert((short) 80);
    }

    protected vi0.j0 k(vi0.j0 j0Var) throws IOException {
        if (j0Var.b().isProbablePrime(2)) {
            return j0Var;
        }
        throw new TlsFatalAlert((short) 47);
    }
}
