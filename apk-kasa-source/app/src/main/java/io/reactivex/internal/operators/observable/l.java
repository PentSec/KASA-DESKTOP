package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableElementAtMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> extends ze0.m<T> implements gf0.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79314b;

    /* JADX INFO: compiled from: ObservableElementAtMaybe.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.n<? super T> f79315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f79316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f79318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f79319e;

        a(ze0.n<? super T> nVar, long j11) {
            this.f79315a = nVar;
            this.f79316b = j11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79317c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79317c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79319e) {
                return;
            }
            this.f79319e = true;
            this.f79315a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79319e) {
                if0.a.r(th2);
            } else {
                this.f79319e = true;
                this.f79315a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79319e) {
                return;
            }
            long j11 = this.f79318d;
            if (j11 != this.f79316b) {
                this.f79318d = j11 + 1;
                return;
            }
            this.f79319e = true;
            this.f79317c.dispose();
            this.f79315a.onSuccess(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79317c, bVar)) {
                this.f79317c = bVar;
                this.f79315a.onSubscribe(this);
            }
        }
    }

    public l(ze0.t<T> tVar, long j11) {
        this.f79313a = tVar;
        this.f79314b = j11;
    }

    @Override // gf0.c
    public ze0.q<T> b() {
        return if0.a.n(new k(this.f79313a, this.f79314b, null, false));
    }

    @Override // ze0.m
    public void k(ze0.n<? super T> nVar) {
        this.f79313a.subscribe(new a(nVar, this.f79314b));
    }
}
