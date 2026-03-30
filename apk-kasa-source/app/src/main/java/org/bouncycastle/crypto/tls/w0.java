package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class w0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected v0 f85210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected v0 f85211c;

    public w0(n0 n0Var) {
        this.f85209a = n0Var;
        this.f85210b = null;
        this.f85211c = null;
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        v0 v0Var = this.f85211c;
        if (v0Var == null) {
            return org.bouncycastle.util.a.s(bArr, i11, i12 + i11);
        }
        int iD = v0Var.d();
        if (i12 < iD) {
            throw new TlsFatalAlert((short) 50);
        }
        int i13 = i12 - iD;
        int i14 = i11 + i13;
        if (org.bouncycastle.util.a.o(org.bouncycastle.util.a.s(bArr, i14, i12 + i11), this.f85211c.a(j11, s11, bArr, i11, i13))) {
            return org.bouncycastle.util.a.s(bArr, i11, i14);
        }
        throw new TlsFatalAlert((short) 20);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        v0 v0Var = this.f85210b;
        if (v0Var == null) {
            return org.bouncycastle.util.a.s(bArr, i11, i12 + i11);
        }
        byte[] bArrA = v0Var.a(j11, s11, bArr, i11, i12);
        byte[] bArr2 = new byte[bArrA.length + i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        System.arraycopy(bArrA, 0, bArr2, i12, bArrA.length);
        return bArr2;
    }

    public w0(n0 n0Var, org.bouncycastle.crypto.g gVar, org.bouncycastle.crypto.g gVar2) throws IOException {
        v0 v0Var;
        v0 v0Var2;
        if ((gVar == null) != (gVar2 == null)) {
            throw new TlsFatalAlert((short) 80);
        }
        this.f85209a = n0Var;
        if (gVar != null) {
            int iG = gVar.g() + gVar2.g();
            byte[] bArrD = i1.d(n0Var, iG);
            v0Var = new v0(n0Var, gVar, bArrD, 0, gVar.g());
            int iG2 = gVar.g() + 0;
            v0Var2 = new v0(n0Var, gVar2, bArrD, iG2, gVar2.g());
            if (iG2 + gVar2.g() != iG) {
                throw new TlsFatalAlert((short) 80);
            }
        } else {
            v0Var = null;
            v0Var2 = null;
        }
        if (n0Var.isServer()) {
            this.f85210b = v0Var2;
            this.f85211c = v0Var;
        } else {
            this.f85210b = v0Var;
            this.f85211c = v0Var2;
        }
    }
}
