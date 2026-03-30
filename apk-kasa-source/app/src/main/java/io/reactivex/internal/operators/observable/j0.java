package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.n<? super T> f79294b;

    /* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.n<? super T> f79296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79298d;

        a(ze0.v<? super T> vVar, df0.n<? super T> nVar) {
            this.f79295a = vVar;
            this.f79296b = nVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79297c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79297c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79298d) {
                return;
            }
            this.f79298d = true;
            this.f79295a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79298d) {
                if0.a.r(th2);
            } else {
                this.f79298d = true;
                this.f79295a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79298d) {
                return;
            }
            this.f79295a.onNext(t11);
            try {
                if (this.f79296b.test(t11)) {
                    this.f79298d = true;
                    this.f79297c.dispose();
                    this.f79295a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79297c.dispose();
                onError(th2);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79297c, bVar)) {
                this.f79297c = bVar;
                this.f79295a.onSubscribe(this);
            }
        }
    }

    public j0(ze0.t<T> tVar, df0.n<? super T> nVar) {
        super(tVar);
        this.f79294b = nVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79294b));
    }
}
