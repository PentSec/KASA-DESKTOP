package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.v;

/* JADX INFO: loaded from: classes.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements v<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final g<T> parent;
    final int prefetch;
    gf0.i<T> queue;

    public InnerQueuedObserver(g<T> gVar, int i11) {
        this.prefetch = i11;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // ze0.v
    public void onComplete() {
        throw null;
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        throw null;
    }

    @Override // ze0.v
    public void onNext(T t11) {
        if (this.fusionMode != 0) {
            throw null;
        }
        throw null;
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            if (bVar instanceof gf0.d) {
                gf0.d dVar = (gf0.d) bVar;
                int iRequestFusion = dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar;
                    this.done = true;
                    throw null;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar;
                    return;
                }
            }
            this.queue = io.reactivex.internal.util.i.b(-this.prefetch);
        }
    }

    public gf0.i<T> queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
