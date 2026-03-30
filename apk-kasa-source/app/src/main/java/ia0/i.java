package ia0;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: UDTReceiver.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {
    private static final String K = "ia0.i";
    public static boolean L = false;
    private Thread A;
    private final boolean D;
    private ma0.c E;
    private ma0.c F;
    private ma0.c G;
    private ma0.c H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f78010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f78011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ma0.h f78012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ka0.e f78013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ka0.b f78014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ka0.c f78015f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile long f78017h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ka0.d f78021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f78022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    long f78023n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f78026q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f78028s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f78030u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f78034y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final BlockingQueue<h> f78035z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile long f78016g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f78018i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile long f78019j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f78020k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f78024o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f78025p = 0 / 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f78027r = ma0.j.b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f78029t = ma0.j.b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f78031v = ma0.j.b() * 100;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f78033x = 360000;
    private volatile boolean B = false;
    private volatile long C = -1;
    private int I = 0;
    private volatile long J = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f78032w = System.currentTimeMillis();

    /* JADX INFO: compiled from: UDTReceiver.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i.this.f78026q = ma0.j.a() + i.this.f78027r;
                i.this.f78028s = (long) (ma0.j.a() + (i.this.f78029t * 1.5d));
                i.this.f78030u = ma0.j.a() + (i.this.f78031v * 2);
                i iVar = i.this;
                iVar.C = iVar.f78011b.a().g();
                while (!i.this.B) {
                    i.this.u();
                }
            } catch (Exception e11) {
                v70.d.b(i.K, e11);
            }
            v70.d.a("STOPPING RECEIVER for " + i.this.f78011b);
        }
    }

    public i(k session, d endpoint) {
        this.f78017h = 0L;
        this.f78010a = endpoint;
        this.f78011b = session;
        this.f78012c = session.k();
        if (!session.l()) {
            throw new IllegalStateException("UDTSession is not ready.");
        }
        this.f78014e = new ka0.b(16);
        this.f78015f = new ka0.c(16);
        this.f78013d = new ka0.e();
        this.f78021l = new ka0.d(16);
        this.f78017h = session.f() - 1;
        this.f78034y = session.g();
        this.f78035z = new ArrayBlockingQueue(session.e() * 4);
        this.D = Boolean.getBoolean("udt.receiver.storeStatistics");
        l();
        D();
    }

    private void D() {
        Thread threadNewThread = ma0.i.a().newThread(new a());
        this.A = threadNewThread;
        threadNewThread.start();
    }

    private com.tplink.libtpp2pstun.libs.udt.packets.a k(long ackNumber) {
        com.tplink.libtpp2pstun.libs.udt.packets.a aVar = new com.tplink.libtpp2pstun.libs.udt.packets.a();
        aVar.t(ackNumber);
        long j11 = this.J + 1;
        this.J = j11;
        aVar.u(j11);
        aVar.z(this.f78024o);
        aVar.B(this.f78025p);
        aVar.v(this.f78034y);
        aVar.f(this.f78011b.d().c());
        aVar.g(this.f78011b);
        return aVar;
    }

    private void l() {
        if (this.D) {
            ma0.c cVar = new ma0.c("UDT receive interval");
            this.E = cVar;
            this.f78012c.a(cVar);
            ma0.c cVar2 = new ma0.c("Data packet interval");
            this.F = cVar2;
            this.f78012c.a(cVar2);
            ma0.c cVar3 = new ma0.c("UDT packet process time");
            this.G = cVar3;
            this.f78012c.a(cVar3);
            ma0.c cVar4 = new ma0.c("Data packet process time");
            this.H = cVar4;
            this.f78012c.a(cVar4);
        }
    }

    protected void A(long currentSequenceNumber) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.f fVar = new com.tplink.libtpp2pstun.libs.udt.packets.f();
        fVar.k(this.f78017h + 1, currentSequenceNumber);
        fVar.g(this.f78011b);
        fVar.f(this.f78011b.d().c());
        long j11 = this.f78017h;
        while (true) {
            j11++;
            if (j11 >= currentSequenceNumber) {
                this.f78010a.d(fVar);
                this.f78012c.o();
                return;
            } else {
                this.f78013d.c(new ka0.f(j11));
            }
        }
    }

    protected void B(List<Long> sequenceNumbers) throws IOException {
        if (sequenceNumbers.size() == 0) {
            return;
        }
        com.tplink.libtpp2pstun.libs.udt.packets.f fVar = new com.tplink.libtpp2pstun.libs.udt.packets.f();
        fVar.l(sequenceNumbers);
        fVar.g(this.f78011b);
        fVar.f(this.f78011b.d().c());
        this.f78010a.d(fVar);
        this.f78012c.o();
    }

    protected void C() throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.h hVar = new com.tplink.libtpp2pstun.libs.udt.packets.h();
        hVar.f(this.f78011b.d().c());
        hVar.g(this.f78011b);
        this.f78010a.d(hVar);
    }

    public void E() throws IOException {
        this.B = true;
        this.f78011b.h().a();
        this.f78011b.h().g().u();
    }

    protected void m(com.tplink.libtpp2pstun.libs.udt.packets.b ack2) {
        ka0.a aVarB = this.f78014e.b(ack2.k());
        if (aVarB != null) {
            this.f78019j = Math.max(aVarB.a(), this.f78019j);
            long jB = aVarB.b();
            long j11 = this.f78024o;
            if (j11 > 0) {
                this.f78024o = ((j11 * 7) + jB) / 8;
            } else {
                this.f78024o = jB;
            }
            long j12 = this.f78025p;
            long jAbs = ((3 * j12) + Math.abs(j12 - jB)) / 4;
            this.f78025p = jAbs;
            long jB2 = (this.f78024o * 4) + jAbs + ma0.j.b();
            this.f78027r = jB2;
            this.f78029t = jB2;
            this.f78012c.u(this.f78024o, this.f78025p);
        }
    }

    protected void n(ja0.a dp2) throws IOException {
        long jM = dp2.m();
        if (this.f78011b.h().e().a(jM, dp2.c())) {
            long jA = ma0.j.a();
            if (jM % 16 == 1 && this.f78016g > 0) {
                this.f78021l.a(Long.valueOf(jA - this.f78016g));
            }
            this.f78015f.a(Long.valueOf(jA));
            this.f78016g = jA;
            if (ma0.e.a(jM, this.f78017h + 1) > 0) {
                A(jM);
            } else if (ma0.e.a(jM, this.f78017h) < 0) {
                this.f78013d.d(jM);
            }
            this.f78012c.p();
            if (ma0.e.a(jM, this.f78017h) > 0) {
                this.f78017h = jM;
            }
            if (this.C <= 0 || ((long) this.I) % this.C != 0) {
                return;
            }
            p(false);
        }
    }

    protected void o() throws IOException {
        E();
    }

    protected void p(boolean isTriggeredByTimer) throws IOException {
        ka0.f fVarB = this.f78013d.b();
        long jF = fVarB == null ? this.f78017h + 1 : fVarB.f();
        if (jF == this.f78019j) {
            return;
        }
        long j11 = this.f78018i;
        if (jF == j11) {
            if (ma0.j.a() - this.f78014e.c(j11) < this.f78024o * 2) {
                return;
            }
        }
        if (!isTriggeredByTimer) {
            z(jF);
        } else {
            this.f78014e.a(new ka0.a(x(jF), jF, ma0.j.a()));
            this.f78018i = jF;
        }
    }

    protected void q() throws IOException {
        if (this.f78011b.h() == null) {
            return;
        }
        j jVarG = this.f78011b.h().g();
        jVarG.n();
        if (this.f78020k <= 16 || System.currentTimeMillis() - this.f78032w <= 360000 || L || this.B) {
            if (!jVarG.j()) {
                y();
            }
            this.f78020k++;
            return;
        }
        C();
        E();
        v70.d.g("Session " + this.f78011b + " expired.");
    }

    protected void r() throws IOException {
        B(this.f78013d.a(this.f78024o, true));
    }

    protected void s(h p11) throws IOException {
        if (p11.K()) {
            if (p11.N() == ControlPacket.ControlPacketType.ACK2.ordinal()) {
                m((com.tplink.libtpp2pstun.libs.udt.packets.b) p11);
                return;
            } else {
                if (p11 instanceof com.tplink.libtpp2pstun.libs.udt.packets.h) {
                    o();
                    return;
                }
                return;
            }
        }
        ja0.a aVar = (ja0.a) p11;
        if (this.D) {
            this.F.c();
            this.H.b();
        }
        n(aVar);
        if (this.D) {
            this.H.c();
            this.F.b();
        }
    }

    protected void t(h p11) throws IOException {
        if (this.D) {
            this.E.c();
        }
        this.f78035z.offer(p11);
        if (this.D) {
            this.E.b();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UDTReceiver ");
        sb2.append(this.f78011b);
        sb2.append("\n");
        sb2.append("LossList: " + this.f78013d);
        return sb2.toString();
    }

    public void u() throws InterruptedException, IOException {
        int iN;
        long jA = ma0.j.a();
        boolean z11 = true;
        if (this.f78026q < jA) {
            this.f78026q = this.f78027r + jA;
            p(true);
        }
        if (this.f78028s < jA) {
            this.f78028s = this.f78029t + jA;
            r();
        }
        if (this.f78030u < jA) {
            this.f78030u = jA + this.f78031v;
            q();
        }
        h hVarPoll = this.f78035z.poll(ma0.j.b() * 20, TimeUnit.MICROSECONDS);
        if (hVarPoll != null) {
            this.f78020k = 1L;
            if (!hVarPoll.K() || ((iN = ((ControlPacket) hVarPoll).N()) != ControlPacket.ControlPacketType.ACK.ordinal() && iN != ControlPacket.ControlPacketType.NAK.ordinal())) {
                z11 = false;
            }
            if (z11) {
                this.f78030u = ma0.j.a() + this.f78031v;
            }
            if (this.D) {
                this.G.b();
            }
            s(hVarPoll);
            if (this.D) {
                this.G.c();
            }
        }
        Thread.yield();
    }

    protected void v() {
        this.f78020k = 0L;
    }

    protected void w() {
        this.f78030u = ma0.j.a() + this.f78031v;
        this.f78020k = 0L;
    }

    protected long x(long ackNumber) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.a aVarK = k(ackNumber);
        long jC = this.f78021l.c();
        this.f78022m = jC;
        aVarK.w(jC);
        long jB = this.f78015f.b();
        this.f78023n = jB;
        aVarK.x(jB);
        this.f78010a.d(aVarK);
        this.f78012c.j();
        this.f78012c.t(this.f78023n, this.f78022m);
        return aVarK.l();
    }

    protected void y() throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.d dVar = new com.tplink.libtpp2pstun.libs.udt.packets.d();
        dVar.f(this.f78011b.d().c());
        dVar.g(this.f78011b);
        this.f78010a.d(dVar);
    }

    protected long z(long ackNumber) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.a aVarK = k(ackNumber);
        this.f78010a.d(aVarK);
        this.f78012c.j();
        return aVarK.l();
    }
}
