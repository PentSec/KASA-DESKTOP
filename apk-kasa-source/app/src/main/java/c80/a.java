package c80;

/* JADX INFO: compiled from: Adaptation.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f1743j;

    public int a() {
        return this.f1742i & 1;
    }

    public int b() {
        return this.f1734a & 255;
    }

    public int c() {
        return this.f1735b & 1;
    }

    public int d() {
        return this.f1737d & 1;
    }

    public int e() {
        return this.f1739f & 1;
    }

    public c f() {
        return this.f1743j;
    }

    public int g() {
        return this.f1738e & 1;
    }

    public int h() {
        return this.f1736c & 1;
    }

    public int i() {
        return this.f1740g & 1;
    }

    public int j() {
        return this.f1741h & 1;
    }

    public void k(int adaptationFieldExtensionFlag) {
        this.f1742i = adaptationFieldExtensionFlag & 1;
    }

    public void l(int adaptationFieldLength) {
        this.f1734a = adaptationFieldLength & 255;
    }

    public void m(int discontinuityIndicator) {
        this.f1735b = discontinuityIndicator & 1;
    }

    public void n(int elementaryStreamPriorityIndicator) {
        this.f1737d = elementaryStreamPriorityIndicator & 1;
    }

    public void o(int opcrFlag) {
        this.f1739f = opcrFlag & 1;
    }

    public void p(c pcr) {
        this.f1743j = pcr;
    }

    public void q(int pcrFlag) {
        this.f1738e = pcrFlag & 1;
    }

    public void r(int randomAccessIndicator) {
        this.f1736c = randomAccessIndicator & 1;
    }

    public void s(int splicingPointFlag) {
        this.f1740g = splicingPointFlag & 1;
    }

    public void t(int transportPrivateDataFlag) {
        this.f1741h = transportPrivateDataFlag & 1;
    }
}
