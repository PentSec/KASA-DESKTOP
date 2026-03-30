package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableFlattenIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.l<? super T, ? extends Iterable<? extends R>> f79329b;

    /* JADX INFO: compiled from: ObservableFlattenIterable.java */
    static final class a<T, R> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super R> f79330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.l<? super T, ? extends Iterable<? extends R>> f79331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79332c;

        a(ze0.v<? super R> vVar, df0.l<? super T, ? extends Iterable<? extends R>> lVar) {
            this.f79330a = vVar;
            this.f79331b = lVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79332c.dispose();
            this.f79332c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79332c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            io.reactivex.disposables.b bVar = this.f79332c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            this.f79332c = disposableHelper;
            this.f79330a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            io.reactivex.disposables.b bVar = this.f79332c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                if0.a.r(th2);
            } else {
                this.f79332c = disposableHelper;
                this.f79330a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79332c == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                Iterator<? extends R> it = this.f79331b.apply(t11).iterator();
                ze0.v<? super R> vVar = this.f79330a;
                while (it.hasNext()) {
                    try {
                        try {
                            vVar.onNext((Object) ff0.a.e(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            this.f79332c.dispose();
                            onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        this.f79332c.dispose();
                        onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                this.f79332c.dispose();
                onError(th4);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79332c, bVar)) {
                this.f79332c = bVar;
                this.f79330a.onSubscribe(this);
            }
        }
    }

    public p(ze0.t<T> tVar, df0.l<? super T, ? extends Iterable<? extends R>> lVar) {
        super(tVar);
        this.f79329b = lVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super R> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79329b));
    }
}
