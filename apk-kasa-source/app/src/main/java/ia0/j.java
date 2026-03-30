package ia0;

import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UDTSender.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f78037z = "ia0.j";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f78038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f78039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ma0.h f78040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final la0.a f78041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Long, ja0.a> f78042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<ja0.a> f78043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Thread f78044g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile long f78047j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile long f78049l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicReference<CountDownLatch> f78054q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicReference<CountDownLatch> f78055r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f78056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile int f78057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f78058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ma0.c f78059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ma0.c f78060w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ma0.b f78061x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f78062y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f78045h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f78046i = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f78048k = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f78050m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f78051n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f78052o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile CountDownLatch f78053p = new CountDownLatch(1);

    /* JADX INFO: compiled from: UDTSender.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!j.this.f78051n) {
                try {
                    j.this.f78053p.await();
                    j.this.f78052o = false;
                    j.this.s();
                } catch (IOException e11) {
                    e11.printStackTrace();
                    v70.d.b(j.f78037z, e11);
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                }
            }
            v70.d.g("STOPPING SENDER for " + j.this.f78039b);
        }
    }

    public j(k session, d endpoint) {
        this.f78047j = 0L;
        AtomicReference<CountDownLatch> atomicReference = new AtomicReference<>();
        this.f78054q = atomicReference;
        AtomicReference<CountDownLatch> atomicReference2 = new AtomicReference<>();
        this.f78055r = atomicReference2;
        this.f78057t = 0;
        this.f78058u = true;
        if (!session.l()) {
            throw new IllegalStateException("UDTSession is not ready.");
        }
        this.f78038a = endpoint;
        this.f78039b = session;
        this.f78040c = session.k();
        this.f78041d = new la0.a();
        this.f78042e = new ConcurrentHashMap(session.e(), 0.75f, 2);
        this.f78043f = new ArrayBlockingQueue(1000);
        this.f78049l = session.f();
        this.f78047j = session.f() - 1;
        atomicReference.set(new CountDownLatch(1));
        atomicReference2.set(new CountDownLatch(1));
        this.f78056s = Boolean.getBoolean("udt.sender.storeStatistics");
        k();
        f();
    }

    private void f() {
        Thread threadNewThread = ma0.i.a().newThread(new a());
        this.f78044g = threadNewThread;
        threadNewThread.start();
    }

    private void k() {
        if (this.f78056s) {
            ma0.c cVar = new ma0.c("Datagram send time");
            this.f78059v = cVar;
            this.f78040c.a(cVar);
            ma0.c cVar2 = new ma0.c("Datagram send interval");
            this.f78060w = cVar2;
            this.f78040c.a(cVar2);
            ma0.b bVar = new ma0.b("Throughput", this.f78039b.c());
            this.f78061x = bVar;
            this.f78040c.a(bVar);
        }
    }

    private void p(ja0.a p11) throws IOException {
        synchronized (this.f78045h) {
            if (this.f78056s) {
                this.f78060w.c();
                this.f78059v.b();
            }
            this.f78038a.d(p11);
            if (this.f78056s) {
                this.f78059v.c();
                this.f78060w.b();
                this.f78061x.c();
                this.f78061x.b();
            }
            this.f78042e.put(Long.valueOf(p11.m()), p11);
            this.f78046i.incrementAndGet();
        }
        this.f78040c.r();
    }

    public long g() {
        return this.f78047j;
    }

    public long h() {
        this.f78047j = ma0.e.c(this.f78047j);
        return this.f78047j;
    }

    protected void i(Long seqNumber) {
        try {
            ja0.a aVar = this.f78042e.get(seqNumber);
            if (aVar != null) {
                this.f78038a.d(aVar);
                this.f78040c.q();
            }
        } catch (Exception e11) {
            v70.d.b(f78037z, e11);
        }
    }

    boolean j() {
        return !this.f78041d.c();
    }

    protected void l(com.tplink.libtpp2pstun.libs.udt.packets.a acknowledgement) throws IOException {
        boolean z11;
        this.f78054q.get().countDown();
        this.f78055r.get().countDown();
        long jK = acknowledgement.k();
        if ((this.f78039b instanceof ia0.a) && this.f78058u) {
            if (this.f78057t >= 10000) {
                this.f78058u = false;
            } else if (jK / 100000 != this.f78039b.f() / 100000) {
                this.f78040c.i();
                if (this.f78056s) {
                    this.f78040c.w();
                    return;
                }
                return;
            }
        }
        b bVarA = this.f78039b.a();
        long jQ = acknowledgement.q();
        if (jQ > 0) {
            long jR = acknowledgement.r();
            bVarA.h(jQ, jR);
            this.f78040c.u(jQ, jR);
        }
        long jP = acknowledgement.p();
        if (jP > 0) {
            bVarA.i(jP, acknowledgement.n());
            this.f78040c.t(bVarA.d(), bVarA.b());
        }
        bVarA.a(jK);
        this.f78040c.s((long) bVarA.e());
        for (long j11 = this.f78049l; j11 < jK; j11++) {
            synchronized (this.f78045h) {
                z11 = this.f78042e.remove(Long.valueOf(j11)) != null;
            }
            if (z11) {
                this.f78046i.decrementAndGet();
                this.f78057t++;
            }
        }
        this.f78049l = Math.max(this.f78049l, jK);
        q(jK);
        this.f78040c.i();
        if (this.f78056s) {
            this.f78040c.w();
        }
    }

    protected void m(com.tplink.libtpp2pstun.libs.udt.packets.f nak) {
        Iterator<Integer> it = nak.p().iterator();
        while (it.hasNext()) {
            this.f78041d.b(Long.valueOf(it.next().intValue()));
        }
        this.f78039b.a().f(nak.p());
        this.f78039b.h().f().w();
        this.f78040c.n();
    }

    protected void n() {
        synchronized (this.f78045h) {
            Iterator<Long> it = this.f78042e.keySet().iterator();
            while (it.hasNext()) {
                this.f78041d.b(it.next());
            }
        }
    }

    protected void o(h p11) throws IOException {
        if (p11 instanceof com.tplink.libtpp2pstun.libs.udt.packets.a) {
            l((com.tplink.libtpp2pstun.libs.udt.packets.a) p11);
        } else if (p11 instanceof com.tplink.libtpp2pstun.libs.udt.packets.f) {
            m((com.tplink.libtpp2pstun.libs.udt.packets.f) p11);
        } else if (p11 instanceof com.tplink.libtpp2pstun.libs.udt.packets.d) {
            this.f78039b.h().f().v();
        }
    }

    protected void q(long ackSequenceNumber) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.b bVar = new com.tplink.libtpp2pstun.libs.udt.packets.b();
        bVar.l(ackSequenceNumber);
        bVar.g(this.f78039b);
        bVar.f(this.f78039b.d().c());
        this.f78038a.d(bVar);
    }

    protected boolean r(ja0.a p11, int timeout, TimeUnit units) throws InterruptedException, IOException {
        if (!this.f78050m) {
            t();
        }
        return this.f78043f.offer(p11, timeout, units);
    }

    public void s() throws InterruptedException, IOException {
        while (!this.f78051n && !this.f78052o) {
            this.f78062y = ma0.j.a();
            if (this.f78041d.c()) {
                int i11 = this.f78046i.get();
                double d11 = i11;
                if (d11 >= this.f78039b.a().e() || i11 >= this.f78039b.e()) {
                    if (d11 >= this.f78039b.a().e()) {
                        this.f78040c.l();
                    }
                    v();
                } else {
                    ja0.a aVarPoll = this.f78043f.poll(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MICROSECONDS);
                    if (aVarPoll != null) {
                        p(aVarPoll);
                        this.f78048k = aVarPoll.m();
                    } else {
                        this.f78040c.m();
                    }
                }
            } else {
                i(this.f78041d.a());
            }
            if (this.f78048k % 16 != 0) {
                long jC = (long) this.f78039b.a().c();
                long jA = ma0.j.a() - this.f78062y;
                int i12 = 0;
                while (jC - jA > 0) {
                    if (i12 == 0) {
                        this.f78040c.k();
                        i12++;
                    }
                    jA = ma0.j.a() - this.f78062y;
                    if (this.f78051n) {
                        return;
                    }
                }
            }
        }
    }

    public void t() {
        v70.d.g("Starting sender for " + this.f78039b);
        this.f78053p.countDown();
        this.f78050m = true;
    }

    public void u() {
        this.f78051n = true;
    }

    public void v() throws InterruptedException {
        this.f78054q.set(new CountDownLatch(1));
        this.f78054q.get().await(2L, TimeUnit.MILLISECONDS);
    }
}
