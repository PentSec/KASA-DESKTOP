package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.ScalarSubscription;

/* JADX INFO: compiled from: FlowableJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends ze0.h<T> implements gf0.g<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f79050b;

    public k(T t11) {
        this.f79050b = t11;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        bVar.onSubscribe(new ScalarSubscription(bVar, this.f79050b));
    }

    @Override // gf0.g, java.util.concurrent.Callable
    public T call() {
        return this.f79050b;
    }
}
