package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableOnErrorNext<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super Throwable, ? extends uk0.a<? extends T>> f78995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f78996d;

    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements ze0.k<T> {
        private static final long serialVersionUID = 4063763155303814625L;
        final boolean allowFatal;
        boolean done;
        final uk0.b<? super T> downstream;
        final df0.l<? super Throwable, ? extends uk0.a<? extends T>> nextSupplier;
        boolean once;
        long produced;

        OnErrorNextSubscriber(uk0.b<? super T> bVar, df0.l<? super Throwable, ? extends uk0.a<? extends T>> lVar, boolean z11) {
            super(false);
            this.downstream = bVar;
            this.nextSupplier = lVar;
            this.allowFatal = z11;
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.once) {
                if (this.done) {
                    if0.a.r(th2);
                    return;
                } else {
                    this.downstream.onError(th2);
                    return;
                }
            }
            this.once = true;
            if (this.allowFatal && !(th2 instanceof Exception)) {
                this.downstream.onError(th2);
                return;
            }
            try {
                uk0.a aVar = (uk0.a) ff0.a.e(this.nextSupplier.apply(th2), "The nextSupplier returned a null Publisher");
                long j11 = this.produced;
                if (j11 != 0) {
                    produced(j11);
                }
                aVar.subscribe(this);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (!this.once) {
                this.produced++;
            }
            this.downstream.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            setSubscription(cVar);
        }
    }

    public FlowableOnErrorNext(ze0.h<T> hVar, df0.l<? super Throwable, ? extends uk0.a<? extends T>> lVar, boolean z11) {
        super(hVar);
        this.f78995c = lVar;
        this.f78996d = z11;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(bVar, this.f78995c, this.f78996d);
        bVar.onSubscribe(onErrorNextSubscriber);
        this.f79009b.H(onErrorNextSubscriber);
    }
}
