package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableConcatArray<T> extends ze0.h<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final uk0.a<? extends T>[] f78974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f78975c;

    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements ze0.k<T> {
        private static final long serialVersionUID = -8158322871608889516L;
        final boolean delayError;
        final uk0.b<? super T> downstream;
        List<Throwable> errors;
        int index;
        long produced;
        final uk0.a<? extends T>[] sources;
        final AtomicInteger wip;

        ConcatArraySubscriber(uk0.a<? extends T>[] aVarArr, boolean z11, uk0.b<? super T> bVar) {
            super(false);
            this.downstream = bVar;
            this.sources = aVarArr;
            this.delayError = z11;
            this.wip = new AtomicInteger();
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.wip.getAndIncrement() == 0) {
                uk0.a<? extends T>[] aVarArr = this.sources;
                int length = aVarArr.length;
                int i11 = this.index;
                while (i11 != length) {
                    uk0.a<? extends T> aVar = aVarArr[i11];
                    if (aVar == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (!this.delayError) {
                            this.downstream.onError(nullPointerException);
                            return;
                        }
                        List arrayList = this.errors;
                        if (arrayList == null) {
                            arrayList = new ArrayList((length - i11) + 1);
                            this.errors = arrayList;
                        }
                        arrayList.add(nullPointerException);
                        i11++;
                    } else {
                        long j11 = this.produced;
                        if (j11 != 0) {
                            this.produced = 0L;
                            produced(j11);
                        }
                        aVar.subscribe(this);
                        i11++;
                        this.index = i11;
                        if (this.wip.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.errors;
                if (list == null) {
                    this.downstream.onComplete();
                } else if (list.size() == 1) {
                    this.downstream.onError(list.get(0));
                } else {
                    this.downstream.onError(new CompositeException(list));
                }
            }
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (!this.delayError) {
                this.downstream.onError(th2);
                return;
            }
            List arrayList = this.errors;
            if (arrayList == null) {
                arrayList = new ArrayList((this.sources.length - this.index) + 1);
                this.errors = arrayList;
            }
            arrayList.add(th2);
            onComplete();
        }

        @Override // uk0.b
        public void onNext(T t11) {
            this.produced++;
            this.downstream.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            setSubscription(cVar);
        }
    }

    public FlowableConcatArray(uk0.a<? extends T>[] aVarArr, boolean z11) {
        this.f78974b = aVarArr;
        this.f78975c = z11;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.f78974b, this.f78975c, bVar);
        bVar.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }
}
