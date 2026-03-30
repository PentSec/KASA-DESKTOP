package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeLastOne.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: compiled from: ObservableTakeLastOne.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f79291c;

        a(ze0.v<? super T> vVar) {
            this.f79289a = vVar;
        }

        void a() {
            T t11 = this.f79291c;
            if (t11 != null) {
                this.f79291c = null;
                this.f79289a.onNext(t11);
            }
            this.f79289a.onComplete();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79291c = null;
            this.f79290b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79290b.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            a();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79291c = null;
            this.f79289a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79291c = t11;
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f79290b, bVar)) {
                this.f79290b = bVar;
                this.f79289a.onSubscribe(this);
            }
        }
    }

    public i0(ze0.t<T> tVar) {
        super(tVar);
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar));
    }
}
