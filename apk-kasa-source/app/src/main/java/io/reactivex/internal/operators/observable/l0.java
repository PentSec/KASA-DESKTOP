package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToListSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l0<T, U extends Collection<? super T>> extends ze0.x<U> implements gf0.c<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f79321b;

    /* JADX INFO: compiled from: ObservableToListSingle.java */
    static final class a<T, U extends Collection<? super T>> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.z<? super U> f79322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        U f79323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79324c;

        a(ze0.z<? super U> zVar, U u11) {
            this.f79322a = zVar;
            this.f79323b = u11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79324c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79324c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            U u11 = this.f79323b;
            this.f79323b = null;
            this.f79322a.onSuccess(u11);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79323b = null;
            this.f79322a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79323b.add(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79324c, bVar)) {
                this.f79324c = bVar;
                this.f79322a.onSubscribe(this);
            }
        }
    }

    public l0(ze0.t<T> tVar, int i11) {
        this.f79320a = tVar;
        this.f79321b = Functions.d(i11);
    }

    @Override // gf0.c
    public ze0.q<U> b() {
        return if0.a.n(new k0(this.f79320a, this.f79321b));
    }

    @Override // ze0.x
    public void n(ze0.z<? super U> zVar) {
        try {
            this.f79320a.subscribe(new a(zVar, (Collection) ff0.a.e(this.f79321b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, zVar);
        }
    }
}
