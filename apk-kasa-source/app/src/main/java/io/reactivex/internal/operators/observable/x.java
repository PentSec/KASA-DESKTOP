package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x<T> extends ze0.a implements gf0.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<T> f79354a;

    public x(ze0.t<T> tVar) {
        this.f79354a = tVar;
    }

    @Override // ze0.a
    public void F(ze0.c cVar) {
        this.f79354a.subscribe(new a(cVar));
    }

    @Override // gf0.c
    public ze0.q<T> b() {
        return if0.a.n(new w(this.f79354a));
    }

    /* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
    static final class a<T> implements ze0.v<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.c f79355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79356b;

        a(ze0.c cVar) {
            this.f79355a = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79356b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79356b.isDisposed();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79355a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79355a.onError(th2);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79356b = bVar;
            this.f79355a.onSubscribe(this);
        }

        @Override // ze0.v
        public void onNext(T t11) {
        }
    }
}
