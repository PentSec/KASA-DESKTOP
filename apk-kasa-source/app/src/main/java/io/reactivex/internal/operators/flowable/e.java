package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: compiled from: FlowableEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends ze0.h<Object> implements gf0.g<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ze0.h<Object> f79040b = new e();

    private e() {
    }

    @Override // ze0.h
    public void I(uk0.b<? super Object> bVar) {
        EmptySubscription.complete(bVar);
    }

    @Override // gf0.g, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
