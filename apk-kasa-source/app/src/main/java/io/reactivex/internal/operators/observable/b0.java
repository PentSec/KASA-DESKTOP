package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableOnErrorReturn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super Throwable, ? extends T> f79195b;

    /* JADX INFO: compiled from: ObservableOnErrorReturn.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.l<? super Throwable, ? extends T> f79197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79198c;

        a(ze0.v<? super T> vVar, df0.l<? super Throwable, ? extends T> lVar) {
            this.f79196a = vVar;
            this.f79197b = lVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79198c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79198c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79196a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            try {
                T tApply = this.f79197b.apply(th2);
                if (tApply != null) {
                    this.f79196a.onNext(tApply);
                    this.f79196a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th2);
                    this.f79196a.onError(nullPointerException);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f79196a.onError(new CompositeException(th2, th3));
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79196a.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79198c, bVar)) {
                this.f79198c = bVar;
                this.f79196a.onSubscribe(this);
            }
        }
    }

    public b0(ze0.t<T> tVar, df0.l<? super Throwable, ? extends T> lVar) {
        super(tVar);
        this.f79195b = lVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79195b));
    }
}
