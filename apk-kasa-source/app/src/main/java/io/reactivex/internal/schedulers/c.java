package io.reactivex.internal.schedulers;

import io.reactivex.internal.functions.Functions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: InstantPeriodicTask.java */
/* JADX INFO: loaded from: classes2.dex */
final class c implements Callable<Void>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final FutureTask<Void> f79414f = new FutureTask<>(Functions.f78860b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f79415a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ExecutorService f79418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Thread f79419e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<Future<?>> f79417c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<Future<?>> f79416b = new AtomicReference<>();

    c(Runnable runnable, ExecutorService executorService) {
        this.f79415a = runnable;
        this.f79418d = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.f79419e = Thread.currentThread();
        try {
            this.f79415a.run();
            c(this.f79418d.submit(this));
            this.f79419e = null;
        } catch (Throwable th2) {
            this.f79419e = null;
            if0.a.r(th2);
        }
        return null;
    }

    void b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f79417c.get();
            if (future2 == f79414f) {
                future.cancel(this.f79419e != Thread.currentThread());
                return;
            }
        } while (!androidx.lifecycle.c.a(this.f79417c, future2, future));
    }

    void c(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f79416b.get();
            if (future2 == f79414f) {
                future.cancel(this.f79419e != Thread.currentThread());
                return;
            }
        } while (!androidx.lifecycle.c.a(this.f79416b, future2, future));
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f79417c;
        FutureTask<Void> futureTask = f79414f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f79419e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f79416b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f79419e != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f79417c.get() == f79414f;
    }
}
