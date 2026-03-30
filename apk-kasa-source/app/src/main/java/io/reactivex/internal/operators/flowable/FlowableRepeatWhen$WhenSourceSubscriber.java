package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: classes7.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements ze0.k<T> {
    private static final long serialVersionUID = -5604623027276966720L;
    protected final uk0.b<? super T> downstream;
    protected final io.reactivex.processors.a<U> processor;
    private long produced;
    protected final uk0.c receiver;

    FlowableRepeatWhen$WhenSourceSubscriber(uk0.b<? super T> bVar, io.reactivex.processors.a<U> aVar, uk0.c cVar) {
        super(false);
        this.downstream = bVar;
        this.processor = aVar;
        this.receiver = cVar;
    }

    protected final void again(U u11) {
        setSubscription(EmptySubscription.INSTANCE);
        long j11 = this.produced;
        if (j11 != 0) {
            this.produced = 0L;
            produced(j11);
        }
        this.receiver.request(1L);
        this.processor.onNext(u11);
    }

    @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, uk0.c
    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    @Override // uk0.b
    public abstract /* synthetic */ void onComplete();

    @Override // uk0.b
    public abstract /* synthetic */ void onError(Throwable th2);

    @Override // uk0.b
    public final void onNext(T t11) {
        this.produced++;
        this.downstream.onNext(t11);
    }

    @Override // ze0.k, uk0.b
    public final void onSubscribe(uk0.c cVar) {
        setSubscription(cVar);
    }
}
