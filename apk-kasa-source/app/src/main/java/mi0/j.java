package mi0;

import org.bouncycastle.crypto.n;

/* JADX INFO: loaded from: classes8.dex */
public class j extends b implements n {
    public j(int i11) {
        super(t(i11));
    }

    private static int t(int i11) {
        if (i11 == 128 || i11 == 256) {
            return i11;
        }
        throw new IllegalArgumentException("'bitLength' " + i11 + " not supported for SHAKE");
    }

    @Override // org.bouncycastle.crypto.g
    public String b() {
        return "SHAKE" + this.f82926e;
    }

    @Override // org.bouncycastle.crypto.g
    public int doFinal(byte[] bArr, int i11) {
        return f(bArr, i11, g());
    }

    @Override // org.bouncycastle.crypto.n
    public int f(byte[] bArr, int i11, int i12) {
        int iU = u(bArr, i11, i12);
        reset();
        return iU;
    }

    public int u(byte[] bArr, int i11, int i12) {
        if (!this.f82927f) {
            o(15, 4);
        }
        s(bArr, i11, ((long) i12) * 8);
        return i12;
    }
}
