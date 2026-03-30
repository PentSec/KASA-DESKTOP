package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import ze0.w;

/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends w.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f79442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f79443b;

    public f(ThreadFactory threadFactory) {
        this.f79442a = h.a(threadFactory);
    }

    @Override // ze0.w.c
    public io.reactivex.disposables.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // ze0.w.c
    public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
        return this.f79443b ? EmptyDisposable.INSTANCE : e(runnable, j11, timeUnit, null);
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.f79443b) {
            return;
        }
        this.f79443b = true;
        this.f79442a.shutdownNow();
    }

    public ScheduledRunnable e(Runnable runnable, long j11, TimeUnit timeUnit, ef0.a aVar) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(if0.a.u(runnable), aVar);
        if (aVar != null && !aVar.c(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            scheduledRunnable.setFuture(j11 <= 0 ? this.f79442a.submit((Callable) scheduledRunnable) : this.f79442a.schedule((Callable) scheduledRunnable, j11, timeUnit));
        } catch (RejectedExecutionException e11) {
            if (aVar != null) {
                aVar.a(scheduledRunnable);
            }
            if0.a.r(e11);
        }
        return scheduledRunnable;
    }

    public io.reactivex.disposables.b f(Runnable runnable, long j11, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(if0.a.u(runnable));
        try {
            scheduledDirectTask.setFuture(j11 <= 0 ? this.f79442a.submit(scheduledDirectTask) : this.f79442a.schedule(scheduledDirectTask, j11, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e11) {
            if0.a.r(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    public io.reactivex.disposables.b g(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        Runnable runnableU = if0.a.u(runnable);
        if (j12 <= 0) {
            c cVar = new c(runnableU, this.f79442a);
            try {
                cVar.b(j11 <= 0 ? this.f79442a.submit(cVar) : this.f79442a.schedule(cVar, j11, timeUnit));
                return cVar;
            } catch (RejectedExecutionException e11) {
                if0.a.r(e11);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableU);
        try {
            scheduledDirectPeriodicTask.setFuture(this.f79442a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e12) {
            if0.a.r(e12);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void h() {
        if (this.f79443b) {
            return;
        }
        this.f79443b = true;
        this.f79442a.shutdown();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f79443b;
    }
}
