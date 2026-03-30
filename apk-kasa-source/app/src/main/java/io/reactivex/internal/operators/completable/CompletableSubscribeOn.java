package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableSubscribeOn extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f78927b;

    static final class SubscribeOnObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.c, io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final ze0.c downstream;
        final ze0.e source;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnObserver(ze0.c cVar, ze0.e eVar) {
            this.downstream = cVar;
            this.source = eVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.c
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public CompletableSubscribeOn(ze0.e eVar, w wVar) {
        this.f78926a = eVar;
        this.f78927b = wVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(cVar, this.f78926a);
        cVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f78927b.c(subscribeOnObserver));
    }
}
