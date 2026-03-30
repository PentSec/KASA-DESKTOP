package io.reactivex.processors;

import io.reactivex.internal.util.NotificationLite;
import uk0.c;

/* JADX INFO: compiled from: SerializedProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
final class b<T> extends a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a<T> f79511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f79512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f79513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f79514e;

    b(a<T> aVar) {
        this.f79511b = aVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79511b.subscribe(bVar);
    }

    void O() {
        io.reactivex.internal.util.a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f79513d;
                if (aVar == null) {
                    this.f79512c = false;
                    return;
                }
                this.f79513d = null;
            }
            aVar.a(this.f79511b);
        }
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.f79514e) {
            return;
        }
        synchronized (this) {
            if (this.f79514e) {
                return;
            }
            this.f79514e = true;
            if (!this.f79512c) {
                this.f79512c = true;
                this.f79511b.onComplete();
                return;
            }
            io.reactivex.internal.util.a<Object> aVar = this.f79513d;
            if (aVar == null) {
                aVar = new io.reactivex.internal.util.a<>(4);
                this.f79513d = aVar;
            }
            aVar.c(NotificationLite.complete());
        }
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.f79514e) {
            if0.a.r(th2);
            return;
        }
        synchronized (this) {
            boolean z11 = true;
            if (!this.f79514e) {
                this.f79514e = true;
                if (this.f79512c) {
                    io.reactivex.internal.util.a<Object> aVar = this.f79513d;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f79513d = aVar;
                    }
                    aVar.e(NotificationLite.error(th2));
                    return;
                }
                this.f79512c = true;
                z11 = false;
            }
            if (z11) {
                if0.a.r(th2);
            } else {
                this.f79511b.onError(th2);
            }
        }
    }

    @Override // uk0.b
    public void onNext(T t11) {
        if (this.f79514e) {
            return;
        }
        synchronized (this) {
            if (this.f79514e) {
                return;
            }
            if (!this.f79512c) {
                this.f79512c = true;
                this.f79511b.onNext(t11);
                O();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f79513d;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f79513d = aVar;
                }
                aVar.c(NotificationLite.next(t11));
            }
        }
    }

    @Override // uk0.b
    public void onSubscribe(c cVar) {
        boolean z11 = true;
        if (!this.f79514e) {
            synchronized (this) {
                if (!this.f79514e) {
                    if (this.f79512c) {
                        io.reactivex.internal.util.a<Object> aVar = this.f79513d;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f79513d = aVar;
                        }
                        aVar.c(NotificationLite.subscription(cVar));
                        return;
                    }
                    this.f79512c = true;
                    z11 = false;
                }
            }
        }
        if (z11) {
            cVar.cancel();
        } else {
            this.f79511b.onSubscribe(cVar);
            O();
        }
    }
}
