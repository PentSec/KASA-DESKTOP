package vi0;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91607b;

    public o0(byte[] bArr, int i11) {
        super(false);
        byte[] bArr2 = new byte[56];
        this.f91607b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 56);
    }

    public void b(byte[] bArr, int i11) {
        System.arraycopy(this.f91607b, 0, bArr, i11, 56);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.g(this.f91607b);
    }
}
