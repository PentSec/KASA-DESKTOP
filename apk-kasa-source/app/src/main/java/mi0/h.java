package mi0;

/* JADX INFO: loaded from: classes8.dex */
public class h extends c {
    public h() {
    }

    public h(h hVar) {
        super(hVar);
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "SHA-384";
    }

    @Override // org.bouncycastle.util.e
    public org.bouncycastle.util.e copy() {
        return new h(this);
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
        reset();
        return 48;
    }

    @Override // org.bouncycastle.crypto.g
    public int g() {
        return 48;
    }

    @Override // org.bouncycastle.util.e
    public void k(org.bouncycastle.util.e eVar) {
        super.s((h) eVar);
    }

    @Override // mi0.c, org.bouncycastle.crypto.g
    public void reset() {
        super.reset();
        this.f82933e = -3766243637369397544L;
        this.f82934f = 7105036623409894663L;
        this.f82935g = -7973340178411365097L;
        this.f82936h = 1526699215303891257L;
        this.f82937i = 7436329637833083697L;
        this.f82938j = -8163818279084223215L;
        this.f82939k = -2662702644619276377L;
        this.f82940l = 5167115440072839076L;
    }
}
