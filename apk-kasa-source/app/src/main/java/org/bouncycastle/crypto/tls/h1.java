package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class h1 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected org.bouncycastle.crypto.m f85140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected org.bouncycastle.crypto.m f85141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected v0 f85142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected v0 f85143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f85144f;

    public h1(n0 n0Var, org.bouncycastle.crypto.m mVar, org.bouncycastle.crypto.m mVar2, org.bouncycastle.crypto.g gVar, org.bouncycastle.crypto.g gVar2, int i11, boolean z11) throws IOException {
        boolean zIsServer = n0Var.isServer();
        this.f85139a = n0Var;
        this.f85144f = z11;
        this.f85140b = mVar;
        this.f85141c = mVar2;
        int iG = (i11 * 2) + gVar.g() + gVar2.g();
        byte[] bArrD = i1.d(n0Var, iG);
        v0 v0Var = new v0(n0Var, gVar, bArrD, 0, gVar.g());
        int iG2 = gVar.g() + 0;
        v0 v0Var2 = new v0(n0Var, gVar2, bArrD, iG2, gVar2.g());
        int iG3 = iG2 + gVar2.g();
        org.bouncycastle.crypto.e g0Var = new vi0.g0(bArrD, iG3, i11);
        int i12 = iG3 + i11;
        org.bouncycastle.crypto.e g0Var2 = new vi0.g0(bArrD, i12, i11);
        if (i12 + i11 != iG) {
            throw new TlsFatalAlert((short) 80);
        }
        if (zIsServer) {
            this.f85142d = v0Var2;
            this.f85143e = v0Var;
            this.f85140b = mVar2;
            this.f85141c = mVar;
            g0Var2 = g0Var;
            g0Var = g0Var2;
        } else {
            this.f85142d = v0Var;
            this.f85143e = v0Var2;
            this.f85140b = mVar;
            this.f85141c = mVar2;
        }
        if (z11) {
            byte[] bArr = new byte[8];
            vi0.h0 h0Var = new vi0.h0(g0Var, bArr);
            g0Var2 = new vi0.h0(g0Var2, bArr);
            g0Var = h0Var;
        }
        this.f85140b.a(true, g0Var);
        this.f85141c.a(false, g0Var2);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        if (this.f85144f) {
            d(this.f85141c, false, j11);
        }
        int iD = this.f85143e.d();
        if (i12 < iD) {
            throw new TlsFatalAlert((short) 50);
        }
        int i13 = i12 - iD;
        byte[] bArr2 = new byte[i12];
        this.f85141c.c(bArr, i11, i12, bArr2, 0);
        c(j11, s11, bArr2, i13, i12, bArr2, 0, i13);
        return org.bouncycastle.util.a.s(bArr2, 0, i13);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12) {
        if (this.f85144f) {
            d(this.f85140b, true, j11);
        }
        byte[] bArr2 = new byte[i12 + this.f85142d.d()];
        this.f85140b.c(bArr, i11, i12, bArr2, 0);
        byte[] bArrA = this.f85142d.a(j11, s11, bArr, i11, i12);
        this.f85140b.c(bArrA, 0, bArrA.length, bArr2, i12);
        return bArr2;
    }

    protected void c(long j11, short s11, byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) throws IOException {
        if (!org.bouncycastle.util.a.o(org.bouncycastle.util.a.s(bArr, i11, i12), this.f85143e.a(j11, s11, bArr2, i13, i14))) {
            throw new TlsFatalAlert((short) 20);
        }
    }

    protected void d(org.bouncycastle.crypto.m mVar, boolean z11, long j11) {
        byte[] bArr = new byte[8];
        i1.B0(j11, bArr, 0);
        mVar.a(z11, new vi0.h0(null, bArr));
    }
}
