package io.reactivex.internal.observers;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class CallbackCompletableObserver extends AtomicReference<io.reactivex.disposables.b> implements ze0.c, io.reactivex.disposables.b, df0.g<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;
    final df0.a onComplete;
    final df0.g<? super Throwable> onError;

    public CallbackCompletableObserver(df0.a aVar) {
        this.onError = this;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // ze0.c
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // ze0.c
    public void onError(Throwable th2) {
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            if0.a.r(th3);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // ze0.c
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // df0.g
    public void accept(Throwable th2) {
        if0.a.r(new OnErrorNotImplementedException(th2));
    }

    public CallbackCompletableObserver(df0.g<? super Throwable> gVar, df0.a aVar) {
        this.onError = gVar;
        this.onComplete = aVar;
    }
}
