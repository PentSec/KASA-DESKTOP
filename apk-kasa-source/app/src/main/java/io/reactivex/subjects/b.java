package io.reactivex.subjects;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import ze0.v;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: classes4.dex */
final class b<T> extends c<T> implements a.InterfaceC0549a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c<T> f79563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f79564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.internal.util.a<Object> f79565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f79566d;

    b(c<T> cVar) {
        this.f79563a = cVar;
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        this.f79563a.subscribe(vVar);
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f79566d) {
            return;
        }
        synchronized (this) {
            if (this.f79566d) {
                return;
            }
            this.f79566d = true;
            if (!this.f79564b) {
                this.f79564b = true;
                this.f79563a.onComplete();
                return;
            }
            io.reactivex.internal.util.a<Object> aVar = this.f79565c;
            if (aVar == null) {
                aVar = new io.reactivex.internal.util.a<>(4);
                this.f79565c = aVar;
            }
            aVar.c(NotificationLite.complete());
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        if (this.f79566d) {
            if0.a.r(th2);
            return;
        }
        synchronized (this) {
            boolean z11 = true;
            if (!this.f79566d) {
                this.f79566d = true;
                if (this.f79564b) {
                    io.reactivex.internal.util.a<Object> aVar = this.f79565c;
                    if (aVar == null) {
                        aVar = new io.reactivex.internal.util.a<>(4);
                        this.f79565c = aVar;
                    }
                    aVar.e(NotificationLite.error(th2));
                    return;
                }
                this.f79564b = true;
                z11 = false;
            }
            if (z11) {
                if0.a.r(th2);
            } else {
                this.f79563a.onError(th2);
            }
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        if (this.f79566d) {
            return;
        }
        synchronized (this) {
            if (this.f79566d) {
                return;
            }
            if (!this.f79564b) {
                this.f79564b = true;
                this.f79563a.onNext(t11);
                w1();
            } else {
                io.reactivex.internal.util.a<Object> aVar = this.f79565c;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.util.a<>(4);
                    this.f79565c = aVar;
                }
                aVar.c(NotificationLite.next(t11));
            }
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        boolean z11 = true;
        if (!this.f79566d) {
            synchronized (this) {
                if (!this.f79566d) {
                    if (this.f79564b) {
                        io.reactivex.internal.util.a<Object> aVar = this.f79565c;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f79565c = aVar;
                        }
                        aVar.c(NotificationLite.disposable(bVar));
                        return;
                    }
                    this.f79564b = true;
                    z11 = false;
                }
            }
        }
        if (z11) {
            bVar.dispose();
        } else {
            this.f79563a.onSubscribe(bVar);
            w1();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return this.f79563a.t1();
    }

    @Override // io.reactivex.internal.util.a.InterfaceC0549a, df0.n
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f79563a);
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return this.f79563a.u1();
    }

    void w1() {
        io.reactivex.internal.util.a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f79565c;
                if (aVar == null) {
                    this.f79564b = false;
                    return;
                }
                this.f79565c = null;
            }
            aVar.d(this);
        }
    }
}
