package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import ze0.q;
import ze0.v;

/* JADX INFO: compiled from: CompletableToObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78971a;

    public k(ze0.e eVar) {
        this.f78971a = eVar;
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        this.f78971a.a(new a(vVar));
    }

    /* JADX INFO: compiled from: CompletableToObservable.java */
    static final class a extends io.reactivex.internal.observers.b<Void> implements ze0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<?> f78972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.b f78973b;

        a(v<?> vVar) {
            this.f78972a = vVar;
        }

        @Override // gf0.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void poll() throws Exception {
            return null;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f78973b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f78973b.isDisposed();
        }

        @Override // gf0.i
        public boolean isEmpty() {
            return true;
        }

        @Override // ze0.c
        public void onComplete() {
            this.f78972a.onComplete();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.f78972a.onError(th2);
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f78973b, bVar)) {
                this.f78973b = bVar;
                this.f78972a.onSubscribe(this);
            }
        }

        @Override // gf0.e
        public int requestFusion(int i11) {
            return i11 & 2;
        }

        @Override // gf0.i
        public void clear() {
        }
    }
}
