package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends Throwable> f79041b;

    public f(Callable<? extends Throwable> callable) {
        this.f79041b = callable;
    }

    @Override // ze0.h
    public void I(uk0.b<? super T> bVar) {
        try {
            th = (Throwable) ff0.a.e(this.f79041b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptySubscription.error(th, bVar);
    }
}
