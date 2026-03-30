package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.z;

/* JADX INFO: loaded from: classes.dex */
public final class BiConsumerSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements z<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4943102778943297569L;
    final df0.b<? super T, ? super Throwable> onCallback;

    public BiConsumerSingleObserver(df0.b<? super T, ? super Throwable> bVar) {
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // ze0.z
    public void onError(Throwable th2) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            throw null;
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            if0.a.r(new CompositeException(th2, th3));
        }
    }

    @Override // ze0.z
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // ze0.z
    public void onSuccess(T t11) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            throw null;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if0.a.r(th2);
        }
    }
}
