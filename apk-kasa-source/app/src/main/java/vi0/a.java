package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class a implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f91543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g0 f91544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f91545d;

    public a(g0 g0Var, int i11, byte[] bArr) {
        this(g0Var, i11, bArr, null);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.g(this.f91542a);
    }

    public g0 b() {
        return this.f91544c;
    }

    public int c() {
        return this.f91545d;
    }

    public byte[] d() {
        return org.bouncycastle.util.a.g(this.f91543b);
    }

    public a(g0 g0Var, int i11, byte[] bArr, byte[] bArr2) {
        this.f91544c = g0Var;
        this.f91543b = org.bouncycastle.util.a.g(bArr);
        this.f91545d = i11;
        this.f91542a = org.bouncycastle.util.a.g(bArr2);
    }
}
