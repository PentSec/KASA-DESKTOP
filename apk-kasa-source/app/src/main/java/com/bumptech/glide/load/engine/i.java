package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import androidx.databinding.library.baseAdapters.BR;
import b0.a;
import b0.h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.n;
import java.util.Map;
import java.util.concurrent.Executor;
import s0.a;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements k, h.a, n.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f2869i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f2870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f2871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0.h f2872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f2873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f2874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f2876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f2877h;

    /* JADX INFO: compiled from: Engine.java */
    @VisibleForTesting
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DecodeJob.e f2878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pools.Pool<DecodeJob<?>> f2879b = s0.a.d(BR.onBoardingViewModel, new C0062a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2880c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0062a implements a.d<DecodeJob<?>> {
            C0062a() {
            }

            @Override // s0.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f2878a, aVar.f2879b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f2878a = eVar;
        }

        <R> DecodeJob<R> a(com.bumptech.glide.e eVar, Object obj, l lVar, y.b bVar, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, y.h<?>> map, boolean z11, boolean z12, boolean z13, y.e eVar2, DecodeJob.b<R> bVar2) {
            DecodeJob decodeJob = (DecodeJob) r0.i.d(this.f2879b.acquire());
            int i13 = this.f2880c;
            this.f2880c = i13 + 1;
            return decodeJob.q(eVar, obj, lVar, bVar, i11, i12, cls, cls2, priority, hVar, map, z11, z12, z13, eVar2, bVar2, i13);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    @VisibleForTesting
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c0.a f2882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c0.a f2883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c0.a f2884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final c0.a f2885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final k f2886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n.a f2887f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Pools.Pool<j<?>> f2888g = s0.a.d(BR.onBoardingViewModel, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements a.d<j<?>> {
            a() {
            }

            @Override // s0.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j<?> create() {
                b bVar = b.this;
                return new j<>(bVar.f2882a, bVar.f2883b, bVar.f2884c, bVar.f2885d, bVar.f2886e, bVar.f2887f, bVar.f2888g);
            }
        }

        b(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, k kVar, n.a aVar5) {
            this.f2882a = aVar;
            this.f2883b = aVar2;
            this.f2884c = aVar3;
            this.f2885d = aVar4;
            this.f2886e = kVar;
            this.f2887f = aVar5;
        }

        <R> j<R> a(y.b bVar, boolean z11, boolean z12, boolean z13, boolean z14) {
            return ((j) r0.i.d(this.f2888g.acquire())).l(bVar, z11, z12, z13, z14);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements DecodeJob.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0023a f2890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile b0.a f2891b;

        c(a.InterfaceC0023a interfaceC0023a) {
            this.f2890a = interfaceC0023a;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public b0.a a() {
            if (this.f2891b == null) {
                synchronized (this) {
                    if (this.f2891b == null) {
                        this.f2891b = this.f2890a.build();
                    }
                    if (this.f2891b == null) {
                        this.f2891b = new b0.b();
                    }
                }
            }
            return this.f2891b;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j<?> f2892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.h f2893b;

        d(com.bumptech.glide.request.h hVar, j<?> jVar) {
            this.f2893b = hVar;
            this.f2892a = jVar;
        }

        public void a() {
            synchronized (i.this) {
                this.f2892a.r(this.f2893b);
            }
        }
    }

    public i(b0.h hVar, a.InterfaceC0023a interfaceC0023a, c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, boolean z11) {
        this(hVar, interfaceC0023a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z11);
    }

    private n<?> e(y.b bVar) {
        s<?> sVarC = this.f2872c.c(bVar);
        if (sVarC == null) {
            return null;
        }
        return sVarC instanceof n ? (n) sVarC : new n<>(sVarC, true, true, bVar, this);
    }

    @Nullable
    private n<?> g(y.b bVar) {
        n<?> nVarE = this.f2877h.e(bVar);
        if (nVarE != null) {
            nVarE.c();
        }
        return nVarE;
    }

    private n<?> h(y.b bVar) {
        n<?> nVarE = e(bVar);
        if (nVarE != null) {
            nVarE.c();
            this.f2877h.a(bVar, nVarE);
        }
        return nVarE;
    }

    @Nullable
    private n<?> i(l lVar, boolean z11, long j11) {
        if (!z11) {
            return null;
        }
        n<?> nVarG = g(lVar);
        if (nVarG != null) {
            if (f2869i) {
                j("Loaded resource from active resources", j11, lVar);
            }
            return nVarG;
        }
        n<?> nVarH = h(lVar);
        if (nVarH == null) {
            return null;
        }
        if (f2869i) {
            j("Loaded resource from cache", j11, lVar);
        }
        return nVarH;
    }

    private static void j(String str, long j11, y.b bVar) {
        Log.v("Engine", str + " in " + r0.e.a(j11) + "ms, key: " + bVar);
    }

    private <R> d l(com.bumptech.glide.e eVar, Object obj, y.b bVar, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, y.h<?>> map, boolean z11, boolean z12, y.e eVar2, boolean z13, boolean z14, boolean z15, boolean z16, com.bumptech.glide.request.h hVar2, Executor executor, l lVar, long j11) {
        j<?> jVarA = this.f2870a.a(lVar, z16);
        if (jVarA != null) {
            jVarA.a(hVar2, executor);
            if (f2869i) {
                j("Added to existing load", j11, lVar);
            }
            return new d(hVar2, jVarA);
        }
        j<R> jVarA2 = this.f2873d.a(lVar, z13, z14, z15, z16);
        DecodeJob<R> decodeJobA = this.f2876g.a(eVar, obj, lVar, bVar, i11, i12, cls, cls2, priority, hVar, map, z11, z12, z16, eVar2, jVarA2);
        this.f2870a.c(lVar, jVarA2);
        jVarA2.a(hVar2, executor);
        jVarA2.s(decodeJobA);
        if (f2869i) {
            j("Started new load", j11, lVar);
        }
        return new d(hVar2, jVarA2);
    }

    @Override // com.bumptech.glide.load.engine.n.a
    public void a(y.b bVar, n<?> nVar) {
        this.f2877h.d(bVar);
        if (nVar.e()) {
            this.f2872c.d(bVar, nVar);
        } else {
            this.f2874e.a(nVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void b(j<?> jVar, y.b bVar) {
        this.f2870a.d(bVar, jVar);
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void c(j<?> jVar, y.b bVar, n<?> nVar) {
        if (nVar != null) {
            if (nVar.e()) {
                this.f2877h.a(bVar, nVar);
            }
            this.f2870a.d(bVar, jVar);
        } else {
            this.f2870a.d(bVar, jVar);
        }
    }

    @Override // b0.h.a
    public void d(@NonNull s<?> sVar) {
        this.f2874e.a(sVar, true);
    }

    public <R> d f(com.bumptech.glide.e eVar, Object obj, y.b bVar, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, y.h<?>> map, boolean z11, boolean z12, y.e eVar2, boolean z13, boolean z14, boolean z15, boolean z16, com.bumptech.glide.request.h hVar2, Executor executor) {
        long jB = f2869i ? r0.e.b() : 0L;
        l lVarA = this.f2871b.a(obj, bVar, i11, i12, map, cls, cls2, eVar2);
        synchronized (this) {
            n<?> nVarI = i(lVarA, z13, jB);
            if (nVarI == null) {
                return l(eVar, obj, bVar, i11, i12, cls, cls2, priority, hVar, map, z11, z12, eVar2, z13, z14, z15, z16, hVar2, executor, lVarA, jB);
            }
            hVar2.c(nVarI, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void k(s<?> sVar) {
        if (!(sVar instanceof n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((n) sVar).f();
    }

    @VisibleForTesting
    i(b0.h hVar, a.InterfaceC0023a interfaceC0023a, c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, p pVar, m mVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, v vVar, boolean z11) {
        this.f2872c = hVar;
        c cVar = new c(interfaceC0023a);
        this.f2875f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z11) : aVar5;
        this.f2877h = aVar7;
        aVar7.f(this);
        this.f2871b = mVar == null ? new m() : mVar;
        this.f2870a = pVar == null ? new p() : pVar;
        this.f2873d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f2876g = aVar6 == null ? new a(cVar) : aVar6;
        this.f2874e = vVar == null ? new v() : vVar;
        hVar.e(this);
    }
}
