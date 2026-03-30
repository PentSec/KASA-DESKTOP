package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableTimer extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f78928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f78929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f78930c;

    static final class TimerDisposable extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;
        final ze0.c downstream;

        TimerDisposable(ze0.c cVar) {
            this.downstream = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.downstream.onComplete();
        }

        void setFuture(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    public CompletableTimer(long j11, TimeUnit timeUnit, w wVar) {
        this.f78928a = j11;
        this.f78929b = timeUnit;
        this.f78930c = wVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        TimerDisposable timerDisposable = new TimerDisposable(cVar);
        cVar.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f78930c.d(timerDisposable, this.f78928a, this.f78929b));
    }
}
