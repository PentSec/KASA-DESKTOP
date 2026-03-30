package io.reactivex.internal.subscribers;

import gf0.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: BasicFuseableConditionalSubscriber.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T, R> implements gf0.a<T>, f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gf0.a<? super R> f79469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected uk0.c f79470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f<T> f79471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f79472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f79473e;

    public a(gf0.a<? super R> aVar) {
        this.f79469a = aVar;
    }

    protected boolean c() {
        return true;
    }

    @Override // uk0.c
    public void cancel() {
        this.f79470b.cancel();
    }

    @Override // gf0.i
    public void clear() {
        this.f79471c.clear();
    }

    protected final void d(Throwable th2) {
        io.reactivex.exceptions.a.b(th2);
        this.f79470b.cancel();
        onError(th2);
    }

    protected final int e(int i11) {
        f<T> fVar = this.f79471c;
        if (fVar == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = fVar.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f79473e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return this.f79471c.isEmpty();
    }

    @Override // gf0.i
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.f79472d) {
            return;
        }
        this.f79472d = true;
        this.f79469a.onComplete();
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.f79472d) {
            if0.a.r(th2);
        } else {
            this.f79472d = true;
            this.f79469a.onError(th2);
        }
    }

    @Override // ze0.k, uk0.b
    public final void onSubscribe(uk0.c cVar) {
        if (SubscriptionHelper.validate(this.f79470b, cVar)) {
            this.f79470b = cVar;
            if (cVar instanceof f) {
                this.f79471c = (f) cVar;
            }
            if (c()) {
                this.f79469a.onSubscribe(this);
                b();
            }
        }
    }

    @Override // uk0.c
    public void request(long j11) {
        this.f79470b.request(j11);
    }

    protected void b() {
    }
}
