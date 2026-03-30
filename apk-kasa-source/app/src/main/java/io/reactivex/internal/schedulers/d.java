package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final RxThreadFactory f79420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final RxThreadFactory f79421f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final c f79424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static boolean f79425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final a f79426k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f79427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<a> f79428d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final TimeUnit f79423h = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f79422g = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f79429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f79430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.a f79431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ScheduledExecutorService f79432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Future<?> f79433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ThreadFactory f79434f;

        a(long j11, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j11) : 0L;
            this.f79429a = nanos;
            this.f79430b = new ConcurrentLinkedQueue<>();
            this.f79431c = new io.reactivex.disposables.a();
            this.f79434f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, d.f79421f);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f79432d = scheduledExecutorServiceNewScheduledThreadPool;
            this.f79433e = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.f79430b.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : this.f79430b) {
                if (cVar.i() > jC) {
                    return;
                }
                if (this.f79430b.remove(cVar)) {
                    this.f79431c.a(cVar);
                }
            }
        }

        c b() {
            if (this.f79431c.isDisposed()) {
                return d.f79424i;
            }
            while (!this.f79430b.isEmpty()) {
                c cVarPoll = this.f79430b.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f79434f);
            this.f79431c.c(cVar);
            return cVar;
        }

        long c() {
            return System.nanoTime();
        }

        void d(c cVar) {
            cVar.j(c() + this.f79429a);
            this.f79430b.offer(cVar);
        }

        void e() {
            this.f79431c.dispose();
            Future<?> future = this.f79433e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f79432d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class b extends w.c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f79436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f79437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f79438d = new AtomicBoolean();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.disposables.a f79435a = new io.reactivex.disposables.a();

        b(a aVar) {
            this.f79436b = aVar;
            this.f79437c = aVar.b();
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            return this.f79435a.isDisposed() ? EmptyDisposable.INSTANCE : this.f79437c.e(runnable, j11, timeUnit, this.f79435a);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f79438d.compareAndSet(false, true)) {
                this.f79435a.dispose();
                if (d.f79425j) {
                    this.f79437c.e(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f79436b.d(this.f79437c);
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79438d.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79436b.d(this.f79437c);
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f79439c;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f79439c = 0L;
        }

        public long i() {
            return this.f79439c;
        }

        public void j(long j11) {
            this.f79439c = j11;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f79424i = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        f79420e = rxThreadFactory;
        f79421f = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        f79425j = Boolean.getBoolean("rx2.io-scheduled-release");
        a aVar = new a(0L, null, rxThreadFactory);
        f79426k = aVar;
        aVar.e();
    }

    public d() {
        this(f79420e);
    }

    @Override // ze0.w
    public w.c b() {
        return new b(this.f79428d.get());
    }

    public void f() {
        a aVar = new a(f79422g, f79423h, this.f79427c);
        if (androidx.lifecycle.c.a(this.f79428d, f79426k, aVar)) {
            return;
        }
        aVar.e();
    }

    public d(ThreadFactory threadFactory) {
        this.f79427c = threadFactory;
        this.f79428d = new AtomicReference<>(f79426k);
        f();
    }
}
