package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
class m implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected org.bouncycastle.crypto.g f85162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected org.bouncycastle.crypto.g f85163c;

    m() {
        this.f85162b = i1.n((short) 1);
        this.f85163c = i1.n((short) 2);
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public void a(n0 n0Var) {
        this.f85161a = n0Var;
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return this.f85162b.b() + " and " + this.f85163c.b();
    }

    @Override // org.bouncycastle.crypto.g
    public void c(byte b11) {
        this.f85162b.c(b11);
        this.f85163c.c(b11);
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public s0 d() {
        return new m(this);
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        n0 n0Var = this.f85161a;
        if (n0Var != null && i1.J(n0Var)) {
            org.bouncycastle.crypto.g gVar = this.f85162b;
            byte[] bArr2 = y.f85236d;
            byte[] bArr3 = y.f85237e;
            k(gVar, bArr2, bArr3, 48);
            k(this.f85163c, bArr2, bArr3, 40);
        }
        int iDoFinal = this.f85162b.doFinal(bArr, i11);
        return iDoFinal + this.f85163c.doFinal(bArr, i11 + iDoFinal);
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return this.f85162b.g() + this.f85163c.g();
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public org.bouncycastle.crypto.g h() {
        return new m(this);
    }

    protected void k(org.bouncycastle.crypto.g gVar, byte[] bArr, byte[] bArr2, int i11) {
        byte[] bArr3 = this.f85161a.e().f85248f;
        gVar.update(bArr3, 0, bArr3.length);
        gVar.update(bArr, 0, i11);
        int iG = gVar.g();
        byte[] bArr4 = new byte[iG];
        gVar.doFinal(bArr4, 0);
        gVar.update(bArr3, 0, bArr3.length);
        gVar.update(bArr2, 0, i11);
        gVar.update(bArr4, 0, iG);
    }

    @Override // org.bouncycastle.crypto.g
    public void reset() {
        this.f85162b.reset();
        this.f85163c.reset();
    }

    @Override // org.bouncycastle.crypto.g
    public void update(byte[] bArr, int i11, int i12) {
        this.f85162b.update(bArr, i11, i12);
        this.f85163c.update(bArr, i11, i12);
    }

    m(m mVar) {
        this.f85161a = mVar.f85161a;
        this.f85162b = i1.l((short) 1, mVar.f85162b);
        this.f85163c = i1.l((short) 2, mVar.f85163c);
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public s0 e() {
        return this;
    }

    @Override // org.bouncycastle.crypto.tls.s0
    public void j() {
    }
}
