package vi0;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f91615b;

    public w(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[57];
        this.f91615b = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, 57);
    }

    public x b() {
        byte[] bArr = new byte[57];
        nj0.b.f(this.f91615b, 0, bArr, 0);
        return new x(bArr, 0);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.g(this.f91615b);
    }
}
