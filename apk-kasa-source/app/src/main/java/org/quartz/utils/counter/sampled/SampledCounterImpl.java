package org.quartz.utils.counter.sampled;

import java.util.TimerTask;
import org.quartz.utils.counter.CounterImpl;

/* JADX INFO: loaded from: classes8.dex */
public class SampledCounterImpl extends CounterImpl {
    private static final int MILLIS_PER_SEC = 1000;
    private static final long serialVersionUID = -3605369302464131521L;
    protected final org.quartz.utils.a<TimeStampedCounterValue> history;
    private final long intervalMillis;
    protected final boolean resetOnSample;
    private final TimerTask samplerTask;

    public SampledCounterImpl(a aVar) {
        throw null;
    }

    public TimeStampedCounterValue[] getAllSampleValues() {
        org.quartz.utils.a<TimeStampedCounterValue> aVar = this.history;
        return aVar.d(new TimeStampedCounterValue[aVar.a()]);
    }

    public long getAndReset() {
        return getAndSet(0L);
    }

    public long getIntervalMillis() {
        return this.intervalMillis;
    }

    public TimeStampedCounterValue getMostRecentSample() {
        return this.history.b();
    }

    public TimerTask getTimerTask() {
        return this.samplerTask;
    }

    void recordSample() {
        this.history.c(new TimeStampedCounterValue(System.currentTimeMillis(), this.resetOnSample ? getAndReset() : getValue()));
    }

    public void shutdown() {
        TimerTask timerTask = this.samplerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }
}
