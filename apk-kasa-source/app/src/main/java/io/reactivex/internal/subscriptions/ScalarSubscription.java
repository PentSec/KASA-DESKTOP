package io.reactivex.internal.subscriptions;

import gf0.f;
import java.util.concurrent.atomic.AtomicInteger;
import uk0.b;

/* JADX INFO: loaded from: classes2.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements f<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final b<? super T> subscriber;
    final T value;

    public ScalarSubscription(b<? super T> bVar, T t11) {
        this.subscriber = bVar;
        this.value = t11;
    }

    @Override // uk0.c
    public void cancel() {
        lazySet(2);
    }

    @Override // gf0.i
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // gf0.i
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // gf0.i
    public boolean offer(T t11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // gf0.i
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // uk0.c
    public void request(long j11) {
        if (SubscriptionHelper.validate(j11) && compareAndSet(0, 1)) {
            b<? super T> bVar = this.subscriber;
            bVar.onNext(this.value);
            if (get() != 2) {
                bVar.onComplete();
            }
        }
    }

    @Override // gf0.e
    public int requestFusion(int i11) {
        return i11 & 1;
    }

    public boolean offer(T t11, T t12) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
