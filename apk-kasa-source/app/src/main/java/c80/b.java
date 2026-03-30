package c80;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1751h;

    public int a() {
        return this.f1750g & 3;
    }

    public int b() {
        return this.f1751h & 15;
    }

    public int c() {
        return this.f1748e & 8191;
    }

    public int d() {
        return this.f1746c & 1;
    }

    public int e() {
        return this.f1744a & 255;
    }

    public int f() {
        return this.f1745b & 1;
    }

    public int g() {
        return this.f1747d & 1;
    }

    public int h() {
        return this.f1749f & 3;
    }

    public void i(int adaptationFieldControl) {
        this.f1750g = adaptationFieldControl & 3;
    }

    public void j(int continuityCounter) {
        this.f1751h = continuityCounter & 15;
    }

    public void k(int PID) {
        this.f1748e = PID & 8191;
    }

    public void l(int payloadUnitStartIndicator) {
        this.f1746c = payloadUnitStartIndicator & 1;
    }

    public void m(int syncByte) {
        this.f1744a = syncByte & 255;
    }

    public void n(int transportErrorIndicator) {
        this.f1745b = transportErrorIndicator & 1;
    }

    public void o(int transportPriority) {
        this.f1747d = transportPriority & 1;
    }

    public void p(int transportScramblingControl) {
        this.f1749f = transportScramblingControl & 3;
    }
}
