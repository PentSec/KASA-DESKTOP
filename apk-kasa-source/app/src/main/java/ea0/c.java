package ea0;

/* JADX INFO: compiled from: NatInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f75058a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75059b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f75060c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75061d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f75062e = m90.c.f82625h;

    public String a() {
        return this.f75058a;
    }

    public int b() {
        return this.f75059b;
    }

    public int c() {
        return this.f75062e;
    }

    public String d() {
        return this.f75060c;
    }

    public int e() {
        return this.f75061d;
    }

    public void f(String localAddress) {
        this.f75058a = localAddress;
    }

    public void g(int localPort) {
        this.f75059b = localPort;
    }

    public void h(int natType) {
        this.f75062e = natType;
    }

    public void i(String publicAddress) {
        this.f75060c = publicAddress;
    }

    public void j(int publicPort) {
        this.f75061d = publicPort;
    }

    public String toString() {
        return "NatInfo{localAddress='" + this.f75058a + "', localPort=" + this.f75059b + ", publicAddress='" + this.f75060c + "', publicPort=" + this.f75061d + ", natType=" + this.f75062e + '}';
    }
}
