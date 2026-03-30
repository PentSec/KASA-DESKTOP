package io.reactivex.internal.operators.single;

import df0.l;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.b0;
import ze0.x;
import ze0.z;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleResumeNext<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<? extends T> f79361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l<? super Throwable, ? extends b0<? extends T>> f79362b;

    static final class ResumeMainSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements z<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = -5314538511045349925L;
        final z<? super T> downstream;
        final l<? super Throwable, ? extends b0<? extends T>> nextFunction;

        ResumeMainSingleObserver(z<? super T> zVar, l<? super Throwable, ? extends b0<? extends T>> lVar) {
            this.downstream = zVar;
            this.nextFunction = lVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            try {
                ((b0) ff0.a.e(this.nextFunction.apply(th2), "The nextFunction returned a null SingleSource.")).a(new io.reactivex.internal.observers.l(this, this.downstream));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            this.downstream.onSuccess(t11);
        }
    }

    public SingleResumeNext(b0<? extends T> b0Var, l<? super Throwable, ? extends b0<? extends T>> lVar) {
        this.f79361a = b0Var;
        this.f79362b = lVar;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        this.f79361a.a(new ResumeMainSingleObserver(zVar, this.f79362b));
    }
}
