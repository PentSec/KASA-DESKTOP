package io.reactivex.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import ze0.v;

/* JADX INFO: compiled from: SafeObserver.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements v<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v<? super T> f79491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.reactivex.disposables.b f79492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f79493c;

    public c(v<? super T> vVar) {
        this.f79491a = vVar;
    }

    void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f79491a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f79491a.onError(nullPointerException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            if0.a.r(new CompositeException(nullPointerException, th3));
        }
    }

    void b() {
        this.f79493c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f79491a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f79491a.onError(nullPointerException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            if0.a.r(new CompositeException(nullPointerException, th3));
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.f79492b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f79492b.isDisposed();
    }

    @Override // ze0.v
    public void onComplete() {
        if (this.f79493c) {
            return;
        }
        this.f79493c = true;
        if (this.f79492b == null) {
            a();
            return;
        }
        try {
            this.f79491a.onComplete();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        if (this.f79493c) {
            if0.a.r(th2);
            return;
        }
        this.f79493c = true;
        if (this.f79492b != null) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f79491a.onError(th2);
                return;
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                if0.a.r(new CompositeException(th2, th3));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f79491a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f79491a.onError(new CompositeException(th2, nullPointerException));
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                if0.a.r(new CompositeException(th2, nullPointerException, th4));
            }
        } catch (Throwable th5) {
            io.reactivex.exceptions.a.b(th5);
            if0.a.r(new CompositeException(th2, nullPointerException, th5));
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        if (this.f79493c) {
            return;
        }
        if (this.f79492b == null) {
            b();
            return;
        }
        if (t11 == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f79492b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        try {
            this.f79491a.onNext(t11);
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            try {
                this.f79492b.dispose();
                onError(th3);
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                onError(new CompositeException(th3, th4));
            }
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f79492b, bVar)) {
            this.f79492b = bVar;
            try {
                this.f79491a.onSubscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f79493c = true;
                try {
                    bVar.dispose();
                    if0.a.r(th2);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    if0.a.r(new CompositeException(th2, th3));
                }
            }
        }
    }
}
