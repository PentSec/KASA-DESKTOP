package pi0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import vi0.g0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f86632o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f86633p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f86634q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f86635r;

    @Override // org.bouncycastle.crypto.c
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) {
        if (!(eVar instanceof g0)) {
            throw new IllegalArgumentException("invalid parameter passed to DESede init - " + eVar.getClass().getName());
        }
        byte[] bArrA = ((g0) eVar).a();
        if (bArrA.length != 24 && bArrA.length != 16) {
            throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
        }
        this.f86635r = z11;
        byte[] bArr = new byte[8];
        System.arraycopy(bArrA, 0, bArr, 0, 8);
        this.f86632o = e(z11, bArr);
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArrA, 8, bArr2, 0, 8);
        this.f86633p = e(!z11, bArr2);
        if (bArrA.length != 24) {
            this.f86634q = this.f86632o;
            return;
        }
        byte[] bArr3 = new byte[8];
        System.arraycopy(bArrA, 16, bArr3, 0, 8);
        this.f86634q = e(z11, bArr3);
    }

    @Override // org.bouncycastle.crypto.c
    public String b() {
        return "DESede";
    }

    @Override // org.bouncycastle.crypto.c
    public int d(byte[] bArr, int i11, byte[] bArr2, int i12) {
        int[] iArr = this.f86632o;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        byte[] bArr3 = new byte[8];
        if (this.f86635r) {
            c(iArr, bArr, i11, bArr3, 0);
            c(this.f86633p, bArr3, 0, bArr3, 0);
            c(this.f86634q, bArr3, 0, bArr2, i12);
        } else {
            c(this.f86634q, bArr, i11, bArr3, 0);
            c(this.f86633p, bArr3, 0, bArr3, 0);
            c(this.f86632o, bArr3, 0, bArr2, i12);
        }
        return 8;
    }

    @Override // org.bouncycastle.crypto.c
    public int getBlockSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.c
    public void reset() {
    }
}
