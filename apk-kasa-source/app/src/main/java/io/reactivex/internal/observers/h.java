package io.reactivex.internal.observers;

import ze0.v;

/* JADX INFO: compiled from: QueueDrainObserver.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<T, U, V> extends j implements v<T>, io.reactivex.internal.util.f<U, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final v<? super V> f78899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final gf0.h<U> f78900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile boolean f78901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile boolean f78902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Throwable f78903f;

    public h(v<? super V> vVar, gf0.h<U> hVar) {
        this.f78899b = vVar;
        this.f78900c = hVar;
    }

    @Override // io.reactivex.internal.util.f
    public final boolean L1() {
        return this.f78902e;
    }

    @Override // io.reactivex.internal.util.f
    public abstract void a(v<? super V> vVar, U u11);

    @Override // io.reactivex.internal.util.f
    public final Throwable b() {
        return this.f78903f;
    }

    @Override // io.reactivex.internal.util.f
    public final int c(int i11) {
        return this.f78904a.addAndGet(i11);
    }

    @Override // io.reactivex.internal.util.f
    public final boolean d() {
        return this.f78901d;
    }

    public final boolean e() {
        return this.f78904a.getAndIncrement() == 0;
    }

    protected final void f(U u11, boolean z11, io.reactivex.disposables.b bVar) {
        v<? super V> vVar = this.f78899b;
        gf0.h<U> hVar = this.f78900c;
        if (this.f78904a.get() == 0 && this.f78904a.compareAndSet(0, 1)) {
            a(vVar, u11);
            if (c(-1) == 0) {
                return;
            }
        } else {
            hVar.offer(u11);
            if (!e()) {
                return;
            }
        }
        io.reactivex.internal.util.i.c(hVar, vVar, z11, bVar, this);
    }
}
