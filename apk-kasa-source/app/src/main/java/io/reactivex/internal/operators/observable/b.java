package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableAny.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends io.reactivex.internal.operators.observable.a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.n<? super T> f79190b;

    /* JADX INFO: compiled from: ObservableAny.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super Boolean> f79191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.n<? super T> f79192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79194d;

        a(ze0.v<? super Boolean> vVar, df0.n<? super T> nVar) {
            this.f79191a = vVar;
            this.f79192b = nVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79193c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79193c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79194d) {
                return;
            }
            this.f79194d = true;
            this.f79191a.onNext(Boolean.FALSE);
            this.f79191a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79194d) {
                if0.a.r(th2);
            } else {
                this.f79194d = true;
                this.f79191a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79194d) {
                return;
            }
            try {
                if (this.f79192b.test(t11)) {
                    this.f79194d = true;
                    this.f79193c.dispose();
                    this.f79191a.onNext(Boolean.TRUE);
                    this.f79191a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79193c.dispose();
                onError(th2);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79193c, bVar)) {
                this.f79193c = bVar;
                this.f79191a.onSubscribe(this);
            }
        }
    }

    public b(ze0.t<T> tVar, df0.n<? super T> nVar) {
        super(tVar);
        this.f79190b = nVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super Boolean> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79190b));
    }
}
