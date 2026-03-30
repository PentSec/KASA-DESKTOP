package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableDelay extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.e f78914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f78915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f78916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final w f78917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f78918e;

    static final class Delay extends AtomicReference<io.reactivex.disposables.b> implements ze0.c, Runnable, io.reactivex.disposables.b {
        private static final long serialVersionUID = 465972761105851022L;
        final long delay;
        final boolean delayError;
        final ze0.c downstream;
        Throwable error;
        final w scheduler;
        final TimeUnit unit;

        Delay(ze0.c cVar, long j11, TimeUnit timeUnit, w wVar, boolean z11) {
            this.downstream = cVar;
            this.delay = j11;
            this.unit = timeUnit;
            this.scheduler = wVar;
            this.delayError = z11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.c
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.d(this, this.delay, this.unit));
        }

        @Override // ze0.c
        public void onError(Throwable th2) {
            this.error = th2;
            DisposableHelper.replace(this, this.scheduler.d(this, this.delayError ? this.delay : 0L, this.unit));
        }

        @Override // ze0.c
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th2 = this.error;
            this.error = null;
            if (th2 != null) {
                this.downstream.onError(th2);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public CompletableDelay(ze0.e eVar, long j11, TimeUnit timeUnit, w wVar, boolean z11) {
        this.f78914a = eVar;
        this.f78915b = j11;
        this.f78916c = timeUnit;
        this.f78917d = wVar;
        this.f78918e = z11;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78914a.a(new Delay(cVar, this.f78915b, this.f78916c, this.f78917d, this.f78918e));
    }
}
