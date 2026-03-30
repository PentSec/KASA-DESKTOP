package io.reactivex.internal.operators.observable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: ObservableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T> extends ze0.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final uk0.a<? extends T> f79347a;

    /* JADX INFO: compiled from: ObservableFromPublisher.java */
    static final class a<T> implements ze0.k<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.v<? super T> f79348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        uk0.c f79349b;

        a(ze0.v<? super T> vVar) {
            this.f79348a = vVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79349b.cancel();
            this.f79349b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79349b == SubscriptionHelper.CANCELLED;
        }

        @Override // uk0.b
        public void onComplete() {
            this.f79348a.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            this.f79348a.onError(th2);
        }

        @Override // uk0.b
        public void onNext(T t11) {
            this.f79348a.onNext(t11);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.f79349b, cVar)) {
                this.f79349b = cVar;
                this.f79348a.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }
    }

    public t(uk0.a<? extends T> aVar) {
        this.f79347a = aVar;
    }

    @Override // ze0.q
    protected void Q0(ze0.v<? super T> vVar) {
        this.f79347a.subscribe(new a(vVar));
    }
}
