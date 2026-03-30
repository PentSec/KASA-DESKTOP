package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: FlowableSingleSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T> extends x<T> implements gf0.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ze0.h<T> f79058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f79059b;

    /* JADX INFO: compiled from: FlowableSingleSingle.java */
    static final class a<T> implements ze0.k<T>, io.reactivex.disposables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z<? super T> f79060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f79061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        uk0.c f79062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        T f79064e;

        a(z<? super T> zVar, T t11) {
            this.f79060a = zVar;
            this.f79061b = t11;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.f79062c.cancel();
            this.f79062c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79062c == SubscriptionHelper.CANCELLED;
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.f79063d) {
                return;
            }
            this.f79063d = true;
            this.f79062c = SubscriptionHelper.CANCELLED;
            T t11 = this.f79064e;
            this.f79064e = null;
            if (t11 == null) {
                t11 = this.f79061b;
            }
            if (t11 != null) {
                this.f79060a.onSuccess(t11);
            } else {
                this.f79060a.onError(new NoSuchElementException());
            }
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.f79063d) {
                if0.a.r(th2);
                return;
            }
            this.f79063d = true;
            this.f79062c = SubscriptionHelper.CANCELLED;
            this.f79060a.onError(th2);
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.f79063d) {
                return;
            }
            if (this.f79064e == null) {
                this.f79064e = t11;
                return;
            }
            this.f79063d = true;
            this.f79062c.cancel();
            this.f79062c = SubscriptionHelper.CANCELLED;
            this.f79060a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.f79062c, cVar)) {
                this.f79062c = cVar;
                this.f79060a.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }
    }

    public n(ze0.h<T> hVar, T t11) {
        this.f79058a = hVar;
        this.f79059b = t11;
    }

    @Override // gf0.b
    public ze0.h<T> c() {
        return if0.a.l(new FlowableSingle(this.f79058a, this.f79059b, true));
    }

    @Override // ze0.x
    protected void n(z<? super T> zVar) {
        this.f79058a.H(new a(zVar, this.f79059b));
    }
}
