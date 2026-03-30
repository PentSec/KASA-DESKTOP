package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableTimer extends ze0.q<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.w f79166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f79167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f79168c;

    static final class TimerObserver extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final ze0.v<? super Long> downstream;

        TimerObserver(ze0.v<? super Long> vVar) {
            this.downstream = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            this.downstream.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onComplete();
        }

        public void setResource(io.reactivex.disposables.b bVar) {
            DisposableHelper.trySet(this, bVar);
        }
    }

    public ObservableTimer(long j11, TimeUnit timeUnit, ze0.w wVar) {
        this.f79167b = j11;
        this.f79168c = timeUnit;
        this.f79166a = wVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super Long> vVar) {
        TimerObserver timerObserver = new TimerObserver(vVar);
        vVar.onSubscribe(timerObserver);
        timerObserver.setResource(this.f79166a.d(timerObserver, this.f79167b, this.f79168c));
    }
}
