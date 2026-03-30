package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableUnsubscribeOn<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f79007c;

    static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements ze0.k<T>, uk0.c {
        private static final long serialVersionUID = 1015244841293359600L;
        final uk0.b<? super T> downstream;
        final w scheduler;
        uk0.c upstream;

        final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeSubscriber.this.upstream.cancel();
            }
        }

        UnsubscribeSubscriber(uk0.b<? super T> bVar, w wVar) {
            this.downstream = bVar;
            this.scheduler = wVar;
        }

        @Override // uk0.c
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.c(new a());
            }
        }

        @Override // uk0.b
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (get()) {
                if0.a.r(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (get()) {
                return;
            }
            this.downstream.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // uk0.c
        public void request(long j11) {
            this.upstream.request(j11);
        }
    }

    public FlowableUnsubscribeOn(ze0.h<T> hVar, w wVar) {
        super(hVar);
        this.f79007c = wVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new UnsubscribeSubscriber(bVar, this.f79007c));
    }
}
