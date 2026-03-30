package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements ze0.v<T>, io.reactivex.disposables.b {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    final ze0.v<? super hf0.a<K, V>> downstream;
    final df0.l<? super T, ? extends K> keySelector;
    io.reactivex.disposables.b upstream;
    final df0.l<? super T, ? extends V> valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final Map<Object, v<K, V>> groups = new ConcurrentHashMap();

    public ObservableGroupBy$GroupByObserver(ze0.v<? super hf0.a<K, V>> vVar, df0.l<? super T, ? extends K> lVar, df0.l<? super T, ? extends V> lVar2, int i11, boolean z11) {
        this.downstream = vVar;
        this.keySelector = lVar;
        this.valueSelector = lVar2;
        this.bufferSize = i11;
        this.delayError = z11;
        lazySet(1);
    }

    public void cancel(K k11) {
        if (k11 == null) {
            k11 = (K) NULL_KEY;
        }
        this.groups.remove(k11);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // ze0.v
    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((v) it.next()).onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // ze0.v
    public void onError(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((v) it.next()).onError(th2);
        }
        this.downstream.onError(th2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ze0.v
    public void onNext(T t11) {
        try {
            K kApply = this.keySelector.apply(t11);
            Object obj = kApply != null ? kApply : NULL_KEY;
            v<K, V> vVar = this.groups.get(obj);
            v vVar2 = vVar;
            if (vVar == false) {
                if (this.cancelled.get()) {
                    return;
                }
                v<K, V> vVarT1 = v.t1(kApply, this.bufferSize, this, this.delayError);
                this.groups.put(obj, vVarT1);
                getAndIncrement();
                this.downstream.onNext(vVarT1);
                vVar2 = vVarT1;
            }
            try {
                vVar2.onNext(ff0.a.e(this.valueSelector.apply(t11), "The value supplied is null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            this.upstream.dispose();
            onError(th3);
        }
    }

    @Override // ze0.v
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
