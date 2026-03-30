package org.quartz.utils.counter.sampled;

/* JADX INFO: loaded from: classes8.dex */
public class SampledRateCounterImpl extends SampledCounterImpl {
    private static final String OPERATION_NOT_SUPPORTED_MSG = "This operation is not supported. Use SampledCounter Or Counter instead";
    private static final long serialVersionUID = 6531350452676920607L;
    private long denominatorValue;
    private long numeratorValue;

    public SampledRateCounterImpl(b bVar) {
        super(bVar);
    }

    public synchronized void decrement(long j11, long j12) {
        this.numeratorValue -= j11;
        this.denominatorValue -= j12;
    }

    @Override // org.quartz.utils.counter.sampled.SampledCounterImpl
    public synchronized long getAndReset() {
        long value;
        value = getValue();
        setValue(0L, 0L);
        return value;
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public long getAndSet(long j11) {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    public long getMaxValue() {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    public long getMinValue() {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public synchronized long getValue() {
        long j11;
        long j12 = this.denominatorValue;
        j11 = 0;
        if (j12 != 0) {
            j11 = this.numeratorValue / j12;
        }
        return j11;
    }

    public synchronized void increment(long j11, long j12) {
        this.numeratorValue += j11;
        this.denominatorValue += j12;
    }

    public synchronized void setDenominatorValue(long j11) {
        this.denominatorValue = j11;
    }

    public synchronized void setNumeratorValue(long j11) {
        this.numeratorValue = j11;
    }

    public synchronized void setValue(long j11, long j12) {
        this.numeratorValue = j11;
        this.denominatorValue = j12;
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public long decrement() {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public long increment() {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public synchronized void setValue(long j11) {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public long decrement(long j11) {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }

    @Override // org.quartz.utils.counter.CounterImpl
    public long increment(long j11) {
        throw new UnsupportedOperationException(OPERATION_NOT_SUPPORTED_MSG);
    }
}
