package se0;

import android.app.Activity;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: InactivityTimer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f88909b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f88908a = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC0723b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScheduledFuture<?> f88910c = null;

    /* JADX INFO: renamed from: se0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InactivityTimer.java */
    private static final class ThreadFactoryC0723b implements ThreadFactory {
        private ThreadFactoryC0723b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            return thread;
        }
    }

    public b(Activity activity) {
        this.f88909b = activity;
        b();
    }

    private void a() {
        ScheduledFuture<?> scheduledFuture = this.f88910c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f88910c = null;
        }
    }

    public void b() {
        a();
        this.f88910c = this.f88908a.schedule(new se0.a(this.f88909b), 300L, TimeUnit.SECONDS);
    }

    public void c() {
        a();
        this.f88908a.shutdown();
    }
}
