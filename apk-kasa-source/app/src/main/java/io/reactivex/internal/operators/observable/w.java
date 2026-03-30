package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableIgnoreElements.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public w(ze0.t<T> tVar) {
        super(tVar);
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new a(vVar));
    }

    /* JADX INFO: compiled from: ObservableIgnoreElements.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79353b;

        a(ze0.v<? super T> vVar) {
            this.f79352a = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79353b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79353b.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79352a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79352a.onError(th2);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79353b = bVar;
            this.f79352a.onSubscribe(this);
        }

        @Override // ze0.v
        public void onNext(T t11) {
        }
    }
}
