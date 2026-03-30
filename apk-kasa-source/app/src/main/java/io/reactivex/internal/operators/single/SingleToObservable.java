package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import ze0.b0;
import ze0.q;
import ze0.v;
import ze0.z;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleToObservable<T> extends q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<? extends T> f79366a;

    static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements z<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        io.reactivex.disposables.b upstream;

        SingleToObservableObserver(v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            error(th2);
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    public SingleToObservable(b0<? extends T> b0Var) {
        this.f79366a = b0Var;
    }

    public static <T> z<T> t1(v<? super T> vVar) {
        return new SingleToObservableObserver(vVar);
    }

    @Override // ze0.q
    public void Q0(v<? super T> vVar) {
        this.f79366a.a(t1(vVar));
    }
}
