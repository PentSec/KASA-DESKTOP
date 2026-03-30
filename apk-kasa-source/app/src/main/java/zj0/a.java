package zj0;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f93883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short[][][] f93884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private short[][][] f93885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[][] f93886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private short[] f93887g;

    public a(byte b11, byte b12, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i11 = b11 & 255;
        this.f93881a = i11;
        int i12 = b12 & 255;
        this.f93882b = i12;
        this.f93883c = i12 - i11;
        this.f93884d = sArr;
        this.f93885e = sArr2;
        this.f93886f = sArr3;
        this.f93887g = sArr4;
    }

    public short[][][] a() {
        return this.f93884d;
    }

    public short[][][] b() {
        return this.f93885e;
    }

    public short[] c() {
        return this.f93887g;
    }

    public short[][] d() {
        return this.f93886f;
    }

    public int e() {
        return this.f93883c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f93881a == aVar.f() && this.f93882b == aVar.g() && this.f93883c == aVar.e() && ak0.a.k(this.f93884d, aVar.a()) && ak0.a.k(this.f93885e, aVar.b()) && ak0.a.j(this.f93886f, aVar.d()) && ak0.a.i(this.f93887g, aVar.c());
    }

    public int f() {
        return this.f93881a;
    }

    public int g() {
        return this.f93882b;
    }

    public int hashCode() {
        return (((((((((((this.f93881a * 37) + this.f93882b) * 37) + this.f93883c) * 37) + org.bouncycastle.util.a.D(this.f93884d)) * 37) + org.bouncycastle.util.a.D(this.f93885e)) * 37) + org.bouncycastle.util.a.C(this.f93886f)) * 37) + org.bouncycastle.util.a.B(this.f93887g);
    }
}
