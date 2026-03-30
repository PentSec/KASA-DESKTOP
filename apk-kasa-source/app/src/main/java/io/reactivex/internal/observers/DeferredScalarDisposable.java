package io.reactivex.internal.observers;

import ze0.v;

/* JADX INFO: loaded from: classes.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final v<? super T> downstream;
    protected T value;

    public DeferredScalarDisposable(v<? super T> vVar) {
        this.downstream = vVar;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t11) {
        int i11 = get();
        if ((i11 & 54) != 0) {
            return;
        }
        v<? super T> vVar = this.downstream;
        if (i11 == 8) {
            this.value = t11;
            lazySet(16);
            vVar.onNext(null);
        } else {
            lazySet(2);
            vVar.onNext(t11);
        }
        if (get() != 4) {
            vVar.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th2) {
        if ((get() & 54) != 0) {
            if0.a.r(th2);
        } else {
            lazySet(2);
            this.downstream.onError(th2);
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.i
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t11 = this.value;
        this.value = null;
        lazySet(32);
        return t11;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, gf0.e
    public final int requestFusion(int i11) {
        if ((i11 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
