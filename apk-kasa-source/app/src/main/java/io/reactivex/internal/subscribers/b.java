package io.reactivex.internal.subscribers;

import gf0.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import ze0.k;

/* JADX INFO: compiled from: BasicFuseableSubscriber.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T, R> implements k<T>, f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final uk0.b<? super R> f79474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected uk0.c f79475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f<T> f79476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f79477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f79478e;

    public b(uk0.b<? super R> bVar) {
        this.f79474a = bVar;
    }

    protected boolean c() {
        return true;
    }

    @Override // uk0.c
    public void cancel() {
        this.f79475b.cancel();
    }

    @Override // gf0.i
    public void clear() {
        this.f79476c.clear();
    }

    protected final void d(Throwable th2) {
        io.reactivex.exceptions.a.b(th2);
        this.f79475b.cancel();
        onError(th2);
    }

    protected final int e(int i11) {
        f<T> fVar = this.f79476c;
        if (fVar == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = fVar.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f79478e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return this.f79476c.isEmpty();
    }

    @Override // gf0.i
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.f79477d) {
            return;
        }
        this.f79477d = true;
        this.f79474a.onComplete();
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.f79477d) {
            if0.a.r(th2);
        } else {
            this.f79477d = true;
            this.f79474a.onError(th2);
        }
    }

    @Override // ze0.k, uk0.b
    public final void onSubscribe(uk0.c cVar) {
        if (SubscriptionHelper.validate(this.f79475b, cVar)) {
            this.f79475b = cVar;
            if (cVar instanceof f) {
                this.f79476c = (f) cVar;
            }
            if (c()) {
                this.f79474a.onSubscribe(this);
                b();
            }
        }
    }

    @Override // uk0.c
    public void request(long j11) {
        this.f79475b.request(j11);
    }

    protected void b() {
    }
}
