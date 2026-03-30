package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableTakeUntil<T, U> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.t<? extends U> f79153b;

    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 1418547743690811973L;
        final ze0.v<? super T> downstream;
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();
        final TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
        final AtomicThrowable error = new AtomicThrowable();

        final class OtherObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            OtherObserver() {
            }

            @Override // ze0.v
            public void onComplete() {
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override // ze0.v
            public void onError(Throwable th2) {
                TakeUntilMainObserver.this.otherError(th2);
            }

            @Override // ze0.v
            public void onNext(U u11) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override // ze0.v
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        TakeUntilMainObserver(ze0.v<? super T> vVar) {
            this.downstream = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.otherObserver);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // ze0.v
        public void onComplete() {
            DisposableHelper.dispose(this.otherObserver);
            io.reactivex.internal.util.e.b(this.downstream, this, this.error);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.otherObserver);
            io.reactivex.internal.util.e.d(this.downstream, th2, this, this.error);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            io.reactivex.internal.util.e.f(this.downstream, t11, this, this.error);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        void otherComplete() {
            DisposableHelper.dispose(this.upstream);
            io.reactivex.internal.util.e.b(this.downstream, this, this.error);
        }

        void otherError(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            io.reactivex.internal.util.e.d(this.downstream, th2, this, this.error);
        }
    }

    public ObservableTakeUntil(ze0.t<T> tVar, ze0.t<? extends U> tVar2) {
        super(tVar);
        this.f79153b = tVar2;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(vVar);
        vVar.onSubscribe(takeUntilMainObserver);
        this.f79153b.subscribe(takeUntilMainObserver.otherObserver);
        this.f79181a.subscribe(takeUntilMainObserver);
    }
}
