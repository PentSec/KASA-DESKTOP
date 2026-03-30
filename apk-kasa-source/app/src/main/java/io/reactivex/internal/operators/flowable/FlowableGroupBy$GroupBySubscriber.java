package io.reactivex.internal.operators.flowable;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<cf0.a<K, V>> implements ze0.k<T> {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    boolean done;
    final uk0.b<? super cf0.a<K, V>> downstream;
    Throwable error;
    final Queue<j<K, V>> evictedGroups;
    volatile boolean finished;
    final Map<Object, j<K, V>> groups;
    final df0.l<? super T, ? extends K> keySelector;
    boolean outputFused;
    final io.reactivex.internal.queue.a<cf0.a<K, V>> queue;
    uk0.c upstream;
    final df0.l<? super T, ? extends V> valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger groupCount = new AtomicInteger(1);

    public FlowableGroupBy$GroupBySubscriber(uk0.b<? super cf0.a<K, V>> bVar, df0.l<? super T, ? extends K> lVar, df0.l<? super T, ? extends V> lVar2, int i11, boolean z11, Map<Object, j<K, V>> map, Queue<j<K, V>> queue) {
        this.downstream = bVar;
        this.keySelector = lVar;
        this.valueSelector = lVar2;
        this.bufferSize = i11;
        this.delayError = z11;
        this.groups = map;
        this.evictedGroups = queue;
        this.queue = new io.reactivex.internal.queue.a<>(i11);
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i11 = 0;
            while (true) {
                j<K, V> jVarPoll = this.evictedGroups.poll();
                if (jVarPoll == null) {
                    break;
                }
                jVarPoll.onComplete();
                i11++;
            }
            if (i11 != 0) {
                this.groupCount.addAndGet(-i11);
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, uk0.c
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    boolean checkTerminated(boolean z11, boolean z12, uk0.b<?> bVar, io.reactivex.internal.queue.a<?> aVar) {
        if (this.cancelled.get()) {
            aVar.clear();
            return true;
        }
        if (this.delayError) {
            if (!z11 || !z12) {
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
        if (!z11) {
            return false;
        }
        Throwable th3 = this.error;
        if (th3 != null) {
            aVar.clear();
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
        io.reactivex.internal.queue.a<cf0.a<K, V>> aVar = this.queue;
        uk0.b<? super cf0.a<K, V>> bVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled.get()) {
            boolean z11 = this.finished;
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
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    void drainNormal() {
        io.reactivex.internal.queue.a<cf0.a<K, V>> aVar = this.queue;
        uk0.b<? super cf0.a<K, V>> bVar = this.downstream;
        int iAddAndGet = 1;
        do {
            long j11 = this.requested.get();
            long j12 = 0;
            while (j12 != j11) {
                boolean z11 = this.finished;
                cf0.a<K, V> aVarPoll = aVar.poll();
                boolean z12 = aVarPoll == null;
                if (checkTerminated(z11, z12, bVar, aVar)) {
                    return;
                }
                if (z12) {
                    break;
                }
                bVar.onNext(aVarPoll);
                j12++;
            }
            if (j12 == j11 && checkTerminated(this.finished, aVar.isEmpty(), bVar, aVar)) {
                return;
            }
            if (j12 != 0) {
                if (j11 != LocationRequestCompat.PASSIVE_INTERVAL) {
                    this.requested.addAndGet(-j12);
                }
                this.upstream.request(j12);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // uk0.b
    public void onComplete() {
        if (this.done) {
            return;
        }
        Iterator<j<K, V>> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().onComplete();
        }
        this.groups.clear();
        Queue<j<K, V>> queue = this.evictedGroups;
        if (queue != null) {
            queue.clear();
        }
        this.done = true;
        this.finished = true;
        drain();
    }

    @Override // uk0.b
    public void onError(Throwable th2) {
        if (this.done) {
            if0.a.r(th2);
            return;
        }
        this.done = true;
        Iterator<j<K, V>> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().onError(th2);
        }
        this.groups.clear();
        Queue<j<K, V>> queue = this.evictedGroups;
        if (queue != null) {
            queue.clear();
        }
        this.error = th2;
        this.finished = true;
        drain();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // uk0.b
    public void onNext(T t11) {
        boolean z11;
        j jVar;
        if (this.done) {
            return;
        }
        io.reactivex.internal.queue.a<cf0.a<K, V>> aVar = this.queue;
        try {
            K kApply = this.keySelector.apply(t11);
            Object obj = kApply != null ? kApply : NULL_KEY;
            j<K, V> jVar2 = this.groups.get(obj);
            if (jVar2 != null) {
                z11 = false;
                jVar = jVar2;
            } else {
                if (this.cancelled.get()) {
                    return;
                }
                j jVarN = j.N(kApply, this.bufferSize, this, this.delayError);
                this.groups.put(obj, jVarN);
                this.groupCount.getAndIncrement();
                z11 = true;
                jVar = jVarN;
            }
            try {
                jVar.onNext(ff0.a.e(this.valueSelector.apply(t11), "The valueSelector returned null"));
                completeEvictions();
                if (z11) {
                    aVar.offer(jVar);
                    drain();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.cancel();
                onError(th2);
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
            cVar.request(this.bufferSize);
        }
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

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, gf0.i
    public cf0.a<K, V> poll() {
        return this.queue.poll();
    }

    public void cancel(K k11) {
        if (k11 == null) {
            k11 = (K) NULL_KEY;
        }
        this.groups.remove(k11);
        if (this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }
    }
}
