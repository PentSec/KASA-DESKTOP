package kf0;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import uk0.b;
import uk0.c;
import ze0.k;

/* JADX INFO: compiled from: SerializedSubscriber.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements k<T>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b<? super T> f80819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f80820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f80821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f80822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f80823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f80824f;

    public a(b<? super T> bVar) {
        this(bVar, false);
    }

    void b() {
        io.reactivex.internal.util.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f80823e;
                if (aVar == null) {
                    this.f80822d = false;
                    return;
                }
                this.f80823e = null;
            }
        } while (!aVar.a(this.f80819a));
    }

    @Override // uk0.c
    public void cancel() {
        this.f80821c.cancel();
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.f80824f) {
            return;
        }
        synchronized (this) {
            if (this.f80824f) {
                return;
            }
            if (!this.f80822d) {
                this.f80824f = true;
                this.f80822d = true;
                this.f80819a.onComplete();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f80823e;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f80823e = aVar;
                }
                aVar.c(NotificationLite.complete());
            }
        }
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.f80824f) {
            if0.a.r(th2);
            return;
        }
        synchronized (this) {
            boolean z11 = true;
            if (!this.f80824f) {
                if (this.f80822d) {
                    this.f80824f = true;
                    io.reactivex.internal.util.a<Object> aVar = this.f80823e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f80823e = aVar;
                    }
                    Object objError = NotificationLite.error(th2);
                    if (this.f80820b) {
                        aVar.c(objError);
                    } else {
                        aVar.e(objError);
                    }
                    return;
                }
                this.f80824f = true;
                this.f80822d = true;
                z11 = false;
            }
            if (z11) {
                if0.a.r(th2);
            } else {
                this.f80819a.onError(th2);
            }
        }
    }

    @Override // uk0.b
    public void onNext(T t11) {
        if (this.f80824f) {
            return;
        }
        if (t11 == null) {
            this.f80821c.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.f80824f) {
                return;
            }
            if (!this.f80822d) {
                this.f80822d = true;
                this.f80819a.onNext(t11);
                b();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f80823e;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f80823e = aVar;
                }
                aVar.c(NotificationLite.next(t11));
            }
        }
    }

    @Override // ze0.k, uk0.b
    public void onSubscribe(c cVar) {
        if (SubscriptionHelper.validate(this.f80821c, cVar)) {
            this.f80821c = cVar;
            this.f80819a.onSubscribe(this);
        }
    }

    @Override // uk0.c
    public void request(long j11) {
        this.f80821c.request(j11);
    }

    public a(b<? super T> bVar, boolean z11) {
        this.f80819a = bVar;
        this.f80820b = z11;
    }
}
