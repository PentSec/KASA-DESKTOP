package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableSubscribeOn<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ze0.w f79146b;

    static final class SubscribeOnObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements ze0.v<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 8094547886072529208L;
        final ze0.v<? super T> downstream;
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();

        SubscribeOnObserver(ze0.v<? super T> vVar) {
            this.downstream = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // ze0.v
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.v
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        void setDisposable(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SubscribeOnObserver<T> f79147a;

        a(SubscribeOnObserver<T> subscribeOnObserver) {
            this.f79147a = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.f79181a.subscribe(this.f79147a);
        }
    }

    public ObservableSubscribeOn(ze0.t<T> tVar, ze0.w wVar) {
        super(tVar);
        this.f79146b = wVar;
    }

    @Override // ze0.q
    public void Q0(ze0.v<? super T> vVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(vVar);
        vVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.setDisposable(this.f79146b.c(new a(subscribeOnObserver)));
    }
}
