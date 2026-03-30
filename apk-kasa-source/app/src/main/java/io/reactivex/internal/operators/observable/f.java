package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T, U> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.t<? extends T> f79247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.t<U> f79248b;

    /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
    final class a implements ze0.v<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SequentialDisposable f79249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ze0.v<? super T> f79250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f79251c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
        final class C0546a implements ze0.v<T> {
            C0546a() {
            }

            @Override // ze0.v
            public void onComplete() {
                a.this.f79250b.onComplete();
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                a.this.f79250b.onError(th2);
            }

            @Override // ze0.v
            public void onNext(T t11) {
                a.this.f79250b.onNext(t11);
            }

            @Override // ze0.v
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                a.this.f79249a.update(bVar);
            }
        }

        a(SequentialDisposable sequentialDisposable, ze0.v<? super T> vVar) {
            this.f79249a = sequentialDisposable;
            this.f79250b = vVar;
        }

        @Override // ze0.v
        public void onComplete() {
            if (this.f79251c) {
                return;
            }
            this.f79251c = true;
            f.this.f79247a.subscribe(new C0546a());
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (this.f79251c) {
                if0.a.r(th2);
            } else {
                this.f79251c = true;
                this.f79250b.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(U u11) {
            onComplete();
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79249a.update(bVar);
        }
    }

    public f(ze0.t<? extends T> tVar, ze0.t<U> tVar2) {
        this.f79247a = tVar;
        this.f79248b = tVar2;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        vVar.onSubscribe(sequentialDisposable);
        this.f79248b.subscribe(new a(sequentialDisposable, vVar));
    }
}
