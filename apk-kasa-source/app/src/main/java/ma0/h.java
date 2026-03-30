package ma0;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: UDTStatistics.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f82671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile long f82672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile long f82673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile long f82674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile long f82675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile double f82676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile long f82677r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f82681v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f82660a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f82661b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f82662c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f82663d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f82664e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f82665f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f82666g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f82667h = new AtomicInteger(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f82668i = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicInteger f82669j = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f82670k = new AtomicInteger(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<c> f82678s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<f> f82679t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f82680u = true;

    public h(String componentDescription) {
        this.f82671l = componentDescription;
    }

    public void a(c m11) {
        this.f82678s.add(m11);
    }

    public int b() {
        return this.f82668i.get();
    }

    public int c() {
        return this.f82667h.get();
    }

    public int d() {
        return this.f82662c.get();
    }

    public int e() {
        return this.f82665f.get();
    }

    public int f() {
        return this.f82664e.get();
    }

    public int g() {
        return this.f82661b.get();
    }

    public int h() {
        return this.f82660a.get();
    }

    public void i() {
        this.f82668i.incrementAndGet();
    }

    public void j() {
        this.f82667h.incrementAndGet();
    }

    public void k() {
        this.f82669j.incrementAndGet();
    }

    public void l() {
        this.f82670k.incrementAndGet();
    }

    public void m() {
        this.f82663d.incrementAndGet();
    }

    public void n() {
        this.f82665f.incrementAndGet();
    }

    public void o() {
        this.f82664e.incrementAndGet();
    }

    public void p() {
        this.f82661b.incrementAndGet();
    }

    public void q() {
        this.f82666g.incrementAndGet();
    }

    public void r() {
        this.f82660a.incrementAndGet();
    }

    public void s(long congestionWindowSize) {
        this.f82677r = congestionWindowSize;
    }

    public void t(long rate, long linkCapacity) {
        this.f82674o = rate;
        this.f82675p = linkCapacity;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Statistics for ");
        sb2.append(this.f82671l);
        sb2.append("\n");
        sb2.append("Sent data packets: ");
        sb2.append(h());
        sb2.append("\n");
        sb2.append("Received data packets: ");
        sb2.append(g());
        sb2.append("\n");
        sb2.append("Duplicate data packets: ");
        sb2.append(d());
        sb2.append("\n");
        sb2.append("ACK received: ");
        sb2.append(b());
        sb2.append("\n");
        sb2.append("NAK received: ");
        sb2.append(e());
        sb2.append("\n");
        sb2.append("Retransmitted data: ");
        sb2.append(e());
        sb2.append("\n");
        sb2.append("NAK sent: ");
        sb2.append(f());
        sb2.append("\n");
        sb2.append("ACK sent: ");
        sb2.append(c());
        sb2.append("\n");
        if (this.f82672m > 0) {
            sb2.append("RTT ");
            sb2.append(this.f82672m);
            sb2.append(" var. ");
            sb2.append(this.f82673n);
            sb2.append("\n");
        }
        if (this.f82674o > 0) {
            sb2.append("Packet rate: ");
            sb2.append(this.f82674o);
            sb2.append("/sec., link capacity: ");
            sb2.append(this.f82675p);
            sb2.append("/sec.\n");
        }
        if (this.f82663d.get() > 0) {
            sb2.append("Sender without data events: ");
            sb2.append(this.f82663d.get());
            sb2.append("\n");
        }
        if (this.f82669j.get() > 0) {
            sb2.append("CC rate slowdown events: ");
            sb2.append(this.f82669j.get());
            sb2.append("\n");
        }
        if (this.f82670k.get() > 0) {
            sb2.append("CC window slowdown events: ");
            sb2.append(this.f82670k.get());
            sb2.append("\n");
        }
        sb2.append("CC parameter SND:  ");
        sb2.append((int) this.f82676q);
        sb2.append("\n");
        sb2.append("CC parameter CWND: ");
        sb2.append(this.f82677r);
        sb2.append("\n");
        for (c cVar : this.f82678s) {
            sb2.append(cVar.f());
            sb2.append(": ");
            sb2.append(cVar.d());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public void u(long rtt, long rttVar) {
        this.f82672m = rtt;
        this.f82673n = rttVar;
    }

    public void v(double sendPeriod) {
        this.f82676q = sendPeriod;
    }

    public void w() {
        synchronized (this.f82679t) {
            if (this.f82680u) {
                this.f82680u = false;
                this.f82679t.add(new f(true, 0L, this.f82678s));
                this.f82681v = System.currentTimeMillis();
            }
            this.f82679t.add(new f(false, System.currentTimeMillis() - this.f82681v, this.f82678s));
        }
    }
}
