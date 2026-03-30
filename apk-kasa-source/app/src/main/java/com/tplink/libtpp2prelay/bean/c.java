package com.tplink.libtpp2prelay.bean;

/* JADX INFO: compiled from: RelayStatistics.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f71125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f71126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f71129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f71130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f71131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f71132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f71133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f71134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f71135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f71136n;

    public String a() {
        return this.f71136n;
    }

    public long b() {
        return this.f71135m;
    }

    public long c() {
        return this.f71129g;
    }

    public long d() {
        return this.f71126d ? this.f71124b == 0 ? this.f71131i : this.f71129g : this.f71133k;
    }

    public int e() {
        return this.f71124b;
    }

    public long f() {
        return this.f71125c;
    }

    public long g() {
        return this.f71134l;
    }

    public boolean h() {
        return this.f71126d;
    }

    public void i(String deviceId) {
        this.f71123a = deviceId;
    }

    public void j(String failureReason) {
        this.f71136n = failureReason;
    }

    public void k(long failureTimestamp) {
        this.f71135m = failureTimestamp;
    }

    public void l(long getUrlEndTimestamp) {
        this.f71129g = getUrlEndTimestamp;
    }

    public void m(long getUrlStartTimestamp) {
        this.f71128f = getUrlStartTimestamp;
    }

    public void n(long passthroughEndTimeStamp) {
        this.f71131i = passthroughEndTimeStamp;
    }

    public void o(long passthroughStartTimestamp) {
        this.f71130h = passthroughStartTimestamp;
    }

    public void p(long pollStreamEndTimestamp) {
        this.f71133k = pollStreamEndTimestamp;
    }

    public void q(long pollStreamStartTimestamp) {
        this.f71132j = pollStreamStartTimestamp;
    }

    public void r(boolean preCoon) {
        this.f71126d = preCoon;
    }

    public void s(int relayMode) {
        this.f71124b = relayMode;
    }

    public void t(long startTime) {
        this.f71125c = startTime;
    }

    public String toString() {
        return "RelayStatistics{\ndeviceId='" + this.f71123a + "'\n, relayMode=" + this.f71124b + "\n, startTime=" + this.f71125c + "\n, usingPreCoon=" + this.f71127e + "\n, getUrlStartTimestamp=" + this.f71128f + "\n, getUrlEndTimestamp=" + this.f71129g + "\n, passthroughStartTimestamp=" + this.f71130h + "\n, passthroughEndTimeStamp=" + this.f71131i + "\n, pollStreamTimestamp=" + this.f71132j + "\n, pollStreamEndTimestamp=" + this.f71133k + "\n, successTimestamp=" + this.f71134l + "\n, failureTimestamp=" + this.f71135m + "\n\n, getUrlTime=" + (this.f71129g - this.f71128f) + "\n, passthroughAllTime=" + (this.f71131i - this.f71130h) + "\n, pollStreamAllTime=" + (this.f71133k - this.f71132j) + "\n, allProcessTime=" + (this.f71133k - this.f71125c) + "\n}";
    }

    public void u(long successTimestamp) {
        this.f71134l = successTimestamp;
    }

    public void v(int usingPreCoon) {
        this.f71127e = usingPreCoon;
    }
}
