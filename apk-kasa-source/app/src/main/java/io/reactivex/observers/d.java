package io.reactivex.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import ze0.v;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> implements v<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v<? super T> f79494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f79495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.b f79496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f79497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f79498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f79499f;

    public d(v<? super T> vVar) {
        this(vVar, false);
    }

    void a() {
        io.reactivex.internal.util.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f79498e;
                if (aVar == null) {
                    this.f79497d = false;
                    return;
                }
                this.f79498e = null;
            }
        } while (!aVar.b(this.f79494a));
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.f79496c.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f79496c.isDisposed();
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f79499f) {
            return;
        }
        synchronized (this) {
            if (this.f79499f) {
                return;
            }
            if (!this.f79497d) {
                this.f79499f = true;
                this.f79497d = true;
                this.f79494a.onComplete();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f79498e;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f79498e = aVar;
                }
                aVar.c(NotificationLite.complete());
            }
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        if (this.f79499f) {
            if0.a.r(th2);
            return;
        }
        synchronized (this) {
            boolean z11 = true;
            if (!this.f79499f) {
                if (this.f79497d) {
                    this.f79499f = true;
                    io.reactivex.internal.util.a<Object> aVar = this.f79498e;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f79498e = aVar;
                    }
                    Object objError = NotificationLite.error(th2);
                    if (this.f79495b) {
                        aVar.c(objError);
                    } else {
                        aVar.e(objError);
                    }
                    return;
                }
                this.f79499f = true;
                this.f79497d = true;
                z11 = false;
            }
            if (z11) {
                if0.a.r(th2);
            } else {
                this.f79494a.onError(th2);
            }
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        if (this.f79499f) {
            return;
        }
        if (t11 == null) {
            this.f79496c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.f79499f) {
                return;
            }
            if (!this.f79497d) {
                this.f79497d = true;
                this.f79494a.onNext(t11);
                a();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f79498e;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f79498e = aVar;
                }
                aVar.c(NotificationLite.next(t11));
            }
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f79496c, bVar)) {
            this.f79496c = bVar;
            this.f79494a.onSubscribe(this);
        }
    }

    public d(v<? super T> vVar, boolean z11) {
        this.f79494a = vVar;
        this.f79495b = z11;
    }
}
