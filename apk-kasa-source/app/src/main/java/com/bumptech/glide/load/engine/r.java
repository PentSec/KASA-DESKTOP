package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import s0.a;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes.dex */
final class r<Z> implements s<Z>, a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pools.Pool<r<?>> f2943e = s0.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0.c f2944a = s0.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s<Z> f2945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2947d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements a.d<r<?>> {
        a() {
        }

        @Override // s0.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r<?> create() {
            return new r<>();
        }
    }

    r() {
    }

    private void c(s<Z> sVar) {
        this.f2947d = false;
        this.f2946c = true;
        this.f2945b = sVar;
    }

    @NonNull
    static <Z> r<Z> d(s<Z> sVar) {
        r<Z> rVar = (r) r0.i.d(f2943e.acquire());
        rVar.c(sVar);
        return rVar;
    }

    private void e() {
        this.f2945b = null;
        f2943e.release(this);
    }

    @Override // com.bumptech.glide.load.engine.s
    public int a() {
        return this.f2945b.a();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Z> b() {
        return this.f2945b.b();
    }

    @Override // s0.a.f
    @NonNull
    public s0.c f() {
        return this.f2944a;
    }

    synchronized void g() {
        this.f2944a.c();
        if (!this.f2946c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f2946c = false;
        if (this.f2947d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Z get() {
        return this.f2945b.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    public synchronized void recycle() {
        this.f2944a.c();
        this.f2947d = true;
        if (!this.f2946c) {
            this.f2945b.recycle();
            e();
        }
    }
}
