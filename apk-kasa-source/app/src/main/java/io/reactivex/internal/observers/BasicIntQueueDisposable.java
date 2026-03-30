package io.reactivex.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements gf0.d<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // gf0.i
    public abstract /* synthetic */ void clear();

    @Override // io.reactivex.disposables.b
    public abstract /* synthetic */ void dispose();

    @Override // io.reactivex.disposables.b
    public abstract /* synthetic */ boolean isDisposed();

    @Override // gf0.i
    public abstract /* synthetic */ boolean isEmpty();

    @Override // gf0.i
    public final boolean offer(T t11) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // gf0.i
    public abstract /* synthetic */ T poll() throws Exception;

    @Override // gf0.e
    public abstract /* synthetic */ int requestFusion(int i11);

    public final boolean offer(T t11, T t12) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
