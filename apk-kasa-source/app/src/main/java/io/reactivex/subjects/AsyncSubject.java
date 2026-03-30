package io.reactivex.subjects;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ze0.v;

/* JADX INFO: loaded from: classes4.dex */
public final class AsyncSubject<T> extends c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final AsyncDisposable[] f79515d = new AsyncDisposable[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AsyncDisposable[] f79516e = new AsyncDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<AsyncDisposable<T>[]> f79517a = new AtomicReference<>(f79515d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f79518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f79519c;

    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;

        AsyncDisposable(v<? super T> vVar, AsyncSubject<T> asyncSubject) {
            super(vVar);
            this.parent = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
        public void dispose() {
            if (super.tryDispose()) {
                this.parent.y1(this);
            }
        }

        void onComplete() {
            if (isDisposed()) {
                return;
            }
            this.downstream.onComplete();
        }

        void onError(Throwable th2) {
            if (isDisposed()) {
                if0.a.r(th2);
            } else {
                this.downstream.onError(th2);
            }
        }
    }

    AsyncSubject() {
    }

    public static <T> AsyncSubject<T> x1() {
        return new AsyncSubject<>();
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(vVar, this);
        vVar.onSubscribe(asyncDisposable);
        if (w1(asyncDisposable)) {
            if (asyncDisposable.isDisposed()) {
                y1(asyncDisposable);
                return;
            }
            return;
        }
        Throwable th2 = this.f79518b;
        if (th2 != null) {
            vVar.onError(th2);
            return;
        }
        T t11 = this.f79519c;
        if (t11 != null) {
            asyncDisposable.complete(t11);
        } else {
            asyncDisposable.onComplete();
        }
    }

    @Override // ze0.v
    public void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.f79517a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f79516e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            return;
        }
        T t11 = this.f79519c;
        AsyncDisposable<T>[] andSet = this.f79517a.getAndSet(asyncDisposableArr2);
        int i11 = 0;
        if (t11 == null) {
            int length = andSet.length;
            while (i11 < length) {
                andSet[i11].onComplete();
                i11++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i11 < length2) {
            andSet[i11].complete(t11);
            i11++;
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.f79517a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f79516e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            if0.a.r(th2);
            return;
        }
        this.f79519c = null;
        this.f79518b = th2;
        for (AsyncDisposable<T> asyncDisposable : this.f79517a.getAndSet(asyncDisposableArr2)) {
            asyncDisposable.onError(th2);
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79517a.get() == f79516e) {
            return;
        }
        this.f79519c = t11;
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79517a.get() == f79516e) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return this.f79517a.get() == f79516e && this.f79518b == null;
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return this.f79517a.get() == f79516e && this.f79518b != null;
    }

    boolean w1(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f79517a.get();
            if (asyncDisposableArr == f79516e) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!androidx.lifecycle.c.a(this.f79517a, asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    void y1(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f79517a.get();
            int length = asyncDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (asyncDisposableArr[i11] == asyncDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                asyncDisposableArr2 = f79515d;
            } else {
                AsyncDisposable[] asyncDisposableArr3 = new AsyncDisposable[length - 1];
                System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i11);
                System.arraycopy(asyncDisposableArr, i11 + 1, asyncDisposableArr3, i11, (length - i11) - 1);
                asyncDisposableArr2 = asyncDisposableArr3;
            }
        } while (!androidx.lifecycle.c.a(this.f79517a, asyncDisposableArr, asyncDisposableArr2));
    }
}
