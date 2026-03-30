package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.f;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: compiled from: MoreExecutors.java */
    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f7998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractFuture f7999b;

        a(final Executor val$delegate, final AbstractFuture val$future) {
            this.f7998a = val$delegate;
            this.f7999b = val$future;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            try {
                this.f7998a.execute(command);
            } catch (RejectedExecutionException e11) {
                this.f7999b.E(e11);
            }
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    private static class b extends com.google.common.util.concurrent.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f8000a;

        b(ExecutorService delegate) {
            this.f8000a = (ExecutorService) com.google.common.base.l.r(delegate);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
            return this.f8000a.awaitTermination(timeout, unit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable command) {
            this.f8000a.execute(command);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f8000a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f8000a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f8000a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f8000a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f8000a + "]";
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    private static final class c extends b implements ScheduledExecutorService {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ScheduledExecutorService f8001b;

        /* JADX INFO: compiled from: MoreExecutors.java */
        private static final class a<V> extends f.a<V> implements m<V> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ScheduledFuture<?> f8002b;

            public a(l<V> listenableDelegate, ScheduledFuture<?> scheduledDelegate) {
                super(listenableDelegate);
                this.f8002b = scheduledDelegate;
            }

            @Override // com.google.common.util.concurrent.e, java.util.concurrent.Future
            public boolean cancel(boolean mayInterruptIfRunning) {
                boolean zCancel = super.cancel(mayInterruptIfRunning);
                if (zCancel) {
                    this.f8002b.cancel(mayInterruptIfRunning);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed other) {
                return this.f8002b.compareTo(other);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit unit) {
                return this.f8002b.getDelay(unit);
            }
        }

        /* JADX INFO: compiled from: MoreExecutors.java */
        private static final class b extends AbstractFuture.i<Void> implements Runnable {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private final Runnable f8003i;

            public b(Runnable delegate) {
                this.f8003i = (Runnable) com.google.common.base.l.r(delegate);
            }

            @Override // com.google.common.util.concurrent.AbstractFuture
            protected String A() {
                return "task=[" + this.f8003i + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f8003i.run();
                } catch (Error | RuntimeException e11) {
                    E(e11);
                    throw e11;
                }
            }
        }

        c(ScheduledExecutorService delegate) {
            super(delegate);
            this.f8001b = (ScheduledExecutorService) com.google.common.base.l.r(delegate);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m<?> schedule(Runnable command, long delay, TimeUnit unit) {
            TrustedListenableFutureTask trustedListenableFutureTaskH = TrustedListenableFutureTask.H(command, null);
            return new a(trustedListenableFutureTaskH, this.f8001b.schedule(trustedListenableFutureTaskH, delay, unit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public <V> m<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
            TrustedListenableFutureTask trustedListenableFutureTaskI = TrustedListenableFutureTask.I(callable);
            return new a(trustedListenableFutureTaskI, this.f8001b.schedule(trustedListenableFutureTaskI, delay, unit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public m<?> scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.f8001b.scheduleAtFixedRate(bVar, initialDelay, period, unit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public m<?> scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
            b bVar = new b(command);
            return new a(bVar, this.f8001b.scheduleWithFixedDelay(bVar, initialDelay, delay, unit));
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    public static n b(ExecutorService delegate) {
        if (delegate instanceof n) {
            return (n) delegate;
        }
        return delegate instanceof ScheduledExecutorService ? new c((ScheduledExecutorService) delegate) : new b(delegate);
    }

    static Executor c(final Executor delegate, final AbstractFuture<?> future) {
        com.google.common.base.l.r(delegate);
        com.google.common.base.l.r(future);
        return delegate == a() ? delegate : new a(delegate, future);
    }
}
