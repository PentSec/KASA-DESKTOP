package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class g0 implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91567a;

    public g0(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.f91567a;
    }

    public g0(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f91567a = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }
}
