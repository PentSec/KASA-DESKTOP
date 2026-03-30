package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final RxThreadFactory f79448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final ScheduledExecutorService f79449f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f79450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f79451d;

    /* JADX INFO: compiled from: SingleScheduler.java */
    static final class a extends w.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ScheduledExecutorService f79452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.a f79453b = new io.reactivex.disposables.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f79454c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f79452a = scheduledExecutorService;
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            if (this.f79454c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(if0.a.u(runnable), this.f79453b);
            this.f79453b.c(scheduledRunnable);
            try {
                scheduledRunnable.setFuture(j11 <= 0 ? this.f79452a.submit((Callable) scheduledRunnable) : this.f79452a.schedule((Callable) scheduledRunnable, j11, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e11) {
                dispose();
                if0.a.r(e11);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f79454c) {
                return;
            }
            this.f79454c = true;
            this.f79453b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79454c;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f79449f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f79448e = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public i() {
        this(f79448e);
    }

    static ScheduledExecutorService f(ThreadFactory threadFactory) {
        return h.a(threadFactory);
    }

    @Override // ze0.w
    public w.c b() {
        return new a(this.f79451d.get());
    }

    @Override // ze0.w
    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(if0.a.u(runnable));
        try {
            scheduledDirectTask.setFuture(j11 <= 0 ? this.f79451d.get().submit(scheduledDirectTask) : this.f79451d.get().schedule(scheduledDirectTask, j11, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e11) {
            if0.a.r(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // ze0.w
    public io.reactivex.disposables.b e(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        Runnable runnableU = if0.a.u(runnable);
        if (j12 > 0) {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableU);
            try {
                scheduledDirectPeriodicTask.setFuture(this.f79451d.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e11) {
                if0.a.r(e11);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.f79451d.get();
        c cVar = new c(runnableU, scheduledExecutorService);
        try {
            cVar.b(j11 <= 0 ? scheduledExecutorService.submit(cVar) : scheduledExecutorService.schedule(cVar, j11, timeUnit));
            return cVar;
        } catch (RejectedExecutionException e12) {
            if0.a.r(e12);
            return EmptyDisposable.INSTANCE;
        }
    }

    public i(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f79451d = atomicReference;
        this.f79450c = threadFactory;
        atomicReference.lazySet(f(threadFactory));
    }
}
