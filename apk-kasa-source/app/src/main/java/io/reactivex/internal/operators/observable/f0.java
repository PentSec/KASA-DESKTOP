package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableSkip.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79254b;

    /* JADX INFO: compiled from: ObservableSkip.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f79256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.b f79257c;

        a(ze0.v<? super T> vVar, long j11) {
            this.f79255a = vVar;
            this.f79256b = j11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79257c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79257c.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79255a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79255a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            long j11 = this.f79256b;
            if (j11 != 0) {
                this.f79256b = j11 - 1;
            } else {
                this.f79255a.onNext(t11);
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79257c, bVar)) {
                this.f79257c = bVar;
                this.f79255a.onSubscribe(this);
            }
        }
    }

    public f0(ze0.t<T> tVar, long j11) {
        super(tVar);
        this.f79254b = j11;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar, this.f79254b));
    }
}
