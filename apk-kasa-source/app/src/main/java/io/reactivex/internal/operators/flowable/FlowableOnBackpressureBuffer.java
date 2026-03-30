package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableOnBackpressureBuffer<T> extends a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f78990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f78991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f78992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final df0.a f78993f;

    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements ze0.k<T> {
        private static final long serialVersionUID = -2514538129242366402L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final uk0.b<? super T> downstream;
        Throwable error;
        final df0.a onOverflow;
        boolean outputFused;
        final gf0.h<T> queue;
        final AtomicLong requested = new AtomicLong();
        uk0.c upstream;

        BackpressureBufferSubscriber(uk0.b<? super T> bVar, int i11, boolean z11, boolean z12, df0.a aVar) {
            this.downstream = bVar;
            this.onOverflow = aVar;
            this.delayError = z12;
            this.queue = z11 ? new io.reactivex.internal.queue.a<>(i11) : new SpscArrayQueue<>(i11);
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        boolean checkTerminated(boolean z11, boolean z12, uk0.b<? super T> bVar) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (this.delayError) {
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
            this.queue.clear();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                gf0.h<T> hVar = this.queue;
                uk0.b<? super T> bVar = this.downstream;
                int iAddAndGet = 1;
                while (!checkTerminated(this.done, hVar.isEmpty(), bVar)) {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (j12 != j11) {
                        boolean z11 = this.done;
                        T tPoll = hVar.poll();
                        boolean z12 = tPoll == null;
                        if (checkTerminated(z11, z12, bVar)) {
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        bVar.onNext(tPoll);
                        j12++;
                    }
                    if (j12 == j11 && checkTerminated(this.done, hVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j12 != 0 && j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                        this.requested.addAndGet(-j12);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // uk0.b
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th2);
            } else {
                drain();
            }
        }

        @Override // uk0.b
        public void onNext(T t11) {
            if (this.queue.offer(t11)) {
                if (this.outputFused) {
                    this.downstream.onNext(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            this.upstream.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.onOverflow.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                missingBackpressureException.initCause(th2);
            }
            onError(missingBackpressureException);
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void request(long j11) {
            if (this.outputFused || !SubscriptionHelper.validate(j11)) {
                return;
            }
            io.reactivex.internal.util.b.a(this.requested, j11);
            drain();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public FlowableOnBackpressureBuffer(ze0.h<T> hVar, int i11, boolean z11, boolean z12, df0.a aVar) {
        super(hVar);
        this.f78990c = i11;
        this.f78991d = z11;
        this.f78992e = z12;
        this.f78993f = aVar;
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        this.f79009b.H(new BackpressureBufferSubscriber(bVar, this.f78990c, this.f78991d, this.f78992e, this.f78993f));
    }
}
