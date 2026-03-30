package io.reactivex.internal.subscriptions;

import gf0.f;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasicQueueSubscription<T> extends AtomicLong implements f<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // uk0.c
    public abstract /* synthetic */ void cancel();

    @Override // gf0.i
    public abstract /* synthetic */ void clear();

    @Override // gf0.i
    public abstract /* synthetic */ boolean isEmpty();

    @Override // gf0.i
    public final boolean offer(T t11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // gf0.i
    public abstract /* synthetic */ T poll() throws Exception;

    @Override // uk0.c
    public abstract /* synthetic */ void request(long j11);

    @Override // gf0.e
    public abstract /* synthetic */ int requestFusion(int i11);

    public final boolean offer(T t11, T t12) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
