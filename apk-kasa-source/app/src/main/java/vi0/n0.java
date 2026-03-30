package vi0;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91603b;

    public n0(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.f91603b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 56);
    }

    public o0 b() {
        byte[] bArr = new byte[56];
        mj0.c.a(this.f91603b, 0, bArr, 0);
        return new o0(bArr, 0);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.g(this.f91603b);
    }
}
