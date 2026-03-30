package cc0;

import ab0.x;
import androidx.annotation.NonNull;
import ec0.l;
import ec0.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: VideoDownloadClientManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, dc0.a> f1913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cc0.a f1914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f1915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1916d;

    /* JADX INFO: compiled from: VideoDownloadClientManager.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f1917a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("videoDownload-" + this.f1917a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: renamed from: cc0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoDownloadClientManager.java */
    private static class C0049b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1919a = new b(null);
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    public static b b() {
        return C0049b.f1919a;
    }

    public void a(m info) {
        dc0.a aVar = this.f1913a.get(info.b());
        if (aVar != null) {
            aVar.f(info);
        }
    }

    public void c(String deviceIDMD5) {
        dc0.a aVarRemove = this.f1913a.remove(deviceIDMD5);
        if (aVarRemove != null) {
            aVarRemove.g();
        }
        x.P0().K1(deviceIDMD5);
    }

    public void d(cc0.a callback) {
        this.f1914b = callback;
    }

    public void e(m info, l callback) {
        String strB = info.b();
        dc0.a aVar = this.f1913a.get(strB);
        if (aVar == null) {
            synchronized (this.f1916d) {
                aVar = new dc0.a(strB, this.f1914b);
                aVar.h(this.f1915c.submit(aVar));
                this.f1913a.put(strB, aVar);
            }
        }
        aVar.i(info, callback);
    }

    public void f(String deviceIDMD5, int newClientID) {
        dc0.a aVar = this.f1913a.get(deviceIDMD5);
        if (aVar != null) {
            aVar.j(newClientID);
        }
    }

    private b() {
        this.f1916d = new Object();
        this.f1913a = new ConcurrentHashMap();
        this.f1915c = Executors.newCachedThreadPool(new a());
    }
}
