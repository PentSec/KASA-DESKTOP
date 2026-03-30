package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class h0 implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.crypto.e f91571b;

    public h0(org.bouncycastle.crypto.e eVar, byte[] bArr) {
        this(eVar, bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.f91570a;
    }

    public org.bouncycastle.crypto.e b() {
        return this.f91571b;
    }

    public h0(org.bouncycastle.crypto.e eVar, byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f91570a = bArr2;
        this.f91571b = eVar;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }
}
