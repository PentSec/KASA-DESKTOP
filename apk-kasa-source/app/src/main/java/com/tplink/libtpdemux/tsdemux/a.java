package com.tplink.libtpdemux.tsdemux;

/* JADX INFO: compiled from: ESParam.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ESType f69559a = ESType.ES_TYPE_INVALID;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ESStreamType f69560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ESFrameType f69562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f69566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f69567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f69568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f69569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f69570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f69571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f69572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f69574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f69575q;

    public void A(boolean streamFinish) {
        this.f69575q = streamFinish;
    }

    public void B(long utc) {
        this.f69569k = utc;
    }

    public void C(boolean virtualIFrame) {
        this.f69570l = virtualIFrame;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a();
        aVar.t(this.f69559a);
        aVar.s(this.f69560b);
        aVar.w(this.f69561c);
        aVar.v(this.f69562d);
        aVar.n(this.f69563e);
        aVar.y(this.f69564f);
        aVar.u(this.f69565g);
        aVar.m(this.f69566h);
        aVar.x(this.f69567i);
        aVar.r(this.f69568j);
        aVar.B(this.f69569k);
        aVar.C(this.f69570l);
        aVar.o(this.f69571m);
        aVar.z(this.f69572n);
        aVar.p(this.f69573o);
        aVar.q(this.f69574p);
        aVar.A(this.f69575q);
        return aVar;
    }

    public int b() {
        return this.f69566h;
    }

    public int c() {
        return this.f69563e;
    }

    public long d() {
        return this.f69568j;
    }

    public ESStreamType e() {
        return this.f69560b;
    }

    public ESType f() {
        return this.f69559a;
    }

    public int g() {
        return this.f69565g;
    }

    public long h() {
        return this.f69567i;
    }

    public int i() {
        return this.f69564f;
    }

    public long j() {
        return this.f69569k;
    }

    public boolean k() {
        return this.f69561c;
    }

    public void l() {
        this.f69570l = false;
        this.f69571m = false;
    }

    public void m(int bitRate) {
        this.f69566h = bitRate;
    }

    public void n(int channels) {
        this.f69563e = channels;
    }

    public void o(boolean decodeOnlyFrame) {
        this.f69571m = decodeOnlyFrame;
    }

    public void p(boolean discontinuityBegin) {
        this.f69573o = discontinuityBegin;
    }

    public void q(boolean discontinuityEnd) {
        this.f69574p = discontinuityEnd;
    }

    public void r(long dts) {
        this.f69568j = dts;
    }

    public void s(ESStreamType esStreamType) {
        this.f69560b = esStreamType;
    }

    public void t(ESType esType) {
        this.f69559a = esType;
    }

    public void u(int frameSize) {
        this.f69565g = frameSize;
    }

    public void v(ESFrameType frameType) {
        this.f69562d = frameType;
    }

    public void w(boolean keyFrame) {
        this.f69561c = keyFrame;
    }

    public void x(long pts) {
        this.f69567i = pts;
    }

    public void y(int samplesRate) {
        this.f69564f = samplesRate;
    }

    public void z(int startTime) {
        this.f69572n = startTime;
    }
}
