package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f91593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f91594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f91595c;

    public m(byte[] bArr, int i11) {
        this(bArr, i11, -1);
    }

    public int a() {
        return this.f91595c;
    }

    public byte[] b() {
        return org.bouncycastle.util.a.g(this.f91594b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (mVar.f91595c != this.f91595c) {
            return false;
        }
        return org.bouncycastle.util.a.c(this.f91594b, mVar.f91594b);
    }

    public int hashCode() {
        return this.f91595c ^ org.bouncycastle.util.a.w(this.f91594b);
    }

    public m(byte[] bArr, int i11, int i12) {
        this.f91594b = org.bouncycastle.util.a.g(bArr);
        this.f91595c = i11;
        this.f91593a = i12;
    }
}
