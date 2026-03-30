package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ze0.w;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableSubscribeOn<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f79003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f79004d;

    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements ze0.k<T>, uk0.c, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final uk0.b<? super T> downstream;
        final boolean nonScheduledRequests;
        uk0.a<T> source;
        final w.c worker;
        final AtomicReference<uk0.c> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        static final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final uk0.c f79005a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final long f79006b;

            a(uk0.c cVar, long j11) {
                this.f79005a = cVar;
                this.f79006b = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f79005a.request(this.f79006b);
            }
        }

        SubscribeOnSubscriber(uk0.b<? super T> bVar, w.c cVar, uk0.a<T> aVar, boolean z11) {
            this.downstream = bVar;
            this.worker = cVar;
            this.source = aVar;
            this.nonScheduledRequests = !z11;
        }

        @Override // uk0.c
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // uk0.b
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        @Override // uk0.b
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.setOnce(this.upstream, cVar)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, cVar);
                }
            }
        }

        @Override // uk0.c
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                uk0.c cVar = this.upstream.get();
                if (cVar != null) {
                    requestUpstream(j11, cVar);
                    return;
                }
                io.reactivex.internal.util.b.a(this.requested, j11);
                uk0.c cVar2 = this.upstream.get();
                if (cVar2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, cVar2);
                    }
                }
            }
        }

        void requestUpstream(long j11, uk0.c cVar) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                cVar.request(j11);
            } else {
                this.worker.b(new a(cVar, j11));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            uk0.a<T> aVar = this.source;
            this.source = null;
            aVar.subscribe(this);
        }
    }

    public FlowableSubscribeOn(ze0.h<T> hVar, w wVar, boolean z11) {
        super(hVar);
        this.f79003c = wVar;
        this.f79004d = z11;
    }

    @Override // ze0.h
    public void I(uk0.b<? super T> bVar) {
        w.c cVarB = this.f79003c.b();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(bVar, cVarB, this.f79009b, this.f79004d);
        bVar.onSubscribe(subscribeOnSubscriber);
        cVarB.b(subscribeOnSubscriber);
    }
}
