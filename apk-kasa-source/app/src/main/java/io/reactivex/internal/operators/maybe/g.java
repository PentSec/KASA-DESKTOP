package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import ze0.n;
import ze0.o;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: MaybeToSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o<T> f79092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f79093b;

    /* JADX INFO: compiled from: MaybeToSingle.java */
    static final class a<T> implements n<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z<? super T> f79094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f79095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79096c;

        a(z<? super T> zVar, T t11) {
            this.f79094a = zVar;
            this.f79095b = t11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79096c.dispose();
            this.f79096c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79096c.isDisposed();
        }

        @Override // ze0.n
        public void onComplete() {
            this.f79096c = DisposableHelper.DISPOSED;
            T t11 = this.f79095b;
            if (t11 != null) {
                this.f79094a.onSuccess(t11);
            } else {
                this.f79094a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            this.f79096c = DisposableHelper.DISPOSED;
            this.f79094a.onError(th2);
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79096c, bVar)) {
                this.f79096c = bVar;
                this.f79094a.onSubscribe(this);
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            this.f79096c = DisposableHelper.DISPOSED;
            this.f79094a.onSuccess(t11);
        }
    }

    public g(o<T> oVar, T t11) {
        this.f79092a = oVar;
        this.f79093b = t11;
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        this.f79092a.a(new a(zVar, this.f79093b));
    }
}
