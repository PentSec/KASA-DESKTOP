package io.reactivex.processors;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import uk0.c;

/* JADX INFO: loaded from: classes4.dex */
public final class UnicastProcessor<T> extends a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.internal.queue.a<T> f79500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<Runnable> f79501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f79502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f79503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Throwable f79504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AtomicReference<uk0.b<? super T>> f79505g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile boolean f79506i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AtomicBoolean f79507k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final BasicIntQueueSubscription<T> f79508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final AtomicLong f79509p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f79510q;

    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        UnicastQueueSubscription() {
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void cancel() {
            if (UnicastProcessor.this.f79506i) {
                return;
            }
            UnicastProcessor.this.f79506i = true;
            UnicastProcessor.this.Q();
            UnicastProcessor.this.f79505g.lazySet(null);
            if (UnicastProcessor.this.f79508o.getAndIncrement() == 0) {
                UnicastProcessor.this.f79505g.lazySet(null);
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                if (unicastProcessor.f79510q) {
                    return;
                }
                unicastProcessor.f79500b.clear();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
        public void clear() {
            UnicastProcessor.this.f79500b.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
        public boolean isEmpty() {
            return UnicastProcessor.this.f79500b.isEmpty();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
        public T poll() {
            return UnicastProcessor.this.f79500b.poll();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                io.reactivex.internal.util.b.a(UnicastProcessor.this.f79509p, j11);
                UnicastProcessor.this.R();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.e
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f79510q = true;
            return 2;
        }
    }

    UnicastProcessor(int i11) {
        this(i11, null, true);
    }

    public static <T> UnicastProcessor<T> P(int i11) {
        return new UnicastProcessor<>(i11);
    }

    @Override // ze0.h
    protected void I(uk0.b<? super T> bVar) {
        if (this.f79507k.get() || !this.f79507k.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), bVar);
            return;
        }
        bVar.onSubscribe(this.f79508o);
        this.f79505g.set(bVar);
        if (this.f79506i) {
            this.f79505g.lazySet(null);
        } else {
            R();
        }
    }

    boolean O(boolean z11, boolean z12, boolean z13, uk0.b<? super T> bVar, io.reactivex.internal.queue.a<T> aVar) {
        if (this.f79506i) {
            aVar.clear();
            this.f79505g.lazySet(null);
            return true;
        }
        if (!z12) {
            return false;
        }
        if (z11 && this.f79504f != null) {
            aVar.clear();
            this.f79505g.lazySet(null);
            bVar.onError(this.f79504f);
            return true;
        }
        if (!z13) {
            return false;
        }
        Throwable th2 = this.f79504f;
        this.f79505g.lazySet(null);
        if (th2 != null) {
            bVar.onError(th2);
        } else {
            bVar.onComplete();
        }
        return true;
    }

    void Q() {
        Runnable andSet = this.f79501c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    void R() {
        if (this.f79508o.getAndIncrement() != 0) {
            return;
        }
        uk0.b<? super T> bVar = this.f79505g.get();
        int iAddAndGet = 1;
        while (bVar == null) {
            iAddAndGet = this.f79508o.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                bVar = this.f79505g.get();
            }
        }
        if (this.f79510q) {
            S(bVar);
        } else {
            T(bVar);
        }
    }

    void S(uk0.b<? super T> bVar) {
        io.reactivex.internal.queue.a<T> aVar = this.f79500b;
        int iAddAndGet = 1;
        boolean z11 = !this.f79502d;
        while (!this.f79506i) {
            boolean z12 = this.f79503e;
            if (z11 && z12 && this.f79504f != null) {
                aVar.clear();
                this.f79505g.lazySet(null);
                bVar.onError(this.f79504f);
                return;
            }
            bVar.onNext(null);
            if (z12) {
                this.f79505g.lazySet(null);
                Throwable th2 = this.f79504f;
                if (th2 != null) {
                    bVar.onError(th2);
                    return;
                } else {
                    bVar.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f79508o.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.f79505g.lazySet(null);
    }

    void T(uk0.b<? super T> bVar) {
        long j11;
        io.reactivex.internal.queue.a<T> aVar = this.f79500b;
        boolean z11 = true;
        boolean z12 = !this.f79502d;
        int iAddAndGet = 1;
        while (true) {
            long j12 = this.f79509p.get();
            long j13 = 0;
            while (true) {
                if (j12 == j13) {
                    j11 = j13;
                    break;
                }
                boolean z13 = this.f79503e;
                T tPoll = aVar.poll();
                boolean z14 = tPoll == null ? z11 : false;
                j11 = j13;
                if (O(z12, z13, z14, bVar, aVar)) {
                    return;
                }
                if (z14) {
                    break;
                }
                bVar.onNext(tPoll);
                j13 = 1 + j11;
                z11 = true;
            }
            if (j12 == j13 && O(z12, this.f79503e, aVar.isEmpty(), bVar, aVar)) {
                return;
            }
            if (j11 != 0 && j12 != LocationRequestCompat.PASSIVE_INTERVAL) {
                this.f79509p.addAndGet(-j11);
            }
            iAddAndGet = this.f79508o.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                z11 = true;
            }
        }
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.f79503e || this.f79506i) {
            return;
        }
        this.f79503e = true;
        Q();
        R();
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        ff0.a.e(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79503e || this.f79506i) {
            if0.a.r(th2);
            return;
        }
        this.f79504f = th2;
        this.f79503e = true;
        Q();
        R();
    }

    @Override // uk0.b
    public void onNext(T t11) {
        ff0.a.e(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f79503e || this.f79506i) {
            return;
        }
        this.f79500b.offer(t11);
        R();
    }

    @Override // uk0.b
    public void onSubscribe(c cVar) {
        if (this.f79503e || this.f79506i) {
            cVar.cancel();
        } else {
            cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
        }
    }

    UnicastProcessor(int i11, Runnable runnable, boolean z11) {
        this.f79500b = new io.reactivex.internal.queue.a<>(ff0.a.f(i11, "capacityHint"));
        this.f79501c = new AtomicReference<>(runnable);
        this.f79502d = z11;
        this.f79505g = new AtomicReference<>();
        this.f79507k = new AtomicBoolean();
        this.f79508o = new UnicastQueueSubscription();
        this.f79509p = new AtomicLong();
    }
}
