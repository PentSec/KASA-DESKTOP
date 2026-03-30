package yj0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends vi0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f93399c;

    public b(int i11, byte[] bArr) {
        super(false);
        if (bArr.length != c.c(i11)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f93398b = i11;
        this.f93399c = org.bouncycastle.util.a.g(bArr);
    }

    public byte[] b() {
        return org.bouncycastle.util.a.g(this.f93399c);
    }

    public int c() {
        return this.f93398b;
    }
}
