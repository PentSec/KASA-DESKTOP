package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorScheduler extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final w f79385e = jf0.a.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f79386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f79387d;

    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, io.reactivex.disposables.b {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable direct;
        final SequentialDisposable timed;

        DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : Functions.f78860b;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    SequentialDisposable sequentialDisposable = this.timed;
                    DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                    sequentialDisposable.lazySet(disposableHelper);
                    this.direct.lazySet(disposableHelper);
                } catch (Throwable th2) {
                    lazySet(null);
                    this.timed.lazySet(DisposableHelper.DISPOSED);
                    this.direct.lazySet(DisposableHelper.DISPOSED);
                    throw th2;
                }
            }
        }
    }

    public static final class ExecutorWorker extends w.c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f79388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f79389b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f79391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f79392e = new AtomicInteger();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.disposables.a f79393f = new io.reactivex.disposables.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MpscLinkedQueue<Runnable> f79390c = new MpscLinkedQueue<>();

        static final class BooleanRunnable extends AtomicBoolean implements Runnable, io.reactivex.disposables.b {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // io.reactivex.disposables.b
            public void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.b
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        static final class InterruptibleRunnable extends AtomicInteger implements Runnable, io.reactivex.disposables.b {
            static final int FINISHED = 2;
            static final int INTERRUPTED = 4;
            static final int INTERRUPTING = 3;
            static final int READY = 0;
            static final int RUNNING = 1;
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final ef0.a tasks;
            volatile Thread thread;

            InterruptibleRunnable(Runnable runnable, ef0.a aVar) {
                this.run = runnable;
                this.tasks = aVar;
            }

            void cleanup() {
                ef0.a aVar = this.tasks;
                if (aVar != null) {
                    aVar.b(this);
                }
            }

            @Override // io.reactivex.disposables.b
            public void dispose() {
                while (true) {
                    int i11 = get();
                    if (i11 >= 2) {
                        return;
                    }
                    if (i11 == 0) {
                        if (compareAndSet(0, 4)) {
                            cleanup();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        cleanup();
                        return;
                    }
                }
            }

            @Override // io.reactivex.disposables.b
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.thread = null;
                        return;
                    }
                    try {
                        this.run.run();
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            cleanup();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th2) {
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            cleanup();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                        throw th2;
                    }
                }
            }
        }

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final SequentialDisposable f79394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Runnable f79395b;

            a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f79394a = sequentialDisposable;
                this.f79395b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f79394a.replace(ExecutorWorker.this.b(this.f79395b));
            }
        }

        public ExecutorWorker(Executor executor, boolean z11) {
            this.f79389b = executor;
            this.f79388a = z11;
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b b(Runnable runnable) {
            io.reactivex.disposables.b booleanRunnable;
            if (this.f79391d) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableU = if0.a.u(runnable);
            if (this.f79388a) {
                booleanRunnable = new InterruptibleRunnable(runnableU, this.f79393f);
                this.f79393f.c(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableU);
            }
            this.f79390c.offer(booleanRunnable);
            if (this.f79392e.getAndIncrement() == 0) {
                try {
                    this.f79389b.execute(this);
                } catch (RejectedExecutionException e11) {
                    this.f79391d = true;
                    this.f79390c.clear();
                    if0.a.r(e11);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return booleanRunnable;
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            if (j11 <= 0) {
                return b(runnable);
            }
            if (this.f79391d) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new a(sequentialDisposable2, if0.a.u(runnable)), this.f79393f);
            this.f79393f.c(scheduledRunnable);
            Executor executor = this.f79389b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j11, timeUnit));
                } catch (RejectedExecutionException e11) {
                    this.f79391d = true;
                    if0.a.r(e11);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new b(ExecutorScheduler.f79385e.d(scheduledRunnable, j11, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f79391d) {
                return;
            }
            this.f79391d = true;
            this.f79393f.dispose();
            if (this.f79392e.getAndIncrement() == 0) {
                this.f79390c.clear();
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79391d;
        }

        @Override // java.lang.Runnable
        public void run() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.f79390c;
            int iAddAndGet = 1;
            while (!this.f79391d) {
                do {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    } else if (this.f79391d) {
                        mpscLinkedQueue.clear();
                        return;
                    } else {
                        iAddAndGet = this.f79392e.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.f79391d);
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.clear();
        }
    }

    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DelayedRunnable f79397a;

        a(DelayedRunnable delayedRunnable) {
            this.f79397a = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedRunnable delayedRunnable = this.f79397a;
            delayedRunnable.direct.replace(ExecutorScheduler.this.c(delayedRunnable));
        }
    }

    public ExecutorScheduler(Executor executor, boolean z11) {
        this.f79387d = executor;
        this.f79386c = z11;
    }

    @Override // ze0.w
    public w.c b() {
        return new ExecutorWorker(this.f79387d, this.f79386c);
    }

    @Override // ze0.w
    public io.reactivex.disposables.b c(Runnable runnable) {
        Runnable runnableU = if0.a.u(runnable);
        try {
            if (this.f79387d instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableU);
                scheduledDirectTask.setFuture(((ExecutorService) this.f79387d).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.f79386c) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableU, null);
                this.f79387d.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableU);
            this.f79387d.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e11) {
            if0.a.r(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // ze0.w
    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        Runnable runnableU = if0.a.u(runnable);
        if (!(this.f79387d instanceof ScheduledExecutorService)) {
            DelayedRunnable delayedRunnable = new DelayedRunnable(runnableU);
            delayedRunnable.timed.replace(f79385e.d(new a(delayedRunnable), j11, timeUnit));
            return delayedRunnable;
        }
        try {
            ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableU);
            scheduledDirectTask.setFuture(((ScheduledExecutorService) this.f79387d).schedule(scheduledDirectTask, j11, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e11) {
            if0.a.r(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // ze0.w
    public io.reactivex.disposables.b e(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        if (!(this.f79387d instanceof ScheduledExecutorService)) {
            return super.e(runnable, j11, j12, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(if0.a.u(runnable));
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.f79387d).scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e11) {
            if0.a.r(e11);
            return EmptyDisposable.INSTANCE;
        }
    }
}
