package ia0;

import java.util.List;

/* JADX INFO: compiled from: UDTCongestionControl.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final k f77980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ma0.h f77981b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f77989j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    long f77993n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f77982c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f77983d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f77984e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected double f77985f = 1.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected double f77986g = 16.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f77987h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f77988i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f77990k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long f77991l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f77992m = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f77994o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected long f77995p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f77996q = 1400;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final double f77997r = 1.0714285714285715E-9d;

    public f(k session) {
        this.f77980a = session;
        this.f77981b = session.k();
        this.f77989j = session.f() - 1;
    }

    private double j() {
        double d11 = this.f77984e - (1000000.0d / this.f77985f);
        if (d11 <= 0.0d) {
            return 7.142857142857143E-4d;
        }
        return Math.max(Math.pow(10.0d, Math.ceil(Math.log10(d11 * 1400.0d * 8.0d))) * 1.0714285714285715E-9d, 0.0d);
    }

    @Override // ia0.b
    public void a(long ackSeqno) {
        if (this.f77987h) {
            double d11 = this.f77986g + (ackSeqno - this.f77988i);
            this.f77986g = d11;
            this.f77988i = ackSeqno;
            if (d11 > this.f77980a.e()) {
                this.f77987h = false;
                long j11 = this.f77983d;
                if (j11 > 0) {
                    this.f77985f = 1000000.0d / j11;
                } else {
                    this.f77985f = this.f77986g / (this.f77982c + ma0.j.c());
                }
            }
        } else {
            this.f77986g = ((long) ((this.f77983d / 1000000.0d) * (this.f77982c + ma0.j.c()))) + 16;
        }
        if (this.f77987h) {
            return;
        }
        if (this.f77994o) {
            this.f77994o = false;
            return;
        }
        double dC = (ma0.j.c() / ((this.f77985f * j()) + ma0.j.c())) * this.f77985f;
        this.f77985f = dC;
        this.f77981b.v(dC);
    }

    @Override // ia0.b
    public long b() {
        return this.f77984e;
    }

    @Override // ia0.b
    public double c() {
        return this.f77985f;
    }

    @Override // ia0.b
    public long d() {
        return this.f77983d;
    }

    @Override // ia0.b
    public double e() {
        return this.f77986g;
    }

    @Override // ia0.b
    public void f(List<Integer> lossInfo) {
        this.f77994o = true;
        long jIntValue = lossInfo.get(0).intValue();
        this.f77990k++;
        if (this.f77987h) {
            long j11 = this.f77983d;
            if (j11 > 0) {
                this.f77985f = 100000.0d / j11;
            } else {
                this.f77985f = this.f77986g / (this.f77982c + ma0.j.b());
            }
            this.f77987h = false;
            return;
        }
        long jG = this.f77980a.h().g().g();
        if (jIntValue > this.f77989j) {
            this.f77985f = Math.ceil(this.f77985f * 1.125d);
            this.f77993n = (int) Math.ceil((this.f77993n * 0.875d) + (this.f77990k * 0.125d));
            this.f77990k = 1L;
            this.f77991l = 1L;
            this.f77992m = (int) Math.ceil(((r0 - 1) * Math.random()) + 1.0d);
            this.f77989j = jG;
        } else {
            long j12 = this.f77991l;
            if (j12 <= 5 && this.f77990k == j12 * this.f77992m) {
                this.f77985f = Math.ceil(this.f77985f * 1.125d);
                this.f77991l++;
                this.f77989j = jG;
            }
        }
        this.f77981b.v(this.f77985f);
    }

    @Override // ia0.b
    public long g() {
        return this.f77995p;
    }

    @Override // ia0.b
    public void h(long rtt, long rttVar) {
        this.f77982c = rtt;
    }

    @Override // ia0.b
    public void i(long rate, long linkCapacity) {
        long j11 = this.f77983d;
        if (j11 > 0) {
            this.f77983d = ((j11 * 7) + rate) / 8;
        } else {
            this.f77983d = rate;
        }
        long j12 = this.f77984e;
        if (j12 > 0) {
            this.f77984e = ((j12 * 7) + linkCapacity) / 8;
        } else {
            this.f77984e = linkCapacity;
        }
    }

    @Override // ia0.b
    public void init() {
    }
}
