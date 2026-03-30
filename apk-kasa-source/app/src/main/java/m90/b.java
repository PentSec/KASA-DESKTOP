package m90;

import n90.g;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    private String A;
    private String B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int[] f82616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f82617z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f82592a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82593b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f82594c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f82595d = "admin";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f82596e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f82597f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f82598g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f82599h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f82600i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82601j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f82602k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f82603l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f82604m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f82605n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f82606o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f82607p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f82608q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f82609r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f82610s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f82611t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f82612u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f82613v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f82614w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f82615x = 0;
    private boolean C = true;

    private String q(String password) {
        char[] cArr = new char[64];
        new g().a(password.toCharArray(), cArr);
        return String.valueOf(cArr);
    }

    public void A(String pass) {
        this.f82596e = q(pass);
    }

    public void B(long startTime) {
        this.f82614w = startTime;
    }

    public void C(boolean supportRelayK8S) {
        this.C = supportRelayK8S;
    }

    public void D(String usrAudioID) {
        this.B = usrAudioID;
    }

    public void E(String usrAudioName) {
        this.A = usrAudioName;
    }

    public void F(String usrAudioType) {
        this.f82617z = usrAudioType;
    }

    public String a() {
        return this.f82595d;
    }

    public int b() {
        return this.f82607p;
    }

    public int c() {
        return this.f82601j;
    }

    public int[] d() {
        return this.f82616y;
    }

    public String e() {
        return this.f82598g;
    }

    public String f() {
        return this.f82599h;
    }

    public String g() {
        return this.f82597f;
    }

    public int h() {
        return this.f82609r;
    }

    public boolean i() {
        return this.f82610s;
    }

    public String j() {
        return this.f82596e;
    }

    public String k() {
        return this.f82613v;
    }

    public String l() {
        return this.f82612u;
    }

    public long m() {
        return this.f82614w;
    }

    public String n() {
        return this.B;
    }

    public String o() {
        return this.A;
    }

    public String p() {
        return this.f82617z;
    }

    public void r(String admin) {
        this.f82595d = admin;
    }

    public void s(int audioMode) {
        this.f82607p = audioMode;
    }

    public void t(int channelId) {
        this.f82601j = channelId;
    }

    public void u(long endTime) {
        this.f82615x = endTime;
    }

    public void v(int[] eventType) {
        this.f82616y = eventType;
    }

    public void w(String host) {
        this.f82598g = host;
    }

    public void x(String hostP2p) {
        this.f82599h = hostP2p;
    }

    public void y(String id2) {
        this.f82597f = id2;
    }

    public void z(boolean isSubDevice) {
        this.f82610s = isSubDevice;
    }
}
