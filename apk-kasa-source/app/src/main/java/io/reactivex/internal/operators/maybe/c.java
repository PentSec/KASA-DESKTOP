package io.reactivex.internal.operators.maybe;

import df0.n;
import io.reactivex.internal.disposables.DisposableHelper;
import ze0.o;

/* JADX INFO: compiled from: MaybeFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n<? super T> f79073b;

    /* JADX INFO: compiled from: MaybeFilter.java */
    static final class a<T> implements ze0.n<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.n<? super T> f79074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n<? super T> f79075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79076c;

        a(ze0.n<? super T> nVar, n<? super T> nVar2) {
            this.f79074a = nVar;
            this.f79075b = nVar2;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            io.reactivex.disposables.b bVar = this.f79076c;
            this.f79076c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79076c.isDisposed();
        }

        @Override // ze0.n
        public void onComplete() {
            this.f79074a.onComplete();
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            this.f79074a.onError(th2);
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79076c, bVar)) {
                this.f79076c = bVar;
                this.f79074a.onSubscribe(this);
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            try {
                if (this.f79075b.test(t11)) {
                    this.f79074a.onSuccess(t11);
                } else {
                    this.f79074a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79074a.onError(th2);
            }
        }
    }

    public c(o<T> oVar, n<? super T> nVar) {
        super(oVar);
        this.f79073b = nVar;
    }

    @Override // ze0.m
    protected void k(ze0.n<? super T> nVar) {
        this.f79071a.a(new a(nVar, this.f79073b));
    }
}
