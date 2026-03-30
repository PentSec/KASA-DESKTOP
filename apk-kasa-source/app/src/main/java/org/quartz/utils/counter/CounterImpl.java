package org.quartz.utils.counter;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class CounterImpl implements Serializable {
    private static final long serialVersionUID = -1529134342654953984L;
    private AtomicLong value;

    public CounterImpl() {
        this(0L);
    }

    public long decrement() {
        return this.value.decrementAndGet();
    }

    public long getAndSet(long j11) {
        return this.value.getAndSet(j11);
    }

    public long getValue() {
        return this.value.get();
    }

    public long increment() {
        return this.value.incrementAndGet();
    }

    public void setValue(long j11) {
        this.value.set(j11);
    }

    public CounterImpl(long j11) {
        this.value = new AtomicLong(j11);
    }

    public long decrement(long j11) {
        return this.value.addAndGet(j11 * (-1));
    }

    public long increment(long j11) {
        return this.value.addAndGet(j11);
    }
}
