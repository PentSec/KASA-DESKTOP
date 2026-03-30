package aa0;

/* JADX INFO: compiled from: P2PStatistics.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f210k;

    public String a() {
        return this.f210k;
    }

    public long b() {
        return this.f209j;
    }

    public long c() {
        return this.f205f;
    }

    public long d() {
        return this.f201b;
    }

    public long e() {
        return this.f208i;
    }

    public void f(String deviceId) {
        this.f200a = deviceId;
    }

    public void g(String failureReason) {
        this.f210k = failureReason;
    }

    public void h(long failureTime) {
        this.f209j = failureTime;
    }

    public void i(long getNatEndTime) {
        this.f203d = getNatEndTime;
    }

    public void j(long getNatStartTime) {
        this.f202c = getNatStartTime;
    }

    public void k(long passthroughEndTime) {
        this.f205f = passthroughEndTime;
    }

    public void l(long passthroughStartTime) {
        this.f204e = passthroughStartTime;
    }

    public void m(long punchEndTime) {
        this.f207h = punchEndTime;
    }

    public void n(long punchStartTime) {
        this.f206g = punchStartTime;
    }

    public void o(long startTime) {
        this.f201b = startTime;
    }

    public void p(long successTime) {
        this.f208i = successTime;
    }

    public String toString() {
        return "P2PStatistics{\ndeviceId='" + this.f200a + "'\n, startTime=" + this.f201b + "\n, getNatStartTime=" + this.f202c + "\n, getNatEndTime=" + this.f203d + "\n, passthroughStartTime=" + this.f204e + "\n, passthroughEndTime=" + this.f205f + "\n, pollStreamStartTime=" + this.f206g + "\n, pollStreamEndTime=" + this.f207h + "\n, successTime=" + this.f208i + "\n, failureTime=" + this.f209j + "\n, getNatTime=" + (this.f203d - this.f202c) + "\n\n, passthroughAllTime=" + (this.f205f - this.f204e) + "\n, allPollStreamAllTime=" + (this.f207h - this.f206g) + "\n, allProcessTime=" + (this.f207h - this.f201b) + "\n}";
    }
}
