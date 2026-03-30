package n90;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MwThreadPool.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadPoolExecutor f83244a;

    /* JADX INFO: compiled from: MwThreadPool.java */
    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f83245a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("Mw-thread-" + this.f83245a.incrementAndGet());
            return thread;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(16, 64, 5000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());
        f83244a = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new a());
    }

    public static void a(Runnable r11) {
        if (r11 != null) {
            f83244a.execute(r11);
        }
    }
}
