package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class k implements g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f85155f = new byte[15];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected pi0.c f85157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected pi0.c f85158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected byte[] f85159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected byte[] f85160e;

    public k(n0 n0Var) throws IOException {
        if (!i1.O(n0Var)) {
            throw new TlsFatalAlert((short) 80);
        }
        this.f85156a = n0Var;
        byte[] bArrD = i1.d(n0Var, 88);
        vi0.g0 g0Var = new vi0.g0(bArrD, 0, 32);
        vi0.g0 g0Var2 = new vi0.g0(bArrD, 32, 32);
        byte[] bArrS = org.bouncycastle.util.a.s(bArrD, 64, 76);
        byte[] bArrS2 = org.bouncycastle.util.a.s(bArrD, 76, 88);
        this.f85157b = new pi0.c();
        this.f85158c = new pi0.c();
        if (n0Var.isServer()) {
            this.f85159d = bArrS2;
            this.f85160e = bArrS;
            g0Var2 = g0Var;
            g0Var = g0Var2;
        } else {
            this.f85159d = bArrS;
            this.f85160e = bArrS2;
        }
        this.f85157b.a(true, new vi0.h0(g0Var, this.f85159d));
        this.f85158c.a(false, new vi0.h0(g0Var2, this.f85160e));
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        if (g(i12) < 0) {
            throw new TlsFatalAlert((short) 50);
        }
        int i13 = i12 - 16;
        if (!org.bouncycastle.util.a.o(d(h(this.f85158c, false, j11, this.f85160e), f(j11, s11, i13), bArr, i11, i13), org.bouncycastle.util.a.s(bArr, i11 + i13, i11 + i12))) {
            throw new TlsFatalAlert((short) 20);
        }
        byte[] bArr2 = new byte[i13];
        this.f85158c.c(bArr, i11, i13, bArr2, 0);
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        vi0.g0 g0VarH = h(this.f85157b, true, j11, this.f85159d);
        byte[] bArr2 = new byte[i12 + 16];
        this.f85157b.c(bArr, i11, i12, bArr2, 0);
        byte[] bArrD = d(g0VarH, f(j11, s11, i12), bArr2, 0, i12);
        System.arraycopy(bArrD, 0, bArr2, i12, bArrD.length);
        return bArr2;
    }

    protected byte[] c(long j11, byte[] bArr) {
        byte[] bArr2 = new byte[12];
        i1.B0(j11, bArr2, 4);
        for (int i11 = 0; i11 < 12; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ bArr[i11]);
        }
        return bArr2;
    }

    protected byte[] d(vi0.g0 g0Var, byte[] bArr, byte[] bArr2, int i11, int i12) {
        ri0.c cVar = new ri0.c();
        cVar.d(g0Var);
        j(cVar, bArr, 0, bArr.length);
        j(cVar, bArr2, i11, i12);
        i(cVar, bArr.length);
        i(cVar, i12);
        byte[] bArr3 = new byte[cVar.a()];
        cVar.doFinal(bArr3, 0);
        return bArr3;
    }

    protected vi0.g0 e(org.bouncycastle.crypto.m mVar) {
        byte[] bArr = new byte[64];
        mVar.c(bArr, 0, 64, bArr, 0);
        vi0.g0 g0Var = new vi0.g0(bArr, 0, 32);
        org.bouncycastle.util.a.u(bArr, (byte) 0);
        return g0Var;
    }

    protected byte[] f(long j11, short s11, int i11) throws IOException {
        byte[] bArr = new byte[13];
        i1.B0(j11, bArr, 0);
        i1.F0(s11, bArr, 8);
        i1.L0(this.f85156a.b(), bArr, 9);
        i1.u0(i11, bArr, 11);
        return bArr;
    }

    public int g(int i11) {
        return i11 - 16;
    }

    protected vi0.g0 h(org.bouncycastle.crypto.m mVar, boolean z11, long j11, byte[] bArr) {
        mVar.a(z11, new vi0.h0(null, c(j11, bArr)));
        return e(mVar);
    }

    protected void i(org.bouncycastle.crypto.j jVar, int i11) {
        byte[] bArrQ = org.bouncycastle.util.f.q(((long) i11) & 4294967295L);
        jVar.update(bArrQ, 0, bArrQ.length);
    }

    protected void j(org.bouncycastle.crypto.j jVar, byte[] bArr, int i11, int i12) {
        jVar.update(bArr, i11, i12);
        int i13 = i12 % 16;
        if (i13 != 0) {
            jVar.update(f85155f, 0, 16 - i13);
        }
    }
}
