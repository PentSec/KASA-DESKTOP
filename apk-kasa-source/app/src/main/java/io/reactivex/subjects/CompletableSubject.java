package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class CompletableSubject extends ze0.a implements ze0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final CompletableDisposable[] f79520d = new CompletableDisposable[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final CompletableDisposable[] f79521e = new CompletableDisposable[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Throwable f79524c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f79523b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<CompletableDisposable[]> f79522a = new AtomicReference<>(f79520d);

    static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -7650903191002190468L;
        final ze0.c downstream;

        CompletableDisposable(ze0.c cVar, CompletableSubject completableSubject) {
            this.downstream = cVar;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.R(this);
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == null;
        }
    }

    CompletableSubject() {
    }

    public static CompletableSubject Q() {
        return new CompletableSubject();
    }

    @Override // ze0.a
    protected void F(ze0.c cVar) {
        CompletableDisposable completableDisposable = new CompletableDisposable(cVar, this);
        cVar.onSubscribe(completableDisposable);
        if (P(completableDisposable)) {
            if (completableDisposable.isDisposed()) {
                R(completableDisposable);
            }
        } else {
            Throwable th2 = this.f79524c;
            if (th2 != null) {
                cVar.onError(th2);
            } else {
                cVar.onComplete();
            }
        }
    }

    boolean P(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f79522a.get();
            if (completableDisposableArr == f79521e) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!androidx.lifecycle.c.a(this.f79522a, completableDisposableArr, completableDisposableArr2));
        return true;
    }

    void R(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f79522a.get();
            int length = completableDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (completableDisposableArr[i11] == completableDisposable) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr2 = f79520d;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i11);
                System.arraycopy(completableDisposableArr, i11 + 1, completableDisposableArr3, i11, (length - i11) - 1);
                completableDisposableArr2 = completableDisposableArr3;
            }
        } while (!androidx.lifecycle.c.a(this.f79522a, completableDisposableArr, completableDisposableArr2));
    }

    @Override // ze0.c
    public void onComplete() {
        if (this.f79523b.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f79522a.getAndSet(f79521e)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    @Override // ze0.c
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f79523b.compareAndSet(false, true)) {
            if0.a.r(th2);
            return;
        }
        this.f79524c = th2;
        for (CompletableDisposable completableDisposable : this.f79522a.getAndSet(f79521e)) {
            completableDisposable.downstream.onError(th2);
        }
    }

    @Override // ze0.c
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f79522a.get() == f79521e) {
            bVar.dispose();
        }
    }
}
