package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ze0.w;

/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f79455c = new j();

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f79456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f79457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f79458c;

        a(Runnable runnable, c cVar, long j11) {
            this.f79456a = runnable;
            this.f79457b = cVar;
            this.f79458c = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f79457b.f79466d) {
                return;
            }
            long jA = this.f79457b.a(TimeUnit.MILLISECONDS);
            long j11 = this.f79458c;
            if (j11 > jA) {
                try {
                    Thread.sleep(j11 - jA);
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    if0.a.r(e11);
                    return;
                }
            }
            if (this.f79457b.f79466d) {
                return;
            }
            this.f79456a.run();
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f79459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f79460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f79461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f79462d;

        b(Runnable runnable, Long l11, int i11) {
            this.f79459a = runnable;
            this.f79460b = l11.longValue();
            this.f79461c = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iB = ff0.a.b(this.f79460b, bVar.f79460b);
            return iB == 0 ? ff0.a.a(this.f79461c, bVar.f79461c) : iB;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class c extends w.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PriorityBlockingQueue<b> f79463a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f79464b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f79465c = new AtomicInteger();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f79466d;

        /* JADX INFO: compiled from: TrampolineScheduler.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f79467a;

            a(b bVar) {
                this.f79467a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f79467a.f79462d = true;
                c.this.f79463a.remove(this.f79467a);
            }
        }

        c() {
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j11);
            return e(new a(runnable, this, jA), jA);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79466d = true;
        }

        io.reactivex.disposables.b e(Runnable runnable, long j11) {
            if (this.f79466d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j11), this.f79465c.incrementAndGet());
            this.f79463a.add(bVar);
            if (this.f79464b.getAndIncrement() != 0) {
                return io.reactivex.disposables.c.d(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f79466d) {
                b bVarPoll = this.f79463a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f79464b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.f79462d) {
                    bVarPoll.f79459a.run();
                }
            }
            this.f79463a.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79466d;
        }
    }

    j() {
    }

    public static j f() {
        return f79455c;
    }

    @Override // ze0.w
    public w.c b() {
        return new c();
    }

    @Override // ze0.w
    public io.reactivex.disposables.b c(Runnable runnable) {
        if0.a.u(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // ze0.w
    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j11);
            if0.a.u(runnable).run();
        } catch (InterruptedException e11) {
            Thread.currentThread().interrupt();
            if0.a.r(e11);
        }
        return EmptyDisposable.INSTANCE;
    }
}
