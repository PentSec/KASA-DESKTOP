package ze0;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f93810a = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f93811b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    static final class a implements io.reactivex.disposables.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f93812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f93813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Thread f93814c;

        a(Runnable runnable, c cVar) {
            this.f93812a = runnable;
            this.f93813b = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f93814c == Thread.currentThread()) {
                c cVar = this.f93813b;
                if (cVar instanceof io.reactivex.internal.schedulers.f) {
                    ((io.reactivex.internal.schedulers.f) cVar).h();
                    return;
                }
            }
            this.f93813b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f93813b.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f93814c = Thread.currentThread();
            try {
                this.f93812a.run();
            } finally {
                dispose();
                this.f93814c = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    static final class b implements io.reactivex.disposables.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f93815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f93816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f93817c;

        b(Runnable runnable, c cVar) {
            this.f93815a = runnable;
            this.f93816b = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f93817c = true;
            this.f93816b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f93817c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f93817c) {
                return;
            }
            try {
                this.f93815a.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f93816b.dispose();
                throw ExceptionHelper.e(th2);
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class c implements io.reactivex.disposables.b {

        /* JADX INFO: compiled from: Scheduler.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Runnable f93818a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final SequentialDisposable f93819b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f93820c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f93821d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            long f93822e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            long f93823f;

            a(long j11, Runnable runnable, long j12, SequentialDisposable sequentialDisposable, long j13) {
                this.f93818a = runnable;
                this.f93819b = sequentialDisposable;
                this.f93820c = j13;
                this.f93822e = j12;
                this.f93823f = j11;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.f93818a
                    r0.run()
                    io.reactivex.internal.disposables.SequentialDisposable r0 = r12.f93819b
                    boolean r0 = r0.isDisposed()
                    if (r0 != 0) goto L51
                    ze0.w$c r0 = ze0.w.c.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r2 = r0.a(r1)
                    long r4 = ze0.w.f93811b
                    long r6 = r2 + r4
                    long r8 = r12.f93822e
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = 1
                    if (r0 < 0) goto L34
                    long r10 = r12.f93820c
                    long r8 = r8 + r10
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2a
                    goto L34
                L2a:
                    long r4 = r12.f93823f
                    long r8 = r12.f93821d
                    long r8 = r8 + r6
                    r12.f93821d = r8
                    long r8 = r8 * r10
                    long r4 = r4 + r8
                    goto L43
                L34:
                    long r4 = r12.f93820c
                    long r8 = r2 + r4
                    long r10 = r12.f93821d
                    long r10 = r10 + r6
                    r12.f93821d = r10
                    long r4 = r4 * r10
                    long r4 = r8 - r4
                    r12.f93823f = r4
                    r4 = r8
                L43:
                    r12.f93822e = r2
                    long r4 = r4 - r2
                    io.reactivex.internal.disposables.SequentialDisposable r0 = r12.f93819b
                    ze0.w$c r2 = ze0.w.c.this
                    io.reactivex.disposables.b r1 = r2.c(r12, r4, r1)
                    r0.replace(r1)
                L51:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: ze0.w.c.a.run():void");
            }
        }

        public long a(TimeUnit timeUnit) {
            return w.a(timeUnit);
        }

        public io.reactivex.disposables.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit);

        public io.reactivex.disposables.b d(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableU = if0.a.u(runnable);
            long nanos = timeUnit.toNanos(j12);
            long jA = a(TimeUnit.NANOSECONDS);
            io.reactivex.disposables.b bVarC = c(new a(jA + timeUnit.toNanos(j11), runnableU, jA, sequentialDisposable2, nanos), j11, timeUnit);
            if (bVarC == EmptyDisposable.INSTANCE) {
                return bVarC;
            }
            sequentialDisposable.replace(bVarC);
            return sequentialDisposable2;
        }
    }

    static long a(TimeUnit timeUnit) {
        return !f93810a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract c b();

    public io.reactivex.disposables.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        c cVarB = b();
        a aVar = new a(if0.a.u(runnable), cVarB);
        cVarB.c(aVar, j11, timeUnit);
        return aVar;
    }

    public io.reactivex.disposables.b e(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        c cVarB = b();
        b bVar = new b(if0.a.u(runnable), cVarB);
        io.reactivex.disposables.b bVarD = cVarB.d(bVar, j11, j12, timeUnit);
        return bVarD == EmptyDisposable.INSTANCE ? bVarD : bVar;
    }
}
