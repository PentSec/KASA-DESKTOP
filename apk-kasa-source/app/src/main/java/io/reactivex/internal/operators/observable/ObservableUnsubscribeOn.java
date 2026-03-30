package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableUnsubscribeOn<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.w f79169b;

    static final class UnsubscribeObserver<T> extends AtomicBoolean implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 1015244841293359600L;
        final ze0.v<? super T> downstream;
        final ze0.w scheduler;
        io.reactivex.disposables.b upstream;

        final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeObserver.this.upstream.dispose();
            }
        }

        UnsubscribeObserver(ze0.v<? super T> vVar, ze0.w wVar) {
            this.downstream = vVar;
            this.scheduler = wVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.scheduler.c(new a());
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get();
        }

        @Override // ze0.v
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (get()) {
                if0.a.r(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // ze0.v
        public void onNext(T t11) {
            if (get()) {
                return;
            }
            this.downstream.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableUnsubscribeOn(ze0.t<T> tVar, ze0.w wVar) {
        super(tVar);
        this.f79169b = wVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        this.f79181a.subscribe(new UnsubscribeObserver(vVar, this.f79169b));
    }
}
