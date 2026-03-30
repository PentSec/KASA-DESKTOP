package vi0;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91614b;

    public v(byte[] bArr, int i11) {
        super(false);
        byte[] bArr2 = new byte[32];
        this.f91614b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 32);
    }

    public void b(byte[] bArr, int i11) {
        System.arraycopy(this.f91614b, 0, bArr, i11, 32);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.g(this.f91614b);
    }
}
