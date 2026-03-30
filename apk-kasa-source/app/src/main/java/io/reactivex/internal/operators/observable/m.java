package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m extends ze0.q<Object> implements gf0.g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ze0.q<Object> f79325a = new m();

    private m() {
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super Object> vVar) {
        EmptyDisposable.complete(vVar);
    }

    @Override // gf0.g, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
