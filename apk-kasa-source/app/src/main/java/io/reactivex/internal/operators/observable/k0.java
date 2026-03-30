package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToList.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f79309b;

    /* JADX INFO: compiled from: ObservableToList.java */
    static final class a<T, U extends Collection<? super T>> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super U> f79310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        U f79312c;

        a(ze0.v<? super U> vVar, U u11) {
            this.f79310a = vVar;
            this.f79312c = u11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79311b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79311b.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            U u11 = this.f79312c;
            this.f79312c = null;
            this.f79310a.onNext(u11);
            this.f79310a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79312c = null;
            this.f79310a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79312c.add(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79311b, bVar)) {
                this.f79311b = bVar;
                this.f79310a.onSubscribe(this);
            }
        }
    }

    public k0(ze0.t<T> tVar, Callable<U> callable) {
        super(tVar);
        this.f79309b = callable;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super U> vVar) {
        try {
            this.f79181a.subscribe(new a(vVar, (Collection) ff0.a.e(this.f79309b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, vVar);
        }
    }
}
