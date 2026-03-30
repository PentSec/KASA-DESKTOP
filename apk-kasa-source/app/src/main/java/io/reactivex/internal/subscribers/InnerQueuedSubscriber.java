package io.reactivex.internal.subscribers;

import gf0.f;
import gf0.i;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ze0.k;

/* JADX INFO: loaded from: classes2.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<uk0.c> implements k<T>, uk0.c {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final c<T> parent;
    final int prefetch;
    long produced;
    volatile i<T> queue;

    public InnerQueuedSubscriber(c<T> cVar, int i11) {
        this.prefetch = i11;
        this.limit = i11 - (i11 >> 2);
    }

    @Override // uk0.c
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // uk0.b
    public void onComplete() {
        throw null;
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        throw null;
    }

    @Override // uk0.b
    public void onNext(T t11) {
        if (this.fusionMode != 0) {
            throw null;
        }
        throw null;
    }

    @Override // ze0.k, uk0.b
    public void onSubscribe(uk0.c cVar) {
        if (SubscriptionHelper.setOnce(this, cVar)) {
            if (cVar instanceof f) {
                f fVar = (f) cVar;
                int iRequestFusion = fVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = fVar;
                    this.done = true;
                    throw null;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = fVar;
                    io.reactivex.internal.util.i.d(cVar, this.prefetch);
                    return;
                }
            }
            this.queue = io.reactivex.internal.util.i.b(this.prefetch);
            io.reactivex.internal.util.i.d(cVar, this.prefetch);
        }
    }

    public i<T> queue() {
        return this.queue;
    }

    @Override // uk0.c
    public void request(long j11) {
        if (this.fusionMode != 1) {
            long j12 = this.produced + j11;
            if (j12 < this.limit) {
                this.produced = j12;
            } else {
                this.produced = 0L;
                get().request(j12);
            }
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j11 = this.produced + 1;
            if (j11 != this.limit) {
                this.produced = j11;
            } else {
                this.produced = 0L;
                get().request(j11);
            }
        }
    }

    public void setDone() {
        this.done = true;
    }
}
