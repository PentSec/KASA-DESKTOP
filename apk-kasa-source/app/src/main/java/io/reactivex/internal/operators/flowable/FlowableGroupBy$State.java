package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements uk0.a<T> {
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final io.reactivex.internal.queue.a<T> queue;
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicReference<uk0.b<? super T>> actual = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    FlowableGroupBy$State(int i11, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k11, boolean z11) {
        this.queue = new io.reactivex.internal.queue.a<>(i11);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k11;
        this.delayError = z11;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
            drain();
        }
    }

    boolean checkTerminated(boolean z11, boolean z12, uk0.b<? super T> bVar, boolean z13, long j11) {
        if (this.cancelled.get()) {
            while (this.queue.poll() != null) {
                j11++;
            }
            if (j11 != 0) {
                this.parent.upstream.request(j11);
            }
            return true;
        }
        if (!z11) {
            return false;
        }
        if (z13) {
            if (!z12) {
                return false;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                bVar.onError(th2);
            } else {
                bVar.onComplete();
            }
            return true;
        }
        Throwable th3 = this.error;
        if (th3 != null) {
            this.queue.clear();
            bVar.onError(th3);
            return true;
        }
        if (!z12) {
            return false;
        }
        bVar.onComplete();
        return true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
    public void clear() {
        io.reactivex.internal.queue.a<T> aVar = this.queue;
        while (aVar.poll() != null) {
            this.produced++;
        }
        tryReplenish();
    }

    void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    void drainFused() {
        Throwable th2;
        io.reactivex.internal.queue.a<T> aVar = this.queue;
        uk0.b<? super T> bVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (bVar != null) {
                if (this.cancelled.get()) {
                    return;
                }
                boolean z11 = this.done;
                if (z11 && !this.delayError && (th2 = this.error) != null) {
                    aVar.clear();
                    bVar.onError(th2);
                    return;
                }
                bVar.onNext(null);
                if (z11) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        bVar.onError(th3);
                        return;
                    } else {
                        bVar.onComplete();
                        return;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (bVar == null) {
                bVar = this.actual.get();
            }
        }
    }

    void drainNormal() {
        io.reactivex.internal.queue.a<T> aVar = this.queue;
        boolean z11 = this.delayError;
        uk0.b<? super T> bVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (bVar != null) {
                long j11 = this.requested.get();
                long j12 = 0;
                while (true) {
                    if (j12 == j11) {
                        break;
                    }
                    boolean z12 = this.done;
                    T tPoll = aVar.poll();
                    boolean z13 = tPoll == null;
                    long j13 = j12;
                    if (checkTerminated(z12, z13, bVar, z11, j12)) {
                        return;
                    }
                    if (z13) {
                        j12 = j13;
                        break;
                    } else {
                        bVar.onNext(tPoll);
                        j12 = j13 + 1;
                    }
                }
                if (j12 == j11) {
                    long j14 = j12;
                    if (checkTerminated(this.done, aVar.isEmpty(), bVar, z11, j12)) {
                        return;
                    } else {
                        j12 = j14;
                    }
                }
                if (j12 != 0) {
                    if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                        this.requested.addAndGet(-j12);
                    }
                    this.parent.upstream.request(j12);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (bVar == null) {
                bVar = this.actual.get();
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
    public boolean isEmpty() {
        if (!this.queue.isEmpty()) {
            return false;
        }
        tryReplenish();
        return true;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
    }

    public void onNext(T t11) {
        this.queue.offer(t11);
        drain();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
    public T poll() {
        T tPoll = this.queue.poll();
        if (tPoll != null) {
            this.produced++;
            return tPoll;
        }
        tryReplenish();
        return null;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
    public void request(long j11) {
        if (SubscriptionHelper.validate(j11)) {
            io.reactivex.internal.util.b.a(this.requested, j11);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.e
    public int requestFusion(int i11) {
        if ((i11 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    @Override // uk0.a
    public void subscribe(uk0.b<? super T> bVar) {
        if (!this.once.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), bVar);
            return;
        }
        bVar.onSubscribe(this);
        this.actual.lazySet(bVar);
        drain();
    }

    void tryReplenish() {
        int i11 = this.produced;
        if (i11 != 0) {
            this.produced = 0;
            this.parent.upstream.request(i11);
        }
    }
}
