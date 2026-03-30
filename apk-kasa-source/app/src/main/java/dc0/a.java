package dc0;

import ab0.x;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import ec0.l;
import ec0.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import v70.d;

/* JADX INFO: compiled from: VideoDownloadClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements gc0.a, Callable<Boolean> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f74599k = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f74600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Future<Boolean> f74601b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private cc0.a f74607i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f74604e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f74605f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f74606g = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f74602c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f74603d = new ArrayList();

    public a(String deviceIDMD5, cc0.a downloadCallback) {
        this.f74600a = deviceIDMD5;
        this.f74607i = downloadCallback;
    }

    @Override // gc0.a
    public void a(String deviceIDMD5, String tag, long startTime, long endTime) {
        this.f74606g.decrementAndGet();
        d.c(f74599k, "video: " + tag + " download finish");
        Iterator<b> it = this.f74603d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b next = it.next();
            if (next.e().g().equals(tag)) {
                l lVarB = next.b();
                if (lVarB != null) {
                    lVarB.d();
                }
                it.remove();
            }
        }
        synchronized (this.f74605f) {
            this.f74605f.notifyAll();
        }
    }

    @Override // gc0.a
    public void b(String deviceIDMD5, String tag, long startTime, long endTime, Exception e11) {
        cc0.a aVar;
        this.f74606g.decrementAndGet();
        d.c(f74599k, "video: " + tag + " download failed");
        Iterator<b> it = this.f74603d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b next = it.next();
            if (next.e().g().equals(tag)) {
                next.a();
                next.f(e11);
                break;
            }
        }
        if ((e11 instanceof MediaException) && -52407 == ((MediaException) e11).getErrorCode() && (aVar = this.f74607i) != null) {
            aVar.c(deviceIDMD5);
        }
        synchronized (this.f74605f) {
            this.f74605f.notifyAll();
        }
    }

    @Override // gc0.a
    public void c(String deviceIDMD5, String tag, long startTime, long endTime, long framePtsMs, boolean isIframe, byte[] rawData) {
        for (b bVar : this.f74603d) {
            if (bVar.e().g().equals(tag)) {
                l lVarB = bVar.b();
                if (lVarB != null) {
                    lVarB.b(rawData, isIframe, framePtsMs);
                    return;
                }
                return;
            }
        }
    }

    @Override // gc0.a
    public void d(String deviceIDMD5, String tag, long startTime, long endTime) {
        d.c(f74599k, "video: " + tag + " download start");
        for (b bVar : this.f74603d) {
            if (bVar.e().g().equals(tag)) {
                l lVarB = bVar.b();
                if (lVarB != null) {
                    lVarB.e();
                    return;
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        d.c(f74599k, "video download client start");
        while (this.f74602c) {
            if (this.f74603d.size() == 0) {
                synchronized (this.f74604e) {
                    this.f74604e.wait();
                }
            }
            b bVar = this.f74603d.get(0);
            l lVarB = bVar.b();
            if (bVar.c() >= 1) {
                if (lVarB != null) {
                    lVarB.c(bVar.d());
                }
                this.f74603d.remove(0);
                d.c(f74599k, "video: " + bVar.e().g() + " download failed over 2 times，remove download queue");
            } else {
                d.c(f74599k, "video: " + bVar.e().g() + " start download");
                this.f74606g.set(0);
                this.f74606g.incrementAndGet();
                long jA = lVarB != null ? lVarB.a() : 0L;
                if (jA <= 0) {
                    jA = bVar.e().f();
                }
                x.P0().L0(this.f74600a, bVar.e().g(), bVar.e().a(), bVar.e().e(), jA, bVar.e().c(), bVar.e().d(), this);
                if (this.f74606g.get() > 0) {
                    synchronized (this.f74605f) {
                        this.f74605f.wait();
                    }
                } else {
                    continue;
                }
            }
        }
        d.c(f74599k, "video download client terminal");
        return Boolean.TRUE;
    }

    public void f(m videoInfo) {
        if (this.f74602c) {
            x.P0().g0(this.f74600a, videoInfo.g());
            boolean zRemove = this.f74603d.remove(new b(videoInfo, null));
            if (zRemove) {
                this.f74606g.decrementAndGet();
                synchronized (this.f74605f) {
                    this.f74605f.notifyAll();
                }
            }
            d.c(f74599k, "video: " + videoInfo.g() + " cancel download, status: " + zRemove);
        }
    }

    public void g() {
        this.f74602c = false;
        x.P0().J1(this.f74600a);
        synchronized (this.f74604e) {
            this.f74604e.notifyAll();
        }
        synchronized (this.f74605f) {
            this.f74605f.notifyAll();
        }
        Future<Boolean> future = this.f74601b;
        if (future != null) {
            future.cancel(true);
        }
    }

    public void h(Future<Boolean> result) {
        this.f74601b = result;
    }

    public void i(m videoInfo, l callback) {
        if (this.f74602c) {
            b bVar = new b(videoInfo, callback);
            if (this.f74603d.contains(bVar)) {
                return;
            }
            this.f74603d.add(bVar);
            synchronized (this.f74604e) {
                this.f74604e.notifyAll();
            }
            d.c(f74599k, "video: " + videoInfo.g() + " has submit download task");
        }
    }

    public void j(int newClientID) {
        Iterator<b> it = this.f74603d.iterator();
        while (it.hasNext()) {
            it.next().g(newClientID);
        }
    }
}
