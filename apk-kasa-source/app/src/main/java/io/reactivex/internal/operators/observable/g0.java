package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.t<? extends T> f79262b;

    /* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
    static final class a<T> implements ze0.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ze0.t<? extends T> f79264b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79266d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final SequentialDisposable f79265c = new SequentialDisposable();

        a(ze0.v<? super T> vVar, ze0.t<? extends T> tVar) {
            this.f79263a = vVar;
            this.f79264b = tVar;
        }

        @Override // ze0.v
        public void onComplete() {
            if (!this.f79266d) {
                this.f79263a.onComplete();
            } else {
                this.f79266d = false;
                this.f79264b.subscribe(this);
            }
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79263a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (this.f79266d) {
                this.f79266d = false;
            }
            this.f79263a.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79265c.update(bVar);
        }
    }

    public g0(ze0.t<T> tVar, ze0.t<? extends T> tVar2) {
        super(tVar);
        this.f79262b = tVar2;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        a aVar = new a(vVar, this.f79262b);
        vVar.onSubscribe(aVar.f79265c);
        this.f79181a.subscribe(aVar);
    }
}
