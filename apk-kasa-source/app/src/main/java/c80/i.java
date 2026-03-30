package c80;

/* JADX INFO: compiled from: Pts.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1816g;

    public int a() {
        return this.f1810a & 15;
    }

    public int b() {
        return this.f1811b & 7;
    }

    public int c() {
        return this.f1813d & 32767;
    }

    public int d() {
        return this.f1815f & 32767;
    }

    public int e() {
        return this.f1812c & 1;
    }

    public int f() {
        return this.f1814e & 1;
    }

    public int g() {
        return this.f1816g & 1;
    }

    public void h(int head) {
        this.f1810a = head & 15;
    }

    public void i(int pts1) {
        this.f1811b = pts1 & 7;
    }

    public void j(int pts2) {
        this.f1813d = pts2 & 32767;
    }

    public void k(int pts3) {
        this.f1815f = pts3 & 32767;
    }

    public void l(int resvered1) {
        this.f1812c = resvered1 & 1;
    }

    public void m(int resvered2) {
        this.f1814e = resvered2 & 1;
    }

    public void n(int resvered3) {
        this.f1816g = resvered3 & 1;
    }
}
