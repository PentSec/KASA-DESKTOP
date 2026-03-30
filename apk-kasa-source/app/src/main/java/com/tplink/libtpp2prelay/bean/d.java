package com.tplink.libtpp2prelay.bean;

/* JADX INFO: compiled from: RequestUrlParam.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z3.c("deviceId")
    private String f71137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z3.c("cloudType")
    private int f71138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z3.c("relayService")
    private String f71139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z3.c("localReqUrl")
    private String f71140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z3.c("streamType")
    private int f71141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z3.c("preConnection")
    private int f71142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z3.c("resolution")
    private String f71143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z3.c("playerId")
    private String f71144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z3.c("customParams")
    private String f71145i;

    public void a(int cloudType) {
        this.f71138b = cloudType;
    }

    public void b(String customParams) {
        this.f71145i = customParams;
    }

    public void c(String deviceId) {
        this.f71137a = deviceId;
    }

    public void d(String localRequestUrl) {
        this.f71140d = localRequestUrl;
    }

    public void e(String playerId) {
        this.f71144h = playerId;
    }

    public void f(int preConnection) {
        this.f71142f = preConnection;
    }

    public void g(String relayService) {
        this.f71139c = relayService;
    }

    public void h(String resolution) {
        this.f71143g = resolution;
    }

    public void i(int streamType) {
        this.f71141e = streamType;
    }
}
