package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableSingleMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0<T> extends ze0.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79220a;

    /* JADX INFO: compiled from: ObservableSingleMaybe.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.n<? super T> f79221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f79223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79224d;

        a(ze0.n<? super T> nVar) {
            this.f79221a = nVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79222b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79222b.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79224d) {
                return;
            }
            this.f79224d = true;
            T t11 = this.f79223c;
            this.f79223c = null;
            if (t11 == null) {
                this.f79221a.onComplete();
            } else {
                this.f79221a.onSuccess(t11);
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79224d) {
                if0.a.r(th2);
            } else {
                this.f79224d = true;
                this.f79221a.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79224d) {
                return;
            }
            if (this.f79223c == null) {
                this.f79223c = t11;
                return;
            }
            this.f79224d = true;
            this.f79222b.dispose();
            this.f79221a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79222b, bVar)) {
                this.f79222b = bVar;
                this.f79221a.onSubscribe(this);
            }
        }
    }

    public d0(ze0.t<T> tVar) {
        this.f79220a = tVar;
    }

    @Override // ze0.m
    public void k(ze0.n<? super T> nVar) {
        this.f79220a.subscribe(new a(nVar));
    }
}
