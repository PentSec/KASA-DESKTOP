package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import ze0.v;

/* JADX INFO: compiled from: DisposableLambdaObserver.java */
/* JADX INFO: loaded from: classes.dex */
public final class f<T> implements v<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v<? super T> f78895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final df0.g<? super io.reactivex.disposables.b> f78896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.a f78897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    io.reactivex.disposables.b f78898d;

    public f(v<? super T> vVar, df0.g<? super io.reactivex.disposables.b> gVar, df0.a aVar) {
        this.f78895a = vVar;
        this.f78896b = gVar;
        this.f78897c = aVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        io.reactivex.disposables.b bVar = this.f78898d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f78898d = disposableHelper;
            try {
                this.f78897c.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if0.a.r(th2);
            }
            bVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f78898d.isDisposed();
    }

    @Override // ze0.v
    public void onComplete() {
        io.reactivex.disposables.b bVar = this.f78898d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f78898d = disposableHelper;
            this.f78895a.onComplete();
        }
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        io.reactivex.disposables.b bVar = this.f78898d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper) {
            if0.a.r(th2);
        } else {
            this.f78898d = disposableHelper;
            this.f78895a.onError(th2);
        }
    }

    @Override // ze0.v
    public void onNext(T t11) {
        this.f78895a.onNext(t11);
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        try {
            this.f78896b.accept(bVar);
            if (DisposableHelper.validate(this.f78898d, bVar)) {
                this.f78898d = bVar;
                this.f78895a.onSubscribe(this);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            bVar.dispose();
            this.f78898d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th2, this.f78895a);
        }
    }
}
