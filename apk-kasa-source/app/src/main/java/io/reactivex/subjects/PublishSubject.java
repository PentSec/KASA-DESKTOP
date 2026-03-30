package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ze0.v;

/* JADX INFO: loaded from: classes4.dex */
public final class PublishSubject<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final PublishDisposable[] f79525c = new PublishDisposable[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final PublishDisposable[] f79526d = new PublishDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<PublishDisposable<T>[]> f79527a = new AtomicReference<>(f79526d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f79528b;

    static final class PublishDisposable<T> extends AtomicBoolean implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 3562861878281475070L;
        final v<? super T> downstream;
        final PublishSubject<T> parent;

        PublishDisposable(v<? super T> vVar, PublishSubject<T> publishSubject) {
            this.downstream = vVar;
            this.parent = publishSubject;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.y1(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            if (get()) {
                if0.a.r(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t11) {
            if (get()) {
                return;
            }
            this.downstream.onNext(t11);
        }
    }

    PublishSubject() {
    }

    public static <T> PublishSubject<T> x1() {
        return new PublishSubject<>();
    }

    @Override // ze0.q
    protected void Q0(v<? super T> vVar) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(vVar, this);
        vVar.onSubscribe(publishDisposable);
        if (w1(publishDisposable)) {
            if (publishDisposable.isDisposed()) {
                y1(publishDisposable);
            }
        } else {
            Throwable th2 = this.f79528b;
            if (th2 != null) {
                vVar.onError(th2);
            } else {
                vVar.onComplete();
            }
        }
    }

    @Override // ze0.v
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f79527a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f79525c;
        if (publishDisposableArr == publishDisposableArr2) {
            return;
        }
        for (PublishDisposable<T> publishDisposable : this.f79527a.getAndSet(publishDisposableArr2)) {
            publishDisposable.onComplete();
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f79527a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f79525c;
        if (publishDisposableArr == publishDisposableArr2) {
            if0.a.r(th2);
            return;
        }
        this.f79528b = th2;
        for (PublishDisposable<T> publishDisposable : this.f79527a.getAndSet(publishDisposableArr2)) {
            publishDisposable.onError(th2);
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f79527a.get()) {
            publishDisposable.onNext(t11);
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79527a.get() == f79525c) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.subjects.c
    public boolean t1() {
        return this.f79527a.get() == f79525c && this.f79528b == null;
    }

    @Override // io.reactivex.subjects.c
    public boolean u1() {
        return this.f79527a.get() == f79525c && this.f79528b != null;
    }

    boolean w1(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f79527a.get();
            if (publishDisposableArr == f79525c) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!androidx.lifecycle.c.a(this.f79527a, publishDisposableArr, publishDisposableArr2));
        return true;
    }

    void y1(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f79527a.get();
            if (publishDisposableArr == f79525c || publishDisposableArr == f79526d) {
                return;
            }
            int length = publishDisposableArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (publishDisposableArr[i11] == publishDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                publishDisposableArr2 = f79526d;
            } else {
                PublishDisposable[] publishDisposableArr3 = new PublishDisposable[length - 1];
                System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i11);
                System.arraycopy(publishDisposableArr, i11 + 1, publishDisposableArr3, i11, (length - i11) - 1);
                publishDisposableArr2 = publishDisposableArr3;
            }
        } while (!androidx.lifecycle.c.a(this.f79527a, publishDisposableArr, publishDisposableArr2));
    }
}
