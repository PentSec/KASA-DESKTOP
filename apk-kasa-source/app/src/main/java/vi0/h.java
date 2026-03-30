package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f91569b;

    public h(byte[] bArr, int i11) {
        this.f91568a = org.bouncycastle.util.a.g(bArr);
        this.f91569b = i11;
    }

    public int a() {
        return this.f91569b;
    }

    public byte[] b() {
        return org.bouncycastle.util.a.g(this.f91568a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hVar.f91569b != this.f91569b) {
            return false;
        }
        return org.bouncycastle.util.a.c(this.f91568a, hVar.f91568a);
    }

    public int hashCode() {
        return this.f91569b ^ org.bouncycastle.util.a.w(this.f91568a);
    }
}
