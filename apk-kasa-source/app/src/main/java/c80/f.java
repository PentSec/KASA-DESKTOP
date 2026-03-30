package c80;

/* JADX INFO: compiled from: Pes.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1786p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1787q;

    public void A(int pesCrcFlag) {
        this.f1785o = pesCrcFlag & 1;
    }

    public void B(int pesExtensionFlag) {
        this.f1786p = pesExtensionFlag & 1;
    }

    public void C(int pesHeaderDataLength) {
        this.f1787q = pesHeaderDataLength & 255;
    }

    public void D(int pesPacketLength) {
        this.f1773c = pesPacketLength & 65535;
    }

    public void E(int pesPriority) {
        this.f1776f = pesPriority & 1;
    }

    public void F(int pesScramblingControl) {
        this.f1775e = pesScramblingControl & 3;
    }

    public void G(int ptsDtsFlags) {
        this.f1780j = ptsDtsFlags & 3;
    }

    public void H(int streamId) {
        this.f1772b = streamId & 255;
    }

    public int a() {
        return this.f1784n & 1;
    }

    public int b() {
        return this.f1778h & 1;
    }

    public int c() {
        return this.f1783m & 1;
    }

    public int d() {
        return this.f1777g & 1;
    }

    public int e() {
        return this.f1782l & 1;
    }

    public int f() {
        return this.f1781k & 1;
    }

    public int g() {
        return this.f1774d & 3;
    }

    public int h() {
        return this.f1779i & 1;
    }

    public int i() {
        return this.f1771a & 16777215;
    }

    public int j() {
        return this.f1785o & 1;
    }

    public int k() {
        return this.f1786p & 1;
    }

    public int l() {
        return this.f1787q & 255;
    }

    public int m() {
        return this.f1773c & 65535;
    }

    public int n() {
        return this.f1776f & 1;
    }

    public int o() {
        return this.f1775e & 3;
    }

    public int p() {
        return this.f1780j & 3;
    }

    public int q() {
        return this.f1772b & 255;
    }

    public void r(int additionalCopyInfoFlag) {
        this.f1784n = additionalCopyInfoFlag & 1;
    }

    public void s(int copyright) {
        this.f1778h = copyright & 1;
    }

    public void t(int DSMTrickModeFlag) {
        this.f1783m = DSMTrickModeFlag & 1;
    }

    public void u(int dataAlignmentIndicator) {
        this.f1777g = dataAlignmentIndicator & 1;
    }

    public void v(int esRateFlag) {
        this.f1782l = esRateFlag & 1;
    }

    public void w(int escrFlag) {
        this.f1781k = escrFlag & 1;
    }

    public void x(int markerBits) {
        this.f1774d = markerBits & 3;
    }

    public void y(int originalOrCopy) {
        this.f1779i = originalOrCopy & 1;
    }

    public void z(int packetStartCodePrefix) {
        this.f1771a = packetStartCodePrefix & 16777215;
    }
}
