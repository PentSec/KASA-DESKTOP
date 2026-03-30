package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import s0.a;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes.dex */
class j<R> implements DecodeJob.b<R>, a.f {
    private static final c P = new c();
    GlideException A;
    private boolean B;
    n<?> H;
    private DecodeJob<R> I;
    private volatile boolean L;
    private boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f2895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0.c f2896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.a f2897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool<j<?>> f2898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f2899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f2900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c0.a f2901g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c0.a f2902i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c0.a f2903k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c0.a f2904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicInteger f2905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private y.b f2906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2908s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2909v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2910w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private s<?> f2911x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    DataSource f2912y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f2913z;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.h f2914a;

        a(com.bumptech.glide.request.h hVar) {
            this.f2914a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f2914a.g()) {
                synchronized (j.this) {
                    if (j.this.f2895a.b(this.f2914a)) {
                        j.this.e(this.f2914a);
                    }
                    j.this.i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.h f2916a;

        b(com.bumptech.glide.request.h hVar) {
            this.f2916a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f2916a.g()) {
                synchronized (j.this) {
                    if (j.this.f2895a.b(this.f2916a)) {
                        j.this.H.c();
                        j.this.g(this.f2916a);
                        j.this.r(this.f2916a);
                    }
                    j.this.i();
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    @VisibleForTesting
    static class c {
        c() {
        }

        public <R> n<R> a(s<R> sVar, boolean z11, y.b bVar, n.a aVar) {
            return new n<>(sVar, z11, true, bVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.request.h f2918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f2919b;

        d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.f2918a = hVar;
            this.f2919b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f2918a.equals(((d) obj).f2918a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2918a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f2920a;

        e() {
            this(new ArrayList(2));
        }

        private static d e(com.bumptech.glide.request.h hVar) {
            return new d(hVar, r0.d.a());
        }

        void a(com.bumptech.glide.request.h hVar, Executor executor) {
            this.f2920a.add(new d(hVar, executor));
        }

        boolean b(com.bumptech.glide.request.h hVar) {
            return this.f2920a.contains(e(hVar));
        }

        e c() {
            return new e(new ArrayList(this.f2920a));
        }

        void clear() {
            this.f2920a.clear();
        }

        void f(com.bumptech.glide.request.h hVar) {
            this.f2920a.remove(e(hVar));
        }

        boolean isEmpty() {
            return this.f2920a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f2920a.iterator();
        }

        int size() {
            return this.f2920a.size();
        }

        e(List<d> list) {
            this.f2920a = list;
        }
    }

    j(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, k kVar, n.a aVar5, Pools.Pool<j<?>> pool) {
        this(aVar, aVar2, aVar3, aVar4, kVar, aVar5, pool, P);
    }

    private c0.a j() {
        return this.f2908s ? this.f2903k : this.f2909v ? this.f2904o : this.f2902i;
    }

    private boolean m() {
        return this.B || this.f2913z || this.L;
    }

    private synchronized void q() {
        if (this.f2906q == null) {
            throw new IllegalArgumentException();
        }
        this.f2895a.clear();
        this.f2906q = null;
        this.H = null;
        this.f2911x = null;
        this.B = false;
        this.L = false;
        this.f2913z = false;
        this.M = false;
        this.I.C(false);
        this.I = null;
        this.A = null;
        this.f2912y = null;
        this.f2898d.release(this);
    }

    synchronized void a(com.bumptech.glide.request.h hVar, Executor executor) {
        this.f2896b.c();
        this.f2895a.a(hVar, executor);
        boolean z11 = true;
        if (this.f2913z) {
            k(1);
            executor.execute(new b(hVar));
        } else if (this.B) {
            k(1);
            executor.execute(new a(hVar));
        } else {
            if (this.L) {
                z11 = false;
            }
            r0.i.a(z11, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void b(GlideException glideException) {
        synchronized (this) {
            this.A = glideException;
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(s<R> sVar, DataSource dataSource, boolean z11) {
        synchronized (this) {
            this.f2911x = sVar;
            this.f2912y = dataSource;
            this.M = z11;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    @GuardedBy("this")
    void e(com.bumptech.glide.request.h hVar) {
        try {
            hVar.b(this.A);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    @Override // s0.a.f
    @NonNull
    public s0.c f() {
        return this.f2896b;
    }

    @GuardedBy("this")
    void g(com.bumptech.glide.request.h hVar) {
        try {
            hVar.c(this.H, this.f2912y, this.M);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.L = true;
        this.I.a();
        this.f2900f.b(this, this.f2906q);
    }

    void i() {
        n<?> nVar;
        synchronized (this) {
            this.f2896b.c();
            r0.i.a(m(), "Not yet complete!");
            int iDecrementAndGet = this.f2905p.decrementAndGet();
            r0.i.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                nVar = this.H;
                q();
            } else {
                nVar = null;
            }
        }
        if (nVar != null) {
            nVar.f();
        }
    }

    synchronized void k(int i11) {
        n<?> nVar;
        r0.i.a(m(), "Not yet complete!");
        if (this.f2905p.getAndAdd(i11) == 0 && (nVar = this.H) != null) {
            nVar.c();
        }
    }

    @VisibleForTesting
    synchronized j<R> l(y.b bVar, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f2906q = bVar;
        this.f2907r = z11;
        this.f2908s = z12;
        this.f2909v = z13;
        this.f2910w = z14;
        return this;
    }

    void n() {
        synchronized (this) {
            this.f2896b.c();
            if (this.L) {
                q();
                return;
            }
            if (this.f2895a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.B) {
                throw new IllegalStateException("Already failed once");
            }
            this.B = true;
            y.b bVar = this.f2906q;
            e eVarC = this.f2895a.c();
            k(eVarC.size() + 1);
            this.f2900f.c(this, bVar, null);
            for (d dVar : eVarC) {
                dVar.f2919b.execute(new a(dVar.f2918a));
            }
            i();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            this.f2896b.c();
            if (this.L) {
                this.f2911x.recycle();
                q();
                return;
            }
            if (this.f2895a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.f2913z) {
                throw new IllegalStateException("Already have resource");
            }
            this.H = this.f2899e.a(this.f2911x, this.f2907r, this.f2906q, this.f2897c);
            this.f2913z = true;
            e eVarC = this.f2895a.c();
            k(eVarC.size() + 1);
            this.f2900f.c(this, this.f2906q, this.H);
            for (d dVar : eVarC) {
                dVar.f2919b.execute(new b(dVar.f2918a));
            }
            i();
        }
    }

    boolean p() {
        return this.f2910w;
    }

    synchronized void r(com.bumptech.glide.request.h hVar) {
        this.f2896b.c();
        this.f2895a.f(hVar);
        if (this.f2895a.isEmpty()) {
            h();
            if ((this.f2913z || this.B) && this.f2905p.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        this.I = decodeJob;
        (decodeJob.I() ? this.f2901g : j()).execute(decodeJob);
    }

    @VisibleForTesting
    j(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, k kVar, n.a aVar5, Pools.Pool<j<?>> pool, c cVar) {
        this.f2895a = new e();
        this.f2896b = s0.c.a();
        this.f2905p = new AtomicInteger();
        this.f2901g = aVar;
        this.f2902i = aVar2;
        this.f2903k = aVar3;
        this.f2904o = aVar4;
        this.f2900f = kVar;
        this.f2897c = aVar5;
        this.f2898d = pool;
        this.f2899e = cVar;
    }
}
