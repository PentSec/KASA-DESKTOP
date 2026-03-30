package io.reactivex.internal.operators.maybe;

import df0.n;
import io.reactivex.internal.disposables.DisposableHelper;
import ze0.b0;
import ze0.m;
import ze0.z;

/* JADX INFO: compiled from: MaybeFilterSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f79077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n<? super T> f79078b;

    /* JADX INFO: compiled from: MaybeFilterSingle.java */
    static final class a<T> implements z<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.n<? super T> f79079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n<? super T> f79080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79081c;

        a(ze0.n<? super T> nVar, n<? super T> nVar2) {
            this.f79079a = nVar;
            this.f79080b = nVar2;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            io.reactivex.disposables.b bVar = this.f79081c;
            this.f79081c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79081c.isDisposed();
        }

        @Override // ze0.z
        public void onError(Throwable th2) {
            this.f79079a.onError(th2);
        }

        @Override // ze0.z
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79081c, bVar)) {
                this.f79081c = bVar;
                this.f79079a.onSubscribe(this);
            }
        }

        @Override // ze0.z
        public void onSuccess(T t11) {
            try {
                if (this.f79080b.test(t11)) {
                    this.f79079a.onSuccess(t11);
                } else {
                    this.f79079a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79079a.onError(th2);
            }
        }
    }

    public d(b0<T> b0Var, n<? super T> nVar) {
        this.f79077a = b0Var;
        this.f79078b = nVar;
    }

    @Override // ze0.m
    protected void k(ze0.n<? super T> nVar) {
        this.f79077a.a(new a(nVar, this.f79078b));
    }
}
