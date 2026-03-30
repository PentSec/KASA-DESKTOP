package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: classes.dex */
class n<Z> implements s<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s<Z> f2932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f2933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y.b f2934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2936g;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void a(y.b bVar, n<?> nVar);
    }

    n(s<Z> sVar, boolean z11, boolean z12, y.b bVar, a aVar) {
        this.f2932c = (s) r0.i.d(sVar);
        this.f2930a = z11;
        this.f2931b = z12;
        this.f2934e = bVar;
        this.f2933d = (a) r0.i.d(aVar);
    }

    @Override // com.bumptech.glide.load.engine.s
    public int a() {
        return this.f2932c.a();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Z> b() {
        return this.f2932c.b();
    }

    synchronized void c() {
        if (this.f2936g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f2935f++;
    }

    s<Z> d() {
        return this.f2932c;
    }

    boolean e() {
        return this.f2930a;
    }

    void f() {
        boolean z11;
        synchronized (this) {
            int i11 = this.f2935f;
            if (i11 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z11 = true;
            int i12 = i11 - 1;
            this.f2935f = i12;
            if (i12 != 0) {
                z11 = false;
            }
        }
        if (z11) {
            this.f2933d.a(this.f2934e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Z get() {
        return this.f2932c.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    public synchronized void recycle() {
        if (this.f2935f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f2936g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f2936g = true;
        if (this.f2931b) {
            this.f2932c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f2930a + ", listener=" + this.f2933d + ", key=" + this.f2934e + ", acquired=" + this.f2935f + ", isRecycled=" + this.f2936g + ", resource=" + this.f2932c + '}';
    }
}
