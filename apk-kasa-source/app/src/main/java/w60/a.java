package w60;

import ab0.x;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import v70.d;
import x60.c;

/* JADX INFO: compiled from: ImageDownloadClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements z60.a, Callable<Boolean> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f92021i = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Future<Boolean> f92023b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f92026e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f92027f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f92028g = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92024c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f92025d = new ArrayList();

    public a(String deviceIDMD5) {
        this.f92022a = deviceIDMD5;
    }

    @Override // z60.a
    public void a(String deviceIDMD5, String fileId, int mediaType, byte[] imageData) {
        this.f92028g.decrementAndGet();
        d.c(f92021i, "image: " + fileId + " download success");
        Iterator<b> it = this.f92025d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b next = it.next();
            x60.d dVarD = next.d();
            if (dVarD.b().equals(deviceIDMD5) && dVarD.c().equals(fileId) && dVarD.d() == mediaType) {
                c cVarB = next.b();
                if (cVarB != null) {
                    cVarB.b(imageData);
                }
                it.remove();
            }
        }
        synchronized (this.f92027f) {
            this.f92027f.notifyAll();
        }
    }

    @Override // z60.a
    public void b(String deviceIDMD5, String fileId, int mediaType, Exception e11) {
        if (TextUtils.isEmpty(fileId) || TextUtils.isEmpty(deviceIDMD5)) {
            return;
        }
        this.f92028g.decrementAndGet();
        d.c(f92021i, "image: " + fileId + " download failed " + e11.toString());
        Iterator<b> it = this.f92025d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b next = it.next();
            x60.d dVarD = next.d();
            if (dVarD.b().equals(deviceIDMD5) && dVarD.c().equals(fileId) && dVarD.d() == mediaType) {
                next.a();
                break;
            }
        }
        synchronized (this.f92027f) {
            this.f92027f.notifyAll();
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        d.c(f92021i, "image download client start");
        while (this.f92024c) {
            if (this.f92025d.size() == 0) {
                synchronized (this.f92026e) {
                    this.f92026e.wait();
                }
            }
            b bVar = this.f92025d.get(0);
            if (bVar.c() >= 3) {
                c cVarB = bVar.b();
                if (cVarB != null) {
                    cVarB.b(null);
                }
                this.f92025d.remove(0);
                d.c(f92021i, "image: " + bVar.d().c() + " download failed over 3 times，remove download queue");
            } else {
                d.c(f92021i, "image: " + bVar.d().c() + " start download");
                this.f92028g.set(0);
                this.f92028g.incrementAndGet();
                x.P0().G0(this.f92022a, bVar.d().a(), bVar.d().d(), bVar.d().c(), this);
                if (this.f92028g.get() > 0) {
                    synchronized (this.f92027f) {
                        this.f92027f.wait();
                    }
                } else {
                    continue;
                }
            }
        }
        d.c(f92021i, "image download client terminal");
        return Boolean.TRUE;
    }

    public void d(x60.d imageInfo) {
        if (this.f92024c) {
            this.f92025d.remove(new b(imageInfo, null));
            d.c(f92021i, "image: " + imageInfo.c() + " remove from download queue");
        }
    }

    public void e() {
        this.f92024c = false;
        x.P0().B1(this.f92022a);
        synchronized (this.f92026e) {
            this.f92026e.notifyAll();
        }
        synchronized (this.f92027f) {
            this.f92027f.notifyAll();
        }
        Future<Boolean> future = this.f92023b;
        if (future != null) {
            future.cancel(true);
        }
    }

    public void f(Future<Boolean> result) {
        this.f92023b = result;
    }

    public void g(x60.d imageInfo, c callback) {
        if (this.f92024c) {
            b bVar = new b(imageInfo, callback);
            if (this.f92025d.contains(bVar)) {
                return;
            }
            this.f92025d.add(bVar);
            synchronized (this.f92026e) {
                this.f92026e.notifyAll();
            }
            d.c(f92021i, "image: " + imageInfo.c() + " has submit download task");
        }
    }
}
