package io.reactivex.subjects;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ze0.v;

/* JADX INFO: compiled from: BehaviorSubject.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object[] f79545i = new Object[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final C0550a[] f79546k = new C0550a[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final C0550a[] f79547o = new C0550a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<Object> f79548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<C0550a<T>[]> f79549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ReadWriteLock f79550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Lock f79551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Lock f79552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicReference<Throwable> f79553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f79554g;

    /* JADX INFO: renamed from: io.reactivex.subjects.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BehaviorSubject.java */
    static final class C0550a<T> implements io.reactivex.disposables.b, a.InterfaceC0549a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f79555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a<T> f79556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f79557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f79558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.internal.util.a<Object> f79559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f79560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f79561g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f79562i;

        C0550a(v<? super T> vVar, a<T> aVar) {
            this.f79555a = vVar;
            this.f79556b = aVar;
        }

        void a() {
            if (this.f79561g) {
                return;
            }
            synchronized (this) {
                if (this.f79561g) {
                    return;
                }
                if (this.f79557c) {
                    return;
                }
                a<T> aVar = this.f79556b;
                Lock lock = aVar.f79551d;
                lock.lock();
                this.f79562i = aVar.f79554g;
                Object obj = aVar.f79548a.get();
                lock.unlock();
                this.f79558d = obj != null;
                this.f79557c = true;
                if (obj == null || test(obj)) {
                    return;
                }
                b();
            }
        }

        void b() {
            io.reactivex.internal.util.a<Object> aVar;
            while (!this.f79561g) {
                synchronized (this) {
                    aVar = this.f79559e;
                    if (aVar == null) {
                        this.f79558d = false;
                        return;
                    }
                    this.f79559e = null;
                }
                aVar.d(this);
            }
        }

        void c(Object obj, long j11) {
            if (this.f79561g) {
                return;
            }
            if (!this.f79560f) {
                synchronized (this) {
                    if (this.f79561g) {
                        return;
                    }
                    if (this.f79562i == j11) {
                        return;
                    }
                    if (this.f79558d) {
                        io.reactivex.internal.util.a<Object> aVar = this.f79559e;
                        if (aVar == null) {
                            aVar = new io.reactivex.internal.util.a<>(4);
                            this.f79559e = aVar;
                        }
                        aVar.c(obj);
                        return;
                    }
                    this.f79557c = true;
                    this.f79560f = true;
                }
            }
            test(obj);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.f79561g) {
                return;
            }
            this.f79561g = true;
            this.f79556b.y1(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.f79561g;
        }

        @Override // io.reactivex.internal.util.a.InterfaceC0549a, df0.n
        public boolean test(Object obj) {
            return this.f79561g || NotificationLite.accept(obj, this.f79555a);
        }
    }

    a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f79550c = reentrantReadWriteLock;
        this.f79551d = reentrantReadWriteLock.readLock();
        this.f79552e = reentrantReadWriteLock.writeLock();
        this.f79549b = new AtomicReference<>(f79546k);
        this.f79548a = new AtomicReference<>();
        this.f79553f = new AtomicReference<>();
    }

    public static <T> a<T> x1() {
        return new a<>();
    }

    C0550a<T>[] A1(Object obj) {
        AtomicReference<C0550a<T>[]> atomicReference = this.f79549b;
        C0550a<T>[] c0550aArr = f79547o;
        C0550a<T>[] andSet = atomicReference.getAndSet(c0550aArr);
        if (andSet != c0550aArr) {
            z1(obj);
        }
        return andSet;
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        C0550a<T> c0550a = new C0550a<>(vVar, this);
        vVar.onSubscribe(c0550a);
        if (w1(c0550a)) {
            if (c0550a.f79561g) {
                y1(c0550a);
                return;
            } else {
                c0550a.a();
                return;
            }
        }
        Throwable th2 = this.f79553f.get();
        if (th2 == ExceptionHelper.f79479a) {
            vVar.onComplete();
        } else {
            vVar.onError(th2);
        }
    }

    @Override // ze0.v
    public void onComplete() {
        if (androidx.lifecycle.c.a(this.f79553f, null, ExceptionHelper.f79479a)) {
            Object objComplete = NotificationLite.complete();
            for (C0550a<T> c0550a : A1(objComplete)) {
                c0550a.c(objComplete, this.f79554g);
            }
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!androidx.lifecycle.c.a(this.f79553f, null, th2)) {
            if0.a.r(th2);
            return;
        }
        Object objError = NotificationLite.error(th2);
        for (C0550a<T> c0550a : A1(objError)) {
            c0550a.c(objError, this.f79554g);
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79553f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t11);
        z1(next);
        for (C0550a<T> c0550a : this.f79549b.get()) {
            c0550a.c(next, this.f79554g);
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79553f.get() != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return NotificationLite.isComplete(this.f79548a.get());
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return NotificationLite.isError(this.f79548a.get());
    }

    boolean w1(C0550a<T> c0550a) {
        C0550a<T>[] c0550aArr;
        C0550a[] c0550aArr2;
        do {
            c0550aArr = this.f79549b.get();
            if (c0550aArr == f79547o) {
                return false;
            }
            int length = c0550aArr.length;
            c0550aArr2 = new C0550a[length + 1];
            System.arraycopy(c0550aArr, 0, c0550aArr2, 0, length);
            c0550aArr2[length] = c0550a;
        } while (!androidx.lifecycle.c.a(this.f79549b, c0550aArr, c0550aArr2));
        return true;
    }

    void y1(C0550a<T> c0550a) {
        C0550a<T>[] c0550aArr;
        C0550a[] c0550aArr2;
        do {
            c0550aArr = this.f79549b.get();
            int length = c0550aArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (c0550aArr[i11] == c0550a) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                c0550aArr2 = f79546k;
            } else {
                C0550a[] c0550aArr3 = new C0550a[length - 1];
                System.arraycopy(c0550aArr, 0, c0550aArr3, 0, i11);
                System.arraycopy(c0550aArr, i11 + 1, c0550aArr3, i11, (length - i11) - 1);
                c0550aArr2 = c0550aArr3;
            }
        } while (!androidx.lifecycle.c.a(this.f79549b, c0550aArr, c0550aArr2));
    }

    void z1(Object obj) {
        this.f79552e.lock();
        this.f79554g++;
        this.f79548a.lazySet(obj);
        this.f79552e.unlock();
    }
}
