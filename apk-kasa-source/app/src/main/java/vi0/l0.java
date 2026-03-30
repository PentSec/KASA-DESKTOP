package vi0;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91592b;

    public l0(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f91592b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 32);
    }

    public m0 b() {
        byte[] bArr = new byte[32];
        mj0.a.a(this.f91592b, 0, bArr, 0);
        return new m0(bArr, 0);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.g(this.f91592b);
    }
}
