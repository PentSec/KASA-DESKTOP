package io.reactivex.internal.operators.maybe;

import java.util.concurrent.Callable;
import ze0.m;
import ze0.n;

/* JADX INFO: compiled from: MaybeFromCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends m<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends T> f79082a;

    public e(Callable<? extends T> callable) {
        this.f79082a = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return this.f79082a.call();
    }

    @Override // ze0.m
    protected void k(n<? super T> nVar) {
        io.reactivex.disposables.b bVarB = io.reactivex.disposables.c.b();
        nVar.onSubscribe(bVarB);
        if (bVarB.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f79082a.call();
            if (bVarB.isDisposed()) {
                return;
            }
            if (tCall == null) {
                nVar.onComplete();
            } else {
                nVar.onSuccess(tCall);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if (bVarB.isDisposed()) {
                if0.a.r(th2);
            } else {
                nVar.onError(th2);
            }
        }
    }
}
