package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f85196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected org.bouncycastle.crypto.j f85197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f85198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f85199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f85200f;

    public v0(n0 n0Var, org.bouncycastle.crypto.g gVar, byte[] bArr, int i11, int i12) {
        int i13;
        this.f85195a = n0Var;
        vi0.g0 g0Var = new vi0.g0(bArr, i11, i12);
        this.f85196b = org.bouncycastle.util.a.g(g0Var.a());
        if (gVar instanceof mi0.c) {
            this.f85198d = 128;
            i13 = 16;
        } else {
            this.f85198d = 64;
            i13 = 8;
        }
        this.f85199e = i13;
        if (i1.J(n0Var)) {
            this.f85197c = new y(gVar);
            if (gVar.g() == 20) {
                this.f85199e = 4;
            }
        } else {
            this.f85197c = new ri0.b(gVar);
        }
        this.f85197c.d(g0Var);
        this.f85200f = this.f85197c.a();
        if (n0Var.e().f85255m) {
            this.f85200f = Math.min(this.f85200f, 10);
        }
    }

    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) {
        w wVarB = this.f85195a.b();
        boolean zI = wVarB.i();
        int i13 = zI ? 11 : 13;
        byte[] bArr2 = new byte[i13];
        i1.B0(j11, bArr2, 0);
        i1.F0(s11, bArr2, 8);
        if (!zI) {
            i1.L0(wVarB, bArr2, 9);
        }
        i1.u0(i12, bArr2, i13 - 2);
        this.f85197c.update(bArr2, 0, i13);
        this.f85197c.update(bArr, i11, i12);
        byte[] bArr3 = new byte[this.f85197c.a()];
        this.f85197c.doFinal(bArr3, 0);
        return e(bArr3);
    }

    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12, int i13, byte[] bArr2) {
        byte[] bArrA = a(j11, s11, bArr, i11, i12);
        int i14 = i1.J(this.f85195a) ? 11 : 13;
        int iC = c(i13 + i14) - c(i14 + i12);
        while (true) {
            iC--;
            if (iC < 0) {
                this.f85197c.c(bArr2[0]);
                this.f85197c.reset();
                return bArrA;
            }
            this.f85197c.update(bArr2, 0, this.f85198d);
        }
    }

    protected int c(int i11) {
        return (i11 + this.f85199e) / this.f85198d;
    }

    public int d() {
        return this.f85200f;
    }

    protected byte[] e(byte[] bArr) {
        int length = bArr.length;
        int i11 = this.f85200f;
        return length <= i11 ? bArr : org.bouncycastle.util.a.r(bArr, i11);
    }
}
