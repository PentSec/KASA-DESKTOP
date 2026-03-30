package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import ze0.n;
import ze0.o;

/* JADX INFO: loaded from: classes7.dex */
public final class MaybeToFlowable<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o<T> f79069b;

    static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements n<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        io.reactivex.disposables.b upstream;

        MaybeToFlowableSubscriber(uk0.b<? super T> bVar) {
            super(bVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // ze0.n
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // ze0.n
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // ze0.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // ze0.n
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    public MaybeToFlowable(o<T> oVar) {
        this.f79069b = oVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79069b.a(new MaybeToFlowableSubscriber(bVar));
    }
}
