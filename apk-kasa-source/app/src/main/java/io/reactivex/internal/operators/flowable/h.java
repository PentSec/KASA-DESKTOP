package io.reactivex.internal.operators.flowable;

import ze0.q;
import ze0.v;

/* JADX INFO: compiled from: FlowableFromObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q<T> f79045b;

    public h(q<T> qVar) {
        this.f79045b = qVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79045b.subscribe(new a(bVar));
    }

    /* JADX INFO: compiled from: FlowableFromObservable.java */
    static final class a<T> implements v<T>, uk0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final uk0.b<? super T> f79046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f79047b;

        a(uk0.b<? super T> bVar) {
            this.f79046a = bVar;
        }

        @Override // uk0.c
        public void cancel() {
            this.f79047b.dispose();
        }

        @Override // ze0.v
        public void onComplete() {
            this.f79046a.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.f79046a.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.f79046a.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f79047b = bVar;
            this.f79046a.onSubscribe(this);
        }

        @Override // uk0.c
        public void request(long j11) {
        }
    }
}
