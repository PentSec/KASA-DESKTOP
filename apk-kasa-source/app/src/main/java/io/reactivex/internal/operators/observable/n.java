package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends Throwable> f79326a;

    public n(Callable<? extends Throwable> callable) {
        this.f79326a = callable;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        try {
            th = (Throwable) ff0.a.e(this.f79326a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptyDisposable.error(th, vVar);
    }
}
