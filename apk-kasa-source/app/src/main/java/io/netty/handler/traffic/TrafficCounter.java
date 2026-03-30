package io.netty.handler.traffic;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes7.dex */
public class TrafficCounter {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) TrafficCounter.class);
    final AtomicLong checkInterval;
    private final AtomicLong cumulativeReadBytes;
    private final AtomicLong cumulativeWrittenBytes;
    private final AtomicLong currentReadBytes;
    private final AtomicLong currentWrittenBytes;
    final ScheduledExecutorService executor;
    private long lastCumulativeTime;
    private volatile long lastReadBytes;
    private long lastReadThroughput;
    private volatile long lastReadingTime;
    final AtomicLong lastTime;
    private long lastWriteThroughput;
    private volatile long lastWritingTime;
    private volatile long lastWrittenBytes;
    Runnable monitor;
    volatile boolean monitorActive;
    final String name;
    private long readingTime;
    private long realWriteThroughput;
    private final AtomicLong realWrittenBytes;
    volatile ScheduledFuture<?> scheduledFuture;
    final AbstractTrafficShapingHandler trafficShapingHandler;
    private long writingTime;

    private final class TrafficMonitoringTask implements Runnable {
        private TrafficMonitoringTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TrafficCounter.this.monitorActive) {
                TrafficCounter.this.resetAccounting(TrafficCounter.milliSecondFromNano());
                TrafficCounter trafficCounter = TrafficCounter.this;
                AbstractTrafficShapingHandler abstractTrafficShapingHandler = trafficCounter.trafficShapingHandler;
                if (abstractTrafficShapingHandler != null) {
                    abstractTrafficShapingHandler.doAccounting(trafficCounter);
                }
            }
        }
    }

    public TrafficCounter(ScheduledExecutorService scheduledExecutorService, String str, long j11) {
        this.currentWrittenBytes = new AtomicLong();
        this.currentReadBytes = new AtomicLong();
        this.cumulativeWrittenBytes = new AtomicLong();
        this.cumulativeReadBytes = new AtomicLong();
        this.lastTime = new AtomicLong();
        this.realWrittenBytes = new AtomicLong();
        this.checkInterval = new AtomicLong(1000L);
        this.name = (String) ObjectUtil.checkNotNull(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.trafficShapingHandler = null;
        this.executor = scheduledExecutorService;
        init(j11);
    }

    private void init(long j11) {
        this.lastCumulativeTime = System.currentTimeMillis();
        long jMilliSecondFromNano = milliSecondFromNano();
        this.writingTime = jMilliSecondFromNano;
        this.readingTime = jMilliSecondFromNano;
        this.lastWritingTime = jMilliSecondFromNano;
        this.lastReadingTime = this.writingTime;
        configure(j11);
    }

    public static long milliSecondFromNano() {
        return System.nanoTime() / 1000000;
    }

    void bytesRealWriteFlowControl(long j11) {
        this.realWrittenBytes.addAndGet(j11);
    }

    void bytesRecvFlowControl(long j11) {
        this.currentReadBytes.addAndGet(j11);
        this.cumulativeReadBytes.addAndGet(j11);
    }

    void bytesWriteFlowControl(long j11) {
        this.currentWrittenBytes.addAndGet(j11);
        this.cumulativeWrittenBytes.addAndGet(j11);
    }

    public long checkInterval() {
        return this.checkInterval.get();
    }

    public void configure(long j11) {
        long j12 = (j11 / 10) * 10;
        if (this.checkInterval.getAndSet(j12) != j12) {
            if (j12 <= 0) {
                stop();
                this.lastTime.set(milliSecondFromNano());
            } else {
                stop();
                start();
            }
        }
    }

    public long cumulativeReadBytes() {
        return this.cumulativeReadBytes.get();
    }

    public long cumulativeWrittenBytes() {
        return this.cumulativeWrittenBytes.get();
    }

    public long currentReadBytes() {
        return this.currentReadBytes.get();
    }

    public long currentWrittenBytes() {
        return this.currentWrittenBytes.get();
    }

    public long getRealWriteThroughput() {
        return this.realWriteThroughput;
    }

    public AtomicLong getRealWrittenBytes() {
        return this.realWrittenBytes;
    }

    public long lastCumulativeTime() {
        return this.lastCumulativeTime;
    }

    public long lastReadBytes() {
        return this.lastReadBytes;
    }

    public long lastReadThroughput() {
        return this.lastReadThroughput;
    }

    public long lastTime() {
        return this.lastTime.get();
    }

    public long lastWriteThroughput() {
        return this.lastWriteThroughput;
    }

    public long lastWrittenBytes() {
        return this.lastWrittenBytes;
    }

    public String name() {
        return this.name;
    }

    @Deprecated
    public long readTimeToWait(long j11, long j12, long j13) {
        return readTimeToWait(j11, j12, j13, milliSecondFromNano());
    }

    synchronized void resetAccounting(long j11) {
        long andSet = j11 - this.lastTime.getAndSet(j11);
        if (andSet == 0) {
            return;
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled() && andSet > (checkInterval() << 1)) {
            internalLogger.debug("Acct schedule not ok: " + andSet + " > 2*" + checkInterval() + " from " + this.name);
        }
        this.lastReadBytes = this.currentReadBytes.getAndSet(0L);
        this.lastWrittenBytes = this.currentWrittenBytes.getAndSet(0L);
        this.lastReadThroughput = (this.lastReadBytes * 1000) / andSet;
        this.lastWriteThroughput = (this.lastWrittenBytes * 1000) / andSet;
        this.realWriteThroughput = (this.realWrittenBytes.getAndSet(0L) * 1000) / andSet;
        this.lastWritingTime = Math.max(this.lastWritingTime, this.writingTime);
        this.lastReadingTime = Math.max(this.lastReadingTime, this.readingTime);
    }

    public void resetCumulativeTime() {
        this.lastCumulativeTime = System.currentTimeMillis();
        this.cumulativeReadBytes.set(0L);
        this.cumulativeWrittenBytes.set(0L);
    }

    public synchronized void start() {
        if (this.monitorActive) {
            return;
        }
        this.lastTime.set(milliSecondFromNano());
        long j11 = this.checkInterval.get();
        if (j11 > 0 && this.executor != null) {
            this.monitorActive = true;
            TrafficMonitoringTask trafficMonitoringTask = new TrafficMonitoringTask();
            this.monitor = trafficMonitoringTask;
            this.scheduledFuture = this.executor.scheduleAtFixedRate(trafficMonitoringTask, 0L, j11, TimeUnit.MILLISECONDS);
        }
    }

    public synchronized void stop() {
        if (this.monitorActive) {
            this.monitorActive = false;
            resetAccounting(milliSecondFromNano());
            AbstractTrafficShapingHandler abstractTrafficShapingHandler = this.trafficShapingHandler;
            if (abstractTrafficShapingHandler != null) {
                abstractTrafficShapingHandler.doAccounting(this);
            }
            if (this.scheduledFuture != null) {
                this.scheduledFuture.cancel(true);
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(BR.previewCoverVisibility);
        sb2.append("Monitor ");
        sb2.append(this.name);
        sb2.append(" Current Speed Read: ");
        sb2.append(this.lastReadThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Asked Write: ");
        sb2.append(this.lastWriteThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Real Write: ");
        sb2.append(this.realWriteThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Current Read: ");
        sb2.append(this.currentReadBytes.get() >> 10);
        sb2.append(" KB, ");
        sb2.append("Current asked Write: ");
        sb2.append(this.currentWrittenBytes.get() >> 10);
        sb2.append(" KB, ");
        sb2.append("Current real Write: ");
        sb2.append(this.realWrittenBytes.get() >> 10);
        sb2.append(" KB");
        return sb2.toString();
    }

    @Deprecated
    public long writeTimeToWait(long j11, long j12, long j13) {
        return writeTimeToWait(j11, j12, j13, milliSecondFromNano());
    }

    public long readTimeToWait(long j11, long j12, long j13, long j14) {
        long j15;
        long j16;
        bytesRecvFlowControl(j11);
        if (j11 == 0 || j12 == 0) {
            return 0L;
        }
        long j17 = this.lastTime.get();
        long j18 = this.currentReadBytes.get();
        long j19 = this.readingTime;
        long j21 = this.lastReadBytes;
        long j22 = j14 - j17;
        long jMax = Math.max(this.lastReadingTime - j17, 0L);
        if (j22 > 10) {
            long j23 = (((1000 * j18) / j12) - j22) + jMax;
            if (j23 <= 10) {
                this.readingTime = Math.max(j19, j14);
                return 0L;
            }
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Time: " + j23 + ':' + j18 + ':' + j22 + ':' + jMax);
            }
            if (j23 > j13) {
                j16 = j19;
                if ((j14 + j23) - j16 > j13) {
                    j23 = j13;
                }
            } else {
                j16 = j19;
            }
            this.readingTime = Math.max(j16, j14 + j23);
            return j23;
        }
        long j24 = j18 + j21;
        long j25 = j22 + this.checkInterval.get();
        long j26 = (((1000 * j24) / j12) - j25) + jMax;
        if (j26 <= 10) {
            this.readingTime = Math.max(j19, j14);
            return 0L;
        }
        InternalLogger internalLogger2 = logger;
        if (internalLogger2.isDebugEnabled()) {
            internalLogger2.debug("Time: " + j26 + ':' + j24 + ':' + j25 + ':' + jMax);
        }
        if (j26 > j13) {
            j15 = j19;
            if ((j14 + j26) - j15 > j13) {
                j26 = j13;
            }
        } else {
            j15 = j19;
        }
        this.readingTime = Math.max(j15, j14 + j26);
        return j26;
    }

    public long writeTimeToWait(long j11, long j12, long j13, long j14) {
        bytesWriteFlowControl(j11);
        if (j11 == 0 || j12 == 0) {
            return 0L;
        }
        long j15 = this.lastTime.get();
        long j16 = this.currentWrittenBytes.get();
        long j17 = this.lastWrittenBytes;
        long j18 = this.writingTime;
        long jMax = Math.max(this.lastWritingTime - j15, 0L);
        long j19 = j14 - j15;
        if (j19 > 10) {
            long j21 = (((1000 * j16) / j12) - j19) + jMax;
            if (j21 <= 10) {
                this.writingTime = Math.max(j18, j14);
                return 0L;
            }
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Time: " + j21 + ':' + j16 + ':' + j19 + ':' + jMax);
            }
            if (j21 > j13 && (j14 + j21) - j18 > j13) {
                j21 = j13;
            }
            this.writingTime = Math.max(j18, j14 + j21);
            return j21;
        }
        long j22 = j16 + j17;
        long j23 = j19 + this.checkInterval.get();
        long j24 = (((1000 * j22) / j12) - j23) + jMax;
        if (j24 <= 10) {
            this.writingTime = Math.max(j18, j14);
            return 0L;
        }
        InternalLogger internalLogger2 = logger;
        if (internalLogger2.isDebugEnabled()) {
            internalLogger2.debug("Time: " + j24 + ':' + j22 + ':' + j23 + ':' + jMax);
        }
        if (j24 > j13 && (j14 + j24) - j18 > j13) {
            j24 = j13;
        }
        this.writingTime = Math.max(j18, j14 + j24);
        return j24;
    }

    public TrafficCounter(AbstractTrafficShapingHandler abstractTrafficShapingHandler, ScheduledExecutorService scheduledExecutorService, String str, long j11) {
        this.currentWrittenBytes = new AtomicLong();
        this.currentReadBytes = new AtomicLong();
        this.cumulativeWrittenBytes = new AtomicLong();
        this.cumulativeReadBytes = new AtomicLong();
        this.lastTime = new AtomicLong();
        this.realWrittenBytes = new AtomicLong();
        this.checkInterval = new AtomicLong(1000L);
        if (abstractTrafficShapingHandler != null) {
            this.name = (String) ObjectUtil.checkNotNull(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.trafficShapingHandler = abstractTrafficShapingHandler;
            this.executor = scheduledExecutorService;
            init(j11);
            return;
        }
        throw new IllegalArgumentException("trafficShapingHandler");
    }
}
