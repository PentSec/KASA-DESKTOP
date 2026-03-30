package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: SubscriberCompletableObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class m<T> implements ze0.c, uk0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final uk0.b<? super T> f78907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.reactivex.disposables.b f78908b;

    public m(uk0.b<? super T> bVar) {
        this.f78907a = bVar;
    }

    @Override // uk0.c
    public void cancel() {
        this.f78908b.dispose();
    }

    @Override // ze0.c
    public void onComplete() {
        this.f78907a.onComplete();
    }

    @Override // ze0.c
    public void onError(Throwable th2) {
        this.f78907a.onError(th2);
    }

    @Override // ze0.c
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f78908b, bVar)) {
            this.f78908b = bVar;
            this.f78907a.onSubscribe(this);
        }
    }

    @Override // uk0.c
    public void request(long j11) {
    }
}
