package pi0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends k {
    @Override // pi0.k
    protected void b() {
        int[] iArr = this.f86659c;
        int i11 = iArr[12] + 1;
        iArr[12] = i11;
        if (i11 == 0) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
    }

    @Override // pi0.k
    protected void d(byte[] bArr) {
        d.n(this.f86657a, this.f86659c, this.f86660d);
        org.bouncycastle.util.f.f(this.f86660d, bArr, 0);
    }

    @Override // pi0.k
    public String e() {
        return "ChaCha7539-" + this.f86657a;
    }

    @Override // pi0.k
    protected int f() {
        return 12;
    }

    @Override // pi0.k
    protected void j() {
        this.f86659c[12] = 0;
    }

    @Override // pi0.k
    protected void m(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 32) {
                throw new IllegalArgumentException(e() + " requires 256 bit key");
            }
            h(bArr.length, this.f86659c, 0);
            org.bouncycastle.util.f.h(bArr, 0, this.f86659c, 4, 8);
        }
        org.bouncycastle.util.f.h(bArr2, 0, this.f86659c, 13, 3);
    }
}
