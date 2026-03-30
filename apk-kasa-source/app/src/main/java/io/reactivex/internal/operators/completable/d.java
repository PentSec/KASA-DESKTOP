package io.reactivex.internal.operators.completable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: CompletableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends ze0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final uk0.a<T> f78934a;

    public d(uk0.a<T> aVar) {
        this.f78934a = aVar;
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        this.f78934a.subscribe(new a(cVar));
    }

    /* JADX INFO: compiled from: CompletableFromPublisher.java */
    static final class a<T> implements ze0.k<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ze0.c f78935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        uk0.c f78936b;

        a(ze0.c cVar) {
            this.f78935a = cVar;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f78936b.cancel();
            this.f78936b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f78936b == SubscriptionHelper.CANCELLED;
        }

        @Override // uk0.b
        public void onComplete() {
            this.f78935a.onComplete();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            this.f78935a.onError(th2);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.f78936b, cVar)) {
                this.f78936b = cVar;
                this.f78935a.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
        }
    }
}
