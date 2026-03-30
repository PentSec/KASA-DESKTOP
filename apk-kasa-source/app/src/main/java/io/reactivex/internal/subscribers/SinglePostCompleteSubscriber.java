package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ze0.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements k<T>, uk0.c {
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    protected final uk0.b<? super R> downstream;
    protected long produced;
    protected uk0.c upstream;
    protected R value;

    public SinglePostCompleteSubscriber(uk0.b<? super R> bVar) {
        this.downstream = bVar;
    }

    @Override // uk0.c
    public void cancel() {
        this.upstream.cancel();
    }

    protected final void complete(R r11) {
        long j11 = this.produced;
        if (j11 != 0) {
            io.reactivex.internal.util.b.c(this, j11);
        }
        while (true) {
            long j12 = get();
            if ((j12 & Long.MIN_VALUE) != 0) {
                onDrop(r11);
                return;
            }
            if ((j12 & Long.MAX_VALUE) != 0) {
                lazySet(-9223372036854775807L);
                this.downstream.onNext(r11);
                this.downstream.onComplete();
                return;
            } else {
                this.value = r11;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.value = null;
                }
            }
        }
    }

    @Override // uk0.b
    public abstract /* synthetic */ void onComplete();

    @Override // uk0.b
    public abstract /* synthetic */ void onError(Throwable th2);

    @Override // uk0.b
    public abstract /* synthetic */ void onNext(T t11);

    @Override // ze0.k, uk0.b
    public void onSubscribe(uk0.c cVar) {
        if (SubscriptionHelper.validate(this.upstream, cVar)) {
            this.upstream = cVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uk0.c
    public final void request(long j11) {
        long j12;
        if (SubscriptionHelper.validate(j11)) {
            do {
                j12 = get();
                if ((j12 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.downstream.onNext(this.value);
                        this.downstream.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j12, io.reactivex.internal.util.b.b(j12, j11)));
            this.upstream.request(j11);
        }
    }

    protected void onDrop(R r11) {
    }
}
