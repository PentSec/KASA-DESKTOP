package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: FlowableDoOnLifecycle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final df0.g<? super uk0.c> f79032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final df0.m f79033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final df0.a f79034e;

    /* JADX INFO: compiled from: FlowableDoOnLifecycle.java */
    static final class a<T> implements ze0.k<T>, uk0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final uk0.b<? super T> f79035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final df0.g<? super uk0.c> f79036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final df0.m f79037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final df0.a f79038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        uk0.c f79039e;

        a(uk0.b<? super T> bVar, df0.g<? super uk0.c> gVar, df0.m mVar, df0.a aVar) {
            this.f79035a = bVar;
            this.f79036b = gVar;
            this.f79038d = aVar;
            this.f79037c = mVar;
        }

        @Override // uk0.c
        public void cancel() {
            uk0.c cVar = this.f79039e;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (cVar != subscriptionHelper) {
                this.f79039e = subscriptionHelper;
                try {
                    this.f79038d.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if0.a.r(th2);
                }
                cVar.cancel();
            }
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.f79039e != SubscriptionHelper.CANCELLED) {
                this.f79035a.onComplete();
            }
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.f79039e != SubscriptionHelper.CANCELLED) {
                this.f79035a.onError(th2);
            } else {
                if0.a.r(th2);
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            this.f79035a.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            try {
                this.f79036b.accept(cVar);
                if (SubscriptionHelper.validate(this.f79039e, cVar)) {
                    this.f79039e = cVar;
                    this.f79035a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cVar.cancel();
                this.f79039e = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th2, this.f79035a);
            }
        }

        @Override // uk0.c
        public void request(long j11) {
            try {
                this.f79037c.accept(j11);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
            this.f79039e.request(j11);
        }
    }

    public d(ze0.h<T> hVar, df0.g<? super uk0.c> gVar, df0.m mVar, df0.a aVar) {
        super(hVar);
        this.f79032c = gVar;
        this.f79033d = mVar;
        this.f79034e = aVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new a(bVar, this.f79032c, this.f79033d, this.f79034e));
    }
}
