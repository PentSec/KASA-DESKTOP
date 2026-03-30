package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableFlatMap<T, U> extends a<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final df0.l<? super T, ? extends uk0.a<? extends U>> f78979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f78980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f78981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f78982f;

    static final class InnerSubscriber<T, U> extends AtomicReference<uk0.c> implements ze0.k<U>, io.reactivex.disposables.b {
        private static final long serialVersionUID = -4606175640614850599L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        final long f78983id;
        final int limit;
        final MergeSubscriber<T, U> parent;
        long produced;
        volatile gf0.i<U> queue;

        InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j11) {
            this.f78983id = j11;
            this.parent = mergeSubscriber;
            int i11 = mergeSubscriber.bufferSize;
            this.bufferSize = i11;
            this.limit = i11 >> 2;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // uk0.b
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, th2);
        }

        @Override // uk0.b
        public void onNext(U u11) {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(u11, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.setOnce(this, cVar)) {
                if (cVar instanceof gf0.f) {
                    gf0.f fVar = (gf0.f) cVar;
                    int iRequestFusion = fVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = fVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = fVar;
                    }
                }
                cVar.request(this.bufferSize);
            }
        }

        void requestMore(long j11) {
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
    }

    static final class MergeSubscriber<T, U> extends AtomicInteger implements ze0.k<T>, uk0.c {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final uk0.b<? super U> downstream;
        final AtomicThrowable errs = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final df0.l<? super T, ? extends uk0.a<? extends U>> mapper;
        final int maxConcurrency;
        volatile gf0.h<U> queue;
        final AtomicLong requested;
        int scalarEmitted;
        final int scalarLimit;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        long uniqueId;
        uk0.c upstream;
        static final InnerSubscriber<?, ?>[] EMPTY = new InnerSubscriber[0];
        static final InnerSubscriber<?, ?>[] CANCELLED = new InnerSubscriber[0];

        MergeSubscriber(uk0.b<? super U> bVar, df0.l<? super T, ? extends uk0.a<? extends U>> lVar, boolean z11, int i11, int i12) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.subscribers = atomicReference;
            this.requested = new AtomicLong();
            this.downstream = bVar;
            this.mapper = lVar;
            this.delayErrors = z11;
            this.maxConcurrency = i11;
            this.bufferSize = i12;
            this.scalarLimit = Math.max(1, i11 >> 1);
            atomicReference.lazySet(EMPTY);
        }

        boolean addInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                if (innerSubscriberArr == CANCELLED) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!androidx.lifecycle.c.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        @Override // uk0.c
        public void cancel() {
            gf0.h<U> hVar;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            disposeAll();
            if (getAndIncrement() != 0 || (hVar = this.queue) == null) {
                return;
            }
            hVar.clear();
        }

        boolean checkTerminate() {
            if (this.cancelled) {
                clearScalarQueue();
                return true;
            }
            if (this.delayErrors || this.errs.get() == null) {
                return false;
            }
            clearScalarQueue();
            Throwable thTerminate = this.errs.terminate();
            if (thTerminate != ExceptionHelper.f79479a) {
                this.downstream.onError(thTerminate);
            }
            return true;
        }

        void clearScalarQueue() {
            gf0.h<U> hVar = this.queue;
            if (hVar != null) {
                hVar.clear();
            }
        }

        void disposeAll() {
            InnerSubscriber<?, ?>[] andSet;
            InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = CANCELLED;
            if (innerSubscriberArr == innerSubscriberArr2 || (andSet = this.subscribers.getAndSet(innerSubscriberArr2)) == innerSubscriberArr2) {
                return;
            }
            for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                innerSubscriber.dispose();
            }
            Throwable thTerminate = this.errs.terminate();
            if (thTerminate == null || thTerminate == ExceptionHelper.f79479a) {
                return;
            }
            if0.a.r(thTerminate);
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void drainLoop() {
            long j11;
            long j12;
            boolean z11;
            int i11;
            int i12;
            long j13;
            Object obj;
            uk0.b<? super U> bVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                gf0.h<U> hVar = this.queue;
                long jAddAndGet = this.requested.get();
                boolean z12 = jAddAndGet == LocationRequestCompat.PASSIVE_INTERVAL;
                long j14 = 0;
                long j15 = 0;
                if (hVar != null) {
                    do {
                        long j16 = 0;
                        obj = null;
                        while (true) {
                            if (jAddAndGet == 0) {
                                break;
                            }
                            U uPoll = hVar.poll();
                            if (checkTerminate()) {
                                return;
                            }
                            if (uPoll == null) {
                                obj = uPoll;
                                break;
                            }
                            bVar.onNext(uPoll);
                            j15++;
                            j16++;
                            jAddAndGet--;
                            obj = uPoll;
                        }
                        if (j16 != 0) {
                            jAddAndGet = z12 ? LocationRequestCompat.PASSIVE_INTERVAL : this.requested.addAndGet(-j16);
                        }
                        if (jAddAndGet == 0) {
                            break;
                        }
                    } while (obj != null);
                }
                boolean z13 = this.done;
                gf0.h<U> hVar2 = this.queue;
                InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (z13 && ((hVar2 == null || hVar2.isEmpty()) && length == 0)) {
                    Throwable thTerminate = this.errs.terminate();
                    if (thTerminate != ExceptionHelper.f79479a) {
                        if (thTerminate == null) {
                            bVar.onComplete();
                            return;
                        } else {
                            bVar.onError(thTerminate);
                            return;
                        }
                    }
                    return;
                }
                int i13 = iAddAndGet;
                if (length != 0) {
                    long j17 = this.lastId;
                    int i14 = this.lastIndex;
                    if (length <= i14 || innerSubscriberArr[i14].f78983id != j17) {
                        if (length <= i14) {
                            i14 = 0;
                        }
                        for (int i15 = 0; i15 < length && innerSubscriberArr[i14].f78983id != j17; i15++) {
                            i14++;
                            if (i14 == length) {
                                i14 = 0;
                            }
                        }
                        this.lastIndex = i14;
                        this.lastId = innerSubscriberArr[i14].f78983id;
                    }
                    int i16 = i14;
                    boolean z14 = false;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length) {
                            z11 = z14;
                            break;
                        }
                        if (checkTerminate()) {
                            return;
                        }
                        InnerSubscriber<T, U> innerSubscriber = innerSubscriberArr[i16];
                        Object obj2 = null;
                        while (!checkTerminate()) {
                            gf0.i<U> iVar = innerSubscriber.queue;
                            if (iVar == null) {
                                i11 = length;
                            } else {
                                i11 = length;
                                Object obj3 = obj2;
                                long j18 = j14;
                                while (true) {
                                    if (jAddAndGet == j14) {
                                        break;
                                    }
                                    try {
                                        U uPoll2 = iVar.poll();
                                        if (uPoll2 == null) {
                                            obj3 = uPoll2;
                                            j14 = 0;
                                            break;
                                        }
                                        bVar.onNext(uPoll2);
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        jAddAndGet--;
                                        j18++;
                                        obj3 = uPoll2;
                                        j14 = 0;
                                    } catch (Throwable th2) {
                                        io.reactivex.exceptions.a.b(th2);
                                        innerSubscriber.dispose();
                                        this.errs.addThrowable(th2);
                                        if (!this.delayErrors) {
                                            this.upstream.cancel();
                                        }
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        removeInner(innerSubscriber);
                                        i17++;
                                        z14 = true;
                                        i12 = 1;
                                    }
                                }
                                if (j18 != j14) {
                                    jAddAndGet = !z12 ? this.requested.addAndGet(-j18) : LocationRequestCompat.PASSIVE_INTERVAL;
                                    innerSubscriber.requestMore(j18);
                                    j13 = 0;
                                } else {
                                    j13 = j14;
                                }
                                if (jAddAndGet != j13 && obj3 != null) {
                                    length = i11;
                                    obj2 = obj3;
                                    j14 = 0;
                                }
                            }
                            boolean z15 = innerSubscriber.done;
                            gf0.i<U> iVar2 = innerSubscriber.queue;
                            if (z15 && (iVar2 == null || iVar2.isEmpty())) {
                                removeInner(innerSubscriber);
                                if (checkTerminate()) {
                                    return;
                                }
                                j15++;
                                z14 = true;
                            }
                            if (jAddAndGet == 0) {
                                z11 = z14;
                                break;
                            }
                            i16++;
                            if (i16 == i11) {
                                i16 = 0;
                            }
                            i12 = 1;
                            i17 += i12;
                            length = i11;
                            j14 = 0;
                        }
                        return;
                    }
                    this.lastIndex = i16;
                    this.lastId = innerSubscriberArr[i16].f78983id;
                    j12 = j15;
                    j11 = 0;
                } else {
                    j11 = 0;
                    j12 = j15;
                    z11 = false;
                }
                if (j12 != j11 && !this.cancelled) {
                    this.upstream.request(j12);
                }
                if (z11) {
                    iAddAndGet = i13;
                } else {
                    iAddAndGet = addAndGet(-i13);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        gf0.i<U> getInnerQueue(InnerSubscriber<T, U> innerSubscriber) {
            gf0.i<U> iVar = innerSubscriber.queue;
            if (iVar != null) {
                return iVar;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
            innerSubscriber.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        gf0.i<U> getMainQueue() {
            gf0.h<U> aVar = this.queue;
            if (aVar == null) {
                aVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                this.queue = aVar;
            }
            return aVar;
        }

        void innerError(InnerSubscriber<T, U> innerSubscriber, Throwable th2) {
            if (!this.errs.addThrowable(th2)) {
                if0.a.r(th2);
                return;
            }
            innerSubscriber.done = true;
            if (!this.delayErrors) {
                this.upstream.cancel();
                for (InnerSubscriber<?, ?> innerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                    innerSubscriber2.dispose();
                }
            }
            drain();
        }

        @Override // uk0.b
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // uk0.b
        public void onError(Throwable th2) {
            if (this.done) {
                if0.a.r(th2);
                return;
            }
            if (!this.errs.addThrowable(th2)) {
                if0.a.r(th2);
                return;
            }
            this.done = true;
            if (!this.delayErrors) {
                for (InnerSubscriber<?, ?> innerSubscriber : this.subscribers.getAndSet(CANCELLED)) {
                    innerSubscriber.dispose();
                }
            }
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // uk0.b
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            try {
                uk0.a aVar = (uk0.a) ff0.a.e(this.mapper.apply(t11), "The mapper returned a null Publisher");
                if (!(aVar instanceof Callable)) {
                    long j11 = this.uniqueId;
                    this.uniqueId = 1 + j11;
                    InnerSubscriber innerSubscriber = new InnerSubscriber(this, j11);
                    if (addInner(innerSubscriber)) {
                        aVar.subscribe(innerSubscriber);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) aVar).call();
                    if (objCall != null) {
                        tryEmitScalar(objCall);
                        return;
                    }
                    if (this.maxConcurrency == Integer.MAX_VALUE || this.cancelled) {
                        return;
                    }
                    int i11 = this.scalarEmitted + 1;
                    this.scalarEmitted = i11;
                    int i12 = this.scalarLimit;
                    if (i11 == i12) {
                        this.scalarEmitted = 0;
                        this.upstream.request(i12);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.errs.addThrowable(th2);
                    drain();
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.upstream.cancel();
                onError(th3);
            }
        }

        @Override // ze0.k, uk0.b
        public void onSubscribe(uk0.c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                int i11 = this.maxConcurrency;
                if (i11 == Integer.MAX_VALUE) {
                    cVar.request(LocationRequestCompat.PASSIVE_INTERVAL);
                } else {
                    cVar.request(i11);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void removeInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerSubscriberArr[i11] == innerSubscriber) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = EMPTY;
                } else {
                    InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i11);
                    System.arraycopy(innerSubscriberArr, i11 + 1, innerSubscriberArr3, i11, (length - i11) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!androidx.lifecycle.c.a(this.subscribers, innerSubscriberArr, innerSubscriberArr2));
        }

        @Override // uk0.c
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                io.reactivex.internal.util.b.a(this.requested, j11);
                drain();
            }
        }

        void tryEmit(U u11, InnerSubscriber<T, U> innerSubscriber) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j11 = this.requested.get();
                gf0.i<U> innerQueue = innerSubscriber.queue;
                if (j11 == 0 || !(innerQueue == null || innerQueue.isEmpty())) {
                    if (innerQueue == null) {
                        innerQueue = getInnerQueue(innerSubscriber);
                    }
                    if (!innerQueue.offer(u11)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.downstream.onNext(u11);
                    if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                        this.requested.decrementAndGet();
                    }
                    innerSubscriber.requestMore(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                gf0.i spscArrayQueue = innerSubscriber.queue;
                if (spscArrayQueue == null) {
                    spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                    innerSubscriber.queue = spscArrayQueue;
                }
                if (!spscArrayQueue.offer(u11)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        void tryEmitScalar(U u11) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j11 = this.requested.get();
                gf0.i<U> mainQueue = this.queue;
                if (j11 == 0 || !(mainQueue == null || mainQueue.isEmpty())) {
                    if (mainQueue == null) {
                        mainQueue = getMainQueue();
                    }
                    if (!mainQueue.offer(u11)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.downstream.onNext(u11);
                    if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                        this.requested.decrementAndGet();
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                        int i11 = this.scalarEmitted + 1;
                        this.scalarEmitted = i11;
                        int i12 = this.scalarLimit;
                        if (i11 == i12) {
                            this.scalarEmitted = 0;
                            this.upstream.request(i12);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!getMainQueue().offer(u11)) {
                onError(new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }
    }

    public FlowableFlatMap(ze0.h<T> hVar, df0.l<? super T, ? extends uk0.a<? extends U>> lVar, boolean z11, int i11, int i12) {
        super(hVar);
        this.f78979c = lVar;
        this.f78980d = z11;
        this.f78981e = i11;
        this.f78982f = i12;
    }

    public static <T, U> ze0.k<T> N(uk0.b<? super U> bVar, df0.l<? super T, ? extends uk0.a<? extends U>> lVar, boolean z11, int i11, int i12) {
        return new MergeSubscriber(bVar, lVar, z11, i11, i12);
    }

    @Override // ze0.h
    protected void I(uk0.b<? super U> bVar) {
        if (l.b(this.f79009b, bVar, this.f78979c)) {
            return;
        }
        this.f79009b.H(N(bVar, this.f78979c, this.f78980d, this.f78981e, this.f78982f));
    }
}
