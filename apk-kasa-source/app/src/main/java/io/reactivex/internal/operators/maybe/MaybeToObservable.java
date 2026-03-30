package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import ze0.n;
import ze0.o;
import ze0.q;
import ze0.v;

/* JADX INFO: loaded from: classes7.dex */
public final class MaybeToObservable<T> extends q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o<T> f79070a;

    static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements n<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        io.reactivex.disposables.b upstream;

        MaybeToObservableObserver(v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override // ze0.n
        public void onComplete() {
            complete();
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            error(th2);
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    public MaybeToObservable(o<T> oVar) {
        this.f79070a = oVar;
    }

    public static <T> n<T> t1(v<? super T> vVar) {
        return new MaybeToObservableObserver(vVar);
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        this.f79070a.a(t1(vVar));
    }
}
