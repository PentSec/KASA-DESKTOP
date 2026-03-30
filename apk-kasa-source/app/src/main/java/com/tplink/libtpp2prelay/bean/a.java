package com.tplink.libtpp2prelay.bean;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ConnectionParam.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f71111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f71112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y90.b f71113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f71114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f71115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f71116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f71117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f71118q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f71119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f71120s;

    public void A(long preConnectionSuccessTime) {
        this.f71118q = preConnectionSuccessTime;
    }

    public void B(String rcClientId) {
        this.f71116o = rcClientId;
    }

    public void C(int redirectCount) {
        this.f71119r = redirectCount;
    }

    public void D(String relayBussinessUrl) {
        this.f71112k = relayBussinessUrl;
    }

    public void E(String relayHost) {
        this.f71111j = relayHost;
    }

    public void F(String relayIp) {
        this.f71110i = relayIp;
    }

    public void G(int relayTime) {
        this.f71115n = relayTime;
    }

    public void H(String relayToken) {
        this.f71109h = relayToken;
    }

    public void I(y90.b relayUrl) {
        this.f71113l = relayUrl;
    }

    public void J(int resolution) {
        this.f71103b = resolution;
    }

    public void K(String session) {
        this.f71106e = session;
    }

    public void L(int streamType) {
        this.f71104c = streamType;
    }

    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a();
        aVar.u(this.f71102a);
        aVar.J(this.f71103b);
        aVar.L(this.f71104c);
        aVar.v(this.f71105d);
        aVar.K(this.f71106e);
        aVar.x(this.f71107f);
        aVar.z(this.f71108g);
        aVar.H(this.f71109h);
        aVar.F(this.f71110i);
        aVar.E(this.f71111j);
        aVar.D(this.f71112k);
        aVar.I(this.f71113l);
        aVar.t(this.f71114m);
        aVar.G(this.f71115n);
        aVar.B(this.f71116o);
        aVar.y(this.f71117p);
        aVar.A(this.f71118q);
        aVar.C(this.f71119r);
        aVar.w(this.f71120s);
        return aVar;
    }

    public String b() {
        return this.f71114m;
    }

    public int c() {
        return this.f71102a;
    }

    public String d() {
        return this.f71105d;
    }

    public String e() {
        return this.f71120s;
    }

    public int f() {
        return this.f71117p;
    }

    public String g() {
        return this.f71108g;
    }

    public long h() {
        return this.f71118q;
    }

    public String i() {
        return this.f71116o;
    }

    public String j() {
        return this.f71112k;
    }

    public String k() {
        return this.f71111j;
    }

    public String l() {
        return this.f71110i;
    }

    public int m() {
        return this.f71115n;
    }

    public String n() {
        return this.f71109h;
    }

    public y90.b o() {
        return this.f71113l;
    }

    public int p() {
        return this.f71103b;
    }

    public String q() {
        return this.f71106e;
    }

    public int r() {
        return this.f71104c;
    }

    public boolean s() {
        return System.currentTimeMillis() - this.f71118q > 120000;
    }

    public void t(String clientType) {
        this.f71114m = clientType;
    }

    public void u(int cloudType) {
        this.f71102a = cloudType;
    }

    public void v(String cookie) {
        this.f71105d = cookie;
    }

    public void w(String customParams) {
        this.f71120s = customParams;
    }

    public void x(String encrypted) {
        this.f71107f = encrypted;
    }

    public void y(int flag) {
        this.f71117p = flag;
    }

    public void z(String playerId) {
        this.f71108g = playerId;
    }
}
