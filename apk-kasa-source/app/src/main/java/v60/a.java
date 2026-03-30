package v60;

import ab0.x;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import x60.c;
import x60.d;

/* JADX INFO: compiled from: ImageDownloadClientManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, w60.a> f91242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f91243b;

    /* JADX INFO: renamed from: v60.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageDownloadClientManager.java */
    class ThreadFactoryC0764a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f91244a = new AtomicInteger(0);

        ThreadFactoryC0764a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("imageDownload-" + this.f91244a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: ImageDownloadClientManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f91246a = new a(null);
    }

    /* synthetic */ a(ThreadFactoryC0764a threadFactoryC0764a) {
        this();
    }

    public static a b() {
        return b.f91246a;
    }

    public void a(d info) {
        w60.a aVar = this.f91242a.get(info.b());
        if (aVar != null) {
            aVar.d(info);
        }
    }

    public void c() {
        Iterator<w60.a> it = this.f91242a.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        this.f91242a.clear();
        x.P0().w1();
    }

    public void d(d info, c callback) {
        String strB = info.b();
        w60.a aVar = this.f91242a.get(strB);
        if (aVar == null) {
            synchronized (this) {
                aVar = new w60.a(strB);
                aVar.f(this.f91243b.submit(aVar));
                this.f91242a.put(strB, aVar);
            }
        }
        aVar.g(info, callback);
    }

    private a() {
        this.f91242a = new ConcurrentHashMap();
        this.f91243b = Executors.newCachedThreadPool(new ThreadFactoryC0764a());
    }
}
