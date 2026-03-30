package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: FlowableSingleMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T> extends ze0.m<T> implements gf0.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.h<T> f79053a;

    /* JADX INFO: compiled from: FlowableSingleMaybe.java */
    static final class a<T> implements ze0.k<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.n<? super T> f79054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        uk0.c f79055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f79056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f79057d;

        a(ze0.n<? super T> nVar) {
            this.f79054a = nVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79055b.cancel();
            this.f79055b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79055b == SubscriptionHelper.CANCELLED;
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.f79056c) {
                return;
            }
            this.f79056c = true;
            this.f79055b = SubscriptionHelper.CANCELLED;
            T t11 = this.f79057d;
            this.f79057d = null;
            if (t11 == null) {
                this.f79054a.onComplete();
            } else {
                this.f79054a.onSuccess(t11);
            }
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.f79056c) {
                if0.a.r(th2);
                return;
            }
            this.f79056c = true;
            this.f79055b = SubscriptionHelper.CANCELLED;
            this.f79054a.onError(th2);
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.f79056c) {
                return;
            }
            if (this.f79057d == null) {
                this.f79057d = t11;
                return;
            }
            this.f79056c = true;
            this.f79055b.cancel();
            this.f79055b = SubscriptionHelper.CANCELLED;
            this.f79054a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.f79055b, cVar)) {
                this.f79055b = cVar;
                this.f79054a.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }
    }

    public m(ze0.h<T> hVar) {
        this.f79053a = hVar;
    }

    @Override // gf0.b
    public ze0.h<T> c() {
        return if0.a.l(new FlowableSingle(this.f79053a, null, false));
    }

    @Override // ze0.m
    protected void k(ze0.n<? super T> nVar) {
        this.f79053a.H(new a(nVar));
    }
}
