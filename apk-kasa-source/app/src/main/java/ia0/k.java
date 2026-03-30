package ia0;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.net.DatagramPacket;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: UDTSession.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f78064o = "ia0.k";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final AtomicLong f78065p = new AtomicLong(new Random().nextInt(5000) + 20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile boolean f78066a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile h f78068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile l f78069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ma0.h f78070e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final b f78072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DatagramPacket f78073h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final ja0.b f78075j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f78079n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f78067b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f78071f = 2097152;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f78074i = 1024;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f78076k = 1400;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Long f78077l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final long f78078m = f78065p.incrementAndGet();

    public k(String description, ja0.b destination) {
        Object fVar;
        this.f78070e = new ma0.h(description);
        this.f78075j = destination;
        this.f78073h = new DatagramPacket(new byte[0], 0, destination.a(), destination.b());
        String property = System.getProperty("udt.congestioncontrol.class", f.class.getName());
        try {
            fVar = Class.forName(property).getDeclaredConstructor(k.class).newInstance(this);
        } catch (Exception e11) {
            v70.d.c(f78064o, "Can't setup congestion control class <" + property + ">, using default.\n" + e11);
            fVar = new f(this);
        }
        b bVar = (b) fVar;
        this.f78072g = bVar;
        v70.d.a("Using " + bVar.getClass().getName());
    }

    public b a() {
        return this.f78072g;
    }

    public DatagramPacket b() {
        return this.f78073h;
    }

    public int c() {
        return this.f78076k;
    }

    public ja0.b d() {
        return this.f78075j;
    }

    public int e() {
        return this.f78074i;
    }

    public synchronized long f() {
        if (this.f78077l == null) {
            this.f78077l = 1L;
        }
        return this.f78077l.longValue();
    }

    public int g() {
        return this.f78071f;
    }

    public l h() {
        return this.f78069d;
    }

    public long i() {
        return this.f78078m;
    }

    public int j() {
        return this.f78067b;
    }

    public ma0.h k() {
        return this.f78070e;
    }

    public boolean l() {
        return this.f78067b == 2;
    }

    public abstract void m(h packet, ja0.b peer);

    public void n(int datagramSize) {
        this.f78076k = datagramSize;
    }

    public synchronized void o(long initialSequenceNumber) {
        this.f78077l = Long.valueOf(initialSequenceNumber);
    }

    public void p(int state) {
        v70.d.g(toString() + " connection state CHANGED to <" + state + SimpleComparison.GREATER_THAN_OPERATION);
        this.f78067b = state;
    }

    public String toString() {
        return super.toString() + " [socketID=" + this.f78078m + " ]";
    }
}
