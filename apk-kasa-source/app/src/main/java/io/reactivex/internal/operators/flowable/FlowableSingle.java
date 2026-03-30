package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableSingle<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f79001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f79002d;

    static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements ze0.k<T> {
        private static final long serialVersionUID = -5526049321428043809L;
        final T defaultValue;
        boolean done;
        final boolean failOnEmpty;
        uk0.c upstream;

        SingleElementSubscriber(uk0.b<? super T> bVar, T t11, boolean z11) {
            super(bVar);
            this.defaultValue = t11;
            this.failOnEmpty = z11;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            T t11 = this.value;
            this.value = null;
            if (t11 == null) {
                t11 = this.defaultValue;
            }
            if (t11 != null) {
                complete(t11);
            } else if (this.failOnEmpty) {
                this.downstream.onError(new NoSuchElementException());
            } else {
                this.downstream.onComplete();
            }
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
            if (this.value == null) {
                this.value = t11;
                return;
            }
            this.done = true;
            this.upstream.cancel();
            this.downstream.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }
    }

    public FlowableSingle(ze0.h<T> hVar, T t11, boolean z11) {
        super(hVar);
        this.f79001c = t11;
        this.f79002d = z11;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new SingleElementSubscriber(bVar, this.f79001c, this.f79002d));
    }
}
