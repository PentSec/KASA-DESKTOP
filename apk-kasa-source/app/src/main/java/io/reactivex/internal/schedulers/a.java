package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final b f79399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final RxThreadFactory f79400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f79401g = f(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final c f79402h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f79403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<b> f79404d;

    /* JADX INFO: renamed from: io.reactivex.internal.schedulers.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class C0548a extends w.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ef0.b f79405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.disposables.a f79406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ef0.b f79407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f79408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f79409e;

        C0548a(c cVar) {
            this.f79408d = cVar;
            ef0.b bVar = new ef0.b();
            this.f79405a = bVar;
            io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
            this.f79406b = aVar;
            ef0.b bVar2 = new ef0.b();
            this.f79407c = bVar2;
            bVar2.c(bVar);
            bVar2.c(aVar);
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b b(Runnable runnable) {
            return this.f79409e ? EmptyDisposable.INSTANCE : this.f79408d.e(runnable, 0L, TimeUnit.MILLISECONDS, this.f79405a);
        }

        @Override // ze0.w.c
        public io.reactivex.disposables.b c(Runnable runnable, long j11, TimeUnit timeUnit) {
            return this.f79409e ? EmptyDisposable.INSTANCE : this.f79408d.e(runnable, j11, timeUnit, this.f79406b);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f79409e) {
                return;
            }
            this.f79409e = true;
            this.f79407c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79409e;
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f79410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f79411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f79412c;

        b(int i11, ThreadFactory threadFactory) {
            this.f79410a = i11;
            this.f79411b = new c[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                this.f79411b[i12] = new c(threadFactory);
            }
        }

        public c a() {
            int i11 = this.f79410a;
            if (i11 == 0) {
                return a.f79402h;
            }
            c[] cVarArr = this.f79411b;
            long j11 = this.f79412c;
            this.f79412c = 1 + j11;
            return cVarArr[(int) (j11 % ((long) i11))];
        }

        public void b() {
            for (c cVar : this.f79411b) {
                cVar.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class c extends f {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f79402h = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f79400f = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f79399e = bVar;
        bVar.b();
    }

    public a() {
        this(f79400f);
    }

    static int f(int i11, int i12) {
        return (i12 <= 0 || i12 > i11) ? i11 : i12;
    }

    @Override // ze0.w
    public w.c b() {
        return new C0548a(this.f79404d.get().a());
    }

    @Override // ze0.w
    public io.reactivex.disposables.b d(Runnable runnable, long j11, TimeUnit timeUnit) {
        return this.f79404d.get().a().f(runnable, j11, timeUnit);
    }

    @Override // ze0.w
    public io.reactivex.disposables.b e(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        return this.f79404d.get().a().g(runnable, j11, j12, timeUnit);
    }

    public void g() {
        b bVar = new b(f79401g, this.f79403c);
        if (androidx.lifecycle.c.a(this.f79404d, f79399e, bVar)) {
            return;
        }
        bVar.b();
    }

    public a(ThreadFactory threadFactory) {
        this.f79403c = threadFactory;
        this.f79404d = new AtomicReference<>(f79399e);
        g();
    }
}
