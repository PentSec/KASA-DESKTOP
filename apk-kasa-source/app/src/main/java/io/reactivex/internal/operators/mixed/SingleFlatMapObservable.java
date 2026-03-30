package io.reactivex.internal.operators.mixed;

import df0.l;
import ff0.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.b0;
import ze0.q;
import ze0.t;
import ze0.v;
import ze0.z;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleFlatMapObservable<T, R> extends q<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f79099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l<? super T, ? extends t<? extends R>> f79100b;

    static final class FlatMapObserver<T, R> extends AtomicReference<b> implements v<R>, z<T>, b {
        private static final long serialVersionUID = -8948264376121066672L;
        final v<? super R> downstream;
        final l<? super T, ? extends t<? extends R>> mapper;

        FlatMapObserver(v<? super R> vVar, l<? super T, ? extends t<? extends R>> lVar) {
            this.downstream = vVar;
            this.mapper = lVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.v
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        @Override // ze0.v
        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            try {
                ((t) a.e(this.mapper.apply(t11), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }
    }

    public SingleFlatMapObservable(b0<T> b0Var, l<? super T, ? extends t<? extends R>> lVar) {
        this.f79099a = b0Var;
        this.f79100b = lVar;
    }

    @Override // ze0.q
    protected void Q0(v<? super R> vVar) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(vVar, this.f79100b);
        vVar.onSubscribe(flatMapObserver);
        this.f79099a.a(flatMapObserver);
    }
}
