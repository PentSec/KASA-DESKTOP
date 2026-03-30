package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.ObservableScalarXMap;

/* JADX INFO: compiled from: ObservableJust.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T> extends ze0.q<T> implements gf0.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f79357a;

    public y(T t11) {
        this.f79357a = t11;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(vVar, this.f79357a);
        vVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // gf0.g, java.util.concurrent.Callable
    public T call() {
        return this.f79357a;
    }
}
