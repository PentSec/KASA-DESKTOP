package m90;

import com.tplink.libtpp2pcommon.enumpkg.StreamType;

/* JADX INFO: compiled from: CloudInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f82567a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82568b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f82569c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f82570d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f82571e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82572f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82573g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82574h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82575i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f82576j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f82577k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f82578l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f82579m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f82580n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f82581o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f82582p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f82583q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f82584r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f82585s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f82586t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f82587u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f82588v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f82589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f82590x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f82591y;

    public void A(String boundary) {
        this.f82580n = boundary;
    }

    public void B(b devinfo) {
        this.f82581o = devinfo;
    }

    public void C(String httpsServerAddr) {
        this.f82577k = httpsServerAddr;
    }

    public void D(int isSupportIot) {
        this.f82582p = isSupportIot;
    }

    public void E(boolean kasaLocalProxy) {
        this.f82588v = kasaLocalProxy;
    }

    public void F(String localIP) {
        this.f82590x = localIP;
    }

    public void G(int localPort) {
        this.f82591y = localPort;
    }

    public void H(int localServerPort) {
        this.f82584r = localServerPort;
    }

    public void I(String pcPlatformModel) {
        this.f82571e = pcPlatformModel;
    }

    public void J(String pcUUID) {
        this.f82570d = pcUUID;
    }

    public void K(int protocol) {
        this.f82573g = protocol;
    }

    public void L(String relayCipcServer) {
        this.f82579m = relayCipcServer;
    }

    public void M(String relayMasterServerAddr) {
        this.f82578l = relayMasterServerAddr;
    }

    public void N(boolean relayRefactorCanaryUser) {
        this.f82587u = relayRefactorCanaryUser;
    }

    public void O(String secret) {
        this.f82586t = secret;
    }

    public void P(String serverAddr) {
        this.f82576j = serverAddr;
    }

    public void Q(int streamType) {
        this.f82572f = streamType;
    }

    public void R(String token) {
        this.f82568b = token;
    }

    public void S(int iP2pVerId) {
        if (iP2pVerId < 3) {
            this.f82574h = 3;
        } else {
            this.f82574h = iP2pVerId;
        }
    }

    public String a() {
        return this.f82585s;
    }

    public String b() {
        return this.f82583q;
    }

    public String c() {
        return this.f82589w;
    }

    public String d() {
        return this.f82580n;
    }

    public b e() {
        return this.f82581o;
    }

    public String f() {
        return this.f82577k;
    }

    public int g() {
        return this.f82582p;
    }

    public String h() {
        return this.f82590x;
    }

    public int i() {
        return this.f82591y;
    }

    public int j() {
        return this.f82584r;
    }

    public String k() {
        return this.f82571e;
    }

    public String l() {
        return this.f82570d;
    }

    public int m() {
        return this.f82573g;
    }

    public String n() {
        return this.f82579m;
    }

    public String o() {
        return this.f82586t;
    }

    public String p() {
        return this.f82576j;
    }

    public String q() {
        return this.f82569c;
    }

    public StreamType r() {
        int i11 = this.f82572f;
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? StreamType.STREAM_TYPE_PREVIEW : StreamType.STREAM_TYPE_USR_DEF_AUDIO : StreamType.STREAM_TYPE_DOWNLOAD : StreamType.STREAM_TYPE_AUDIO : StreamType.STREAM_TYPE_PLAYBACK : StreamType.STREAM_TYPE_PREVIEW;
    }

    public String s() {
        return this.f82568b;
    }

    public int t() {
        return this.f82574h;
    }

    public boolean u() {
        return this.f82588v;
    }

    public boolean v() {
        return this.f82587u;
    }

    public void w(String accessKey) {
        this.f82585s = accessKey;
    }

    public void x(String account) {
        this.f82567a = account;
    }

    public void y(String appCid) {
        this.f82583q = appCid;
    }

    public void z(String authorization) {
        this.f82589w = authorization;
    }
}
