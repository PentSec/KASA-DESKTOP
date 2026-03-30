package mi0;

/* JADX INFO: loaded from: classes8.dex */
public class i extends c {
    public i() {
    }

    public i(i iVar) {
        super(iVar);
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "SHA-512";
    }

    @Override // org.bouncycastle.util.e
    public org.bouncycastle.util.e copy() {
        return new i(this);
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        t();
        org.bouncycastle.util.f.l(this.f82933e, bArr, i11);
        org.bouncycastle.util.f.l(this.f82934f, bArr, i11 + 8);
        org.bouncycastle.util.f.l(this.f82935g, bArr, i11 + 16);
        org.bouncycastle.util.f.l(this.f82936h, bArr, i11 + 24);
        org.bouncycastle.util.f.l(this.f82937i, bArr, i11 + 32);
        org.bouncycastle.util.f.l(this.f82938j, bArr, i11 + 40);
        org.bouncycastle.util.f.l(this.f82939k, bArr, i11 + 48);
        org.bouncycastle.util.f.l(this.f82940l, bArr, i11 + 56);
        reset();
        return 64;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return 64;
    }

    @Override // org.bouncycastle.util.e
    public void k(org.bouncycastle.util.e eVar) {
        s((i) eVar);
    }

    @Override // mi0.c, org.bouncycastle.crypto.g
    public void reset() {
        super.reset();
        this.f82933e = 7640891576956012808L;
        this.f82934f = -4942790177534073029L;
        this.f82935g = 4354685564936845355L;
        this.f82936h = -6534734903238641935L;
        this.f82937i = 5840696475078001361L;
        this.f82938j = -7276294671716946913L;
        this.f82939k = 2270897969802886507L;
        this.f82940l = 6620516959819538809L;
    }
}
