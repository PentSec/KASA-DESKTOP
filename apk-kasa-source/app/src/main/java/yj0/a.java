package yj0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends vi0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f93397c;

    public a(int i11, byte[] bArr) {
        super(true);
        if (bArr.length != c.b(i11)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f93396b = i11;
        this.f93397c = org.bouncycastle.util.a.g(bArr);
    }

    public byte[] b() {
        return org.bouncycastle.util.a.g(this.f93397c);
    }

    public int c() {
        return this.f93396b;
    }
}
