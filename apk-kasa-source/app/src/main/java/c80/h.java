package c80;

/* JADX INFO: compiled from: PmtStream.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1809e;

    public int a() {
        return this.f1809e & 4095;
    }

    public int b() {
        return this.f1807c & 8191;
    }

    public int c() {
        return this.f1806b & 7;
    }

    public int d() {
        return this.f1808d & 15;
    }

    public int e() {
        return this.f1805a & 255;
    }

    public void f(int ESInfoLength) {
        this.f1809e = ESInfoLength & 4095;
    }

    public void g(int elementaryPID) {
        this.f1807c = elementaryPID & 8191;
    }

    public void h(int reserved5) {
        this.f1806b = reserved5 & 7;
    }

    public void i(int reserved6) {
        this.f1808d = reserved6 & 15;
    }

    public void j(int streamType) {
        this.f1805a = streamType & 255;
    }
}
