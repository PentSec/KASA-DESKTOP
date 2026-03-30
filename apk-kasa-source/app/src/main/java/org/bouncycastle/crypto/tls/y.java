package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
public class y implements org.bouncycastle.crypto.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f85236d = e((byte) 54, 48);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final byte[] f85237e = e((byte) 92, 48);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.crypto.g f85238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f85240c;

    public y(org.bouncycastle.crypto.g gVar) {
        this.f85238a = gVar;
        this.f85239b = gVar.g() == 20 ? 40 : 48;
    }

    private static byte[] e(byte b11, int i11) {
        byte[] bArr = new byte[i11];
        org.bouncycastle.util.a.u(bArr, b11);
        return bArr;
    }

    @Override // org.bouncycastle.crypto.j
    public int a() {
        return this.f85238a.g();
    }

    @Override // org.bouncycastle.crypto.j
    public String b() {
        return this.f85238a.b() + "/SSL3MAC";
    }

    @Override // org.bouncycastle.crypto.j
    public void c(byte b11) {
        this.f85238a.c(b11);
    }

    @Override // org.bouncycastle.crypto.j
    public void d(org.bouncycastle.crypto.e eVar) {
        this.f85240c = org.bouncycastle.util.a.g(((vi0.g0) eVar).a());
        reset();
    }

    @Override // org.bouncycastle.crypto.j
    public int doFinal(byte[] bArr, int i11) {
        int iG = this.f85238a.g();
        byte[] bArr2 = new byte[iG];
        this.f85238a.doFinal(bArr2, 0);
        org.bouncycastle.crypto.g gVar = this.f85238a;
        byte[] bArr3 = this.f85240c;
        gVar.update(bArr3, 0, bArr3.length);
        this.f85238a.update(f85237e, 0, this.f85239b);
        this.f85238a.update(bArr2, 0, iG);
        int iDoFinal = this.f85238a.doFinal(bArr, i11);
        reset();
        return iDoFinal;
    }

    @Override // org.bouncycastle.crypto.j
    public void reset() {
        this.f85238a.reset();
        org.bouncycastle.crypto.g gVar = this.f85238a;
        byte[] bArr = this.f85240c;
        gVar.update(bArr, 0, bArr.length);
        this.f85238a.update(f85236d, 0, this.f85239b);
    }

    @Override // org.bouncycastle.crypto.j
    public void update(byte[] bArr, int i11, int i12) {
        this.f85238a.update(bArr, i11, i12);
    }
}
