package c50;

import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.module.AEC;
import com.tplink.libtpaudioprocess.module.AECM;
import com.tplink.libtpaudioprocess.module.AGC;
import com.tplink.libtpaudioprocess.module.EQ;
import com.tplink.libtpaudioprocess.module.HS;
import com.tplink.libtpaudioprocess.module.NS;
import com.tplink.libtpaudioprocess.module.VAD;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AudioProcessClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T extends AudioProcessFrame> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0045a<T> f1643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f1644c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Queue<T> f1648g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Thread f1649i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f1653q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d<T>> f1642a = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinkedBlockingQueue<T> f1645d = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedBlockingQueue<T> f1646e = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f1647f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f1650k = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c50.b f1651o = new c50.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f1652p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f1654r = false;

    /* JADX INFO: renamed from: c50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioProcessClient.java */
    public interface InterfaceC0045a<T extends AudioProcessFrame> {
        void a(T frame);
    }

    /* JADX INFO: compiled from: AudioProcessClient.java */
    public interface b {
        void a(long updateTimeMs);
    }

    private void a(d<T> newProcessor) {
        if (this.f1642a.isEmpty()) {
            newProcessor.m(this.f1645d);
            newProcessor.n(this.f1646e);
        } else {
            d<T> dVar = this.f1642a.get(r0.size() - 1);
            dVar.n(new LinkedList());
            dVar.c().addAll(this.f1646e);
            this.f1646e.clear();
            newProcessor.m(dVar.c());
            newProcessor.n(this.f1646e);
        }
        this.f1642a.add(newProcessor);
    }

    private void b() {
        for (d<T> dVar : this.f1642a) {
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    private void e() throws InterruptedException {
        boolean z11;
        while (!this.f1652p) {
            synchronized (this.f1650k) {
                if (this.f1652p) {
                    return;
                }
                if (this.f1645d != null) {
                    if (this.f1654r) {
                        this.f1654r = false;
                        b();
                    }
                    g("skip process", "processThread start processing");
                    if (this.f1642a.isEmpty()) {
                        T tPoll = this.f1645d.poll();
                        if (tPoll != null) {
                            this.f1646e.offer(tPoll);
                        }
                        z11 = true;
                    } else {
                        z11 = true;
                        for (d<T> dVar : this.f1642a) {
                            if (dVar != null) {
                                dVar.k();
                                if (!dVar.f()) {
                                    z11 = false;
                                }
                            }
                        }
                    }
                    if (this.f1643b != null) {
                        while (!this.f1646e.isEmpty() && !this.f1652p) {
                            T tPoll2 = this.f1646e.poll();
                            if (tPoll2 != null) {
                                this.f1643b.a(tPoll2);
                            }
                        }
                    }
                    if (z11) {
                        this.f1647f.set(true);
                        this.f1650k.wait();
                    }
                }
            }
        }
    }

    private void f(String msg) {
        c.a("AudioProcessClient", msg);
    }

    public void A() {
        if (this.f1649i != null) {
            f("processThread.interrupt()");
            this.f1652p = true;
            this.f1649i.interrupt();
        }
    }

    public void c(int i11) {
        d<T> ns2;
        if (this.f1651o.a(i11)) {
            throw new IllegalStateException("Already enable algorithm " + i11);
        }
        this.f1651o.b(i11, true);
        f("enableAlgorithm: " + i11);
        v70.d.e("AudioProcessClient", "enableAlgorithm: " + i11);
        synchronized (this.f1650k) {
            try {
                if (i11 == 0) {
                    AECM aecm = new AECM(this.f1651o);
                    aecm.u(this.f1648g);
                    aecm.o(this.f1644c);
                    ns2 = aecm;
                } else if (i11 == 1) {
                    AEC aec = new AEC(this.f1651o);
                    aec.v(this.f1648g);
                    aec.o(this.f1644c);
                    ns2 = aec;
                } else {
                    ns2 = i11 == 2 ? new NS<>(this.f1651o) : i11 == 6 ? new HS<>(this.f1651o) : i11 == 3 ? new VAD<>(this.f1651o) : i11 == 4 ? new EQ<>(this.f1651o) : i11 == 5 ? new AGC<>(this.f1651o) : i11 == 7 ? new d50.a<>(this.f1651o) : null;
                }
                a(ns2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void d() {
        synchronized (this.f1650k) {
            this.f1654r = true;
        }
    }

    protected void g(String description, String msg) {
        c.c("AudioProcessClient", description, msg);
    }

    public void h(boolean disable) {
        if (this.f1651o.a(5)) {
            for (int size = this.f1642a.size() - 1; size >= 0; size--) {
                d<T> dVar = this.f1642a.get(size);
                if (dVar instanceof AGC) {
                    ((AGC) dVar).t(disable);
                    return;
                }
            }
        }
    }

    public void i(int mode, boolean reduce, boolean useVad) {
        q(mode);
        r(reduce);
        if (this.f1651o.a(6)) {
            for (int size = this.f1642a.size() - 1; size >= 0; size--) {
                d<T> dVar = this.f1642a.get(size);
                if (dVar instanceof HS) {
                    ((HS) dVar).u(mode, reduce, useVad);
                    return;
                }
            }
        }
    }

    public void j(boolean motorRunning) {
        this.f1653q = motorRunning;
        if (this.f1651o.a(2)) {
            for (int size = this.f1642a.size() - 1; size >= 0; size--) {
                d<T> dVar = this.f1642a.get(size);
                if (dVar instanceof NS) {
                    ((NS) dVar).t(motorRunning);
                    return;
                }
            }
        }
    }

    public void k(T inputData) {
        boolean z11;
        this.f1645d.add(inputData);
        for (boolean z12 = false; !z12; z12 = z11) {
            synchronized (this.f1650k) {
                if (this.f1645d == null) {
                    return;
                }
                if (this.f1654r) {
                    this.f1654r = false;
                    b();
                }
                z11 = true;
                if (this.f1642a.isEmpty()) {
                    T tPoll = this.f1645d.poll();
                    if (tPoll != null) {
                        this.f1646e.offer(tPoll);
                    }
                } else {
                    for (d<T> dVar : this.f1642a) {
                        if (dVar != null) {
                            dVar.k();
                            if (!dVar.f()) {
                                z11 = false;
                            }
                        }
                    }
                }
                if (this.f1643b != null) {
                    while (!this.f1646e.isEmpty()) {
                        T tPoll2 = this.f1646e.poll();
                        if (tPoll2 != null) {
                            this.f1643b.a(tPoll2);
                        }
                    }
                }
            }
        }
    }

    public void l(T data) {
        this.f1645d.offer(data);
        if (this.f1647f.get()) {
            synchronized (this.f1650k) {
                this.f1650k.notifyAll();
            }
        }
    }

    public void m(boolean enable, int targetLevel, int compressionGain) {
        this.f1651o.f1661g = new b.a(enable, targetLevel, compressionGain);
    }

    public void n(int agcMode) {
        b.a aVar = this.f1651o.f1661g;
        if (aVar != null) {
            aVar.f1667d = agcMode;
        }
    }

    public void o(float farValue) {
        if (this.f1651o.a(1)) {
            for (int size = this.f1642a.size() - 1; size >= 0; size--) {
                d<T> dVar = this.f1642a.get(size);
                if (dVar instanceof AEC) {
                    ((AEC) dVar).u(farValue);
                    return;
                }
            }
        }
    }

    public void p(InterfaceC0045a<T> frameProcessedListener) {
        this.f1643b = frameProcessedListener;
        f("frameProcessedListener = " + frameProcessedListener);
    }

    public void q(int mode) {
        this.f1651o.f1659e = mode == 0 ? 0 : 1;
    }

    public void r(boolean reduce) {
        this.f1651o.f1660f = reduce;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            e();
        } catch (InterruptedException unused) {
        }
    }

    public void s(int sampleRate) {
        this.f1651o.f1655a = sampleRate;
        f("inputSampleRate = " + sampleRate);
    }

    public void t(int size) {
        this.f1651o.f1662h = size;
    }

    public void u(Queue<T> refQueue) {
        this.f1648g = refQueue;
        f("refQueue = " + refQueue.toString());
    }

    public void v(b mBufferFlushListener) {
        this.f1644c = mBufferFlushListener;
    }

    public void w(boolean useAEC) {
        this.f1651o.f1657c = useAEC;
    }

    public void x(boolean useVad) {
        this.f1651o.f1658d = useVad;
    }

    public void y() {
        Thread thread = this.f1649i;
        if (thread == null || !thread.isAlive()) {
            this.f1649i = new Thread(this, "AudioProcess");
        }
        f("processThread.start()");
        this.f1649i.start();
    }

    public void z() {
        if (this.f1651o.a(1)) {
            for (int size = this.f1642a.size() - 1; size >= 0; size--) {
                d<T> dVar = this.f1642a.get(size);
                if (dVar instanceof AEC) {
                    ((AEC) dVar).w();
                    return;
                } else {
                    if (dVar instanceof AECM) {
                        ((AECM) dVar).v();
                        return;
                    }
                }
            }
        }
    }
}
