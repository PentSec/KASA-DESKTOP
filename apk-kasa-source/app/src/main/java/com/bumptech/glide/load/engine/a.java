package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.n;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    final Map<y.b, c> f2817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<n<?>> f2818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n.a f2819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f2820f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0060a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0061a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f2821a;

            RunnableC0061a(Runnable runnable) {
                this.f2821a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f2821a.run();
            }
        }

        ThreadFactoryC0060a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0061a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    @VisibleForTesting
    static final class c extends WeakReference<n<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final y.b f2824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f2825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        s<?> f2826c;

        c(@NonNull y.b bVar, @NonNull n<?> nVar, @NonNull ReferenceQueue<? super n<?>> referenceQueue, boolean z11) {
            super(nVar, referenceQueue);
            this.f2824a = (y.b) r0.i.d(bVar);
            this.f2826c = (nVar.e() && z11) ? (s) r0.i.d(nVar.d()) : null;
            this.f2825b = nVar.e();
        }

        void a() {
            this.f2826c = null;
            clear();
        }
    }

    a(boolean z11) {
        this(z11, Executors.newSingleThreadExecutor(new ThreadFactoryC0060a()));
    }

    synchronized void a(y.b bVar, n<?> nVar) {
        c cVarPut = this.f2817c.put(bVar, new c(bVar, nVar, this.f2818d, this.f2815a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f2820f) {
            try {
                c((c) this.f2818d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(@NonNull c cVar) {
        s<?> sVar;
        synchronized (this) {
            this.f2817c.remove(cVar.f2824a);
            if (cVar.f2825b && (sVar = cVar.f2826c) != null) {
                this.f2819e.a(cVar.f2824a, new n<>(sVar, true, false, cVar.f2824a, this.f2819e));
            }
        }
    }

    synchronized void d(y.b bVar) {
        c cVarRemove = this.f2817c.remove(bVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    @Nullable
    synchronized n<?> e(y.b bVar) {
        c cVar = this.f2817c.get(bVar);
        if (cVar == null) {
            return null;
        }
        n<?> nVar = cVar.get();
        if (nVar == null) {
            c(cVar);
        }
        return nVar;
    }

    void f(n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f2819e = aVar;
            }
        }
    }

    @VisibleForTesting
    a(boolean z11, Executor executor) {
        this.f2817c = new HashMap();
        this.f2818d = new ReferenceQueue<>();
        this.f2815a = z11;
        this.f2816b = executor;
        executor.execute(new b());
    }
}
