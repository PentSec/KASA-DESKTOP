package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableRetryPredicate<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.n<? super Throwable> f78997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f78998d;

    static final class RetrySubscriber<T> extends AtomicInteger implements ze0.k<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final uk0.b<? super T> downstream;
        final df0.n<? super Throwable> predicate;
        long produced;
        long remaining;

        /* JADX INFO: renamed from: sa, reason: collision with root package name */
        final SubscriptionArbiter f78999sa;
        final uk0.a<? extends T> source;

        RetrySubscriber(uk0.b<? super T> bVar, long j11, df0.n<? super Throwable> nVar, SubscriptionArbiter subscriptionArbiter, uk0.a<? extends T> aVar) {
            this.downstream = bVar;
            this.f78999sa = subscriptionArbiter;
            this.source = aVar;
            this.predicate = nVar;
            this.remaining = j11;
        }

        @Override // uk0.b
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            long j11 = this.remaining;
            if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.remaining = j11 - 1;
            }
            if (j11 == 0) {
                this.downstream.onError(th2);
                return;
            }
            try {
                if (this.predicate.test(th2)) {
                    subscribeNext();
                } else {
                    this.downstream.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            this.f78999sa.setSubscription(cVar);
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f78999sa.isCancelled()) {
                    long j11 = this.produced;
                    if (j11 != 0) {
                        this.produced = 0L;
                        this.f78999sa.produced(j11);
                    }
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    public FlowableRetryPredicate(ze0.h<T> hVar, long j11, df0.n<? super Throwable> nVar) {
        super(hVar);
        this.f78997c = nVar;
        this.f78998d = j11;
    }

    @Override // ze0.h
    public void I(uk0.b<? super T> bVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        bVar.onSubscribe(subscriptionArbiter);
        new RetrySubscriber(bVar, this.f78998d, this.f78997c, subscriptionArbiter, this.f79009b).subscribeNext();
    }
}
