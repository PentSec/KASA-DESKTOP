package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.processors.UnicastProcessor;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableRetryWhen<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super ze0.h<Throwable>, ? extends uk0.a<?>> f79000c;

    static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen$WhenSourceSubscriber<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        RetryWhenSubscriber(uk0.b<? super T> bVar, io.reactivex.processors.a<Throwable> aVar, uk0.c cVar) {
            super(bVar, aVar, cVar);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber, uk0.b
        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber, uk0.b
        public void onError(Throwable th2) {
            again(th2);
        }
    }

    public FlowableRetryWhen(ze0.h<T> hVar, df0.l<? super ze0.h<Throwable>, ? extends uk0.a<?>> lVar) {
        super(hVar);
        this.f79000c = lVar;
    }

    @Override // ze0.h
    public void I(uk0.b<? super T> bVar) {
        kf0.a aVar = new kf0.a(bVar);
        io.reactivex.processors.a<T> aVarN = UnicastProcessor.P(8).N();
        try {
            uk0.a aVar2 = (uk0.a) ff0.a.e(this.f79000c.apply(aVarN), "handler returned a null Publisher");
            FlowableRepeatWhen$WhenReceiver flowableRepeatWhen$WhenReceiver = new FlowableRepeatWhen$WhenReceiver(this.f79009b);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(aVar, aVarN, flowableRepeatWhen$WhenReceiver);
            flowableRepeatWhen$WhenReceiver.subscriber = retryWhenSubscriber;
            bVar.onSubscribe(retryWhenSubscriber);
            aVar2.subscribe(flowableRepeatWhen$WhenReceiver);
            flowableRepeatWhen$WhenReceiver.onNext(0);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, bVar);
        }
    }
}
