package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableOnBackpressureError<T> extends a<T, T> {

    static final class BackpressureErrorSubscriber<T> extends AtomicLong implements ze0.k<T>, uk0.c {
        private static final long serialVersionUID = -3176480756392482682L;
        boolean done;
        final uk0.b<? super T> downstream;
        uk0.c upstream;

        BackpressureErrorSubscriber(uk0.b<? super T> bVar) {
            this.downstream = bVar;
        }

        @Override // uk0.c
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.done) {
                if0.a.r(th2);
            } else {
                this.done = true;
                this.downstream.onError(th2);
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t11);
                io.reactivex.internal.util.b.c(this, 1L);
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }

        @Override // uk0.c
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                io.reactivex.internal.util.b.a(this, j11);
            }
        }
    }

    public FlowableOnBackpressureError(ze0.h<T> hVar) {
        super(hVar);
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new BackpressureErrorSubscriber(bVar));
    }
}
