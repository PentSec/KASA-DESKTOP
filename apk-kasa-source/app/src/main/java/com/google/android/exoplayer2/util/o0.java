package com.google.android.exoplayer2.util;

import androidx.annotation.GuardedBy;
import androidx.core.location.LocationRequestCompat;

/* JADX INFO: compiled from: TimestampAdjuster.java */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private long f6647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    private long f6648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    private long f6649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Long> f6650d = new ThreadLocal<>();

    public o0(long firstSampleTimestampUs) {
        g(firstSampleTimestampUs);
    }

    public static long f(long pts) {
        return (pts * 1000000) / 90000;
    }

    public static long i(long us2) {
        return (us2 * 90000) / 1000000;
    }

    public static long j(long us2) {
        return i(us2) % 8589934592L;
    }

    public synchronized long a(long timeUs) {
        if (timeUs == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f6648b == -9223372036854775807L) {
            long jLongValue = this.f6647a;
            if (jLongValue == 9223372036854775806L) {
                jLongValue = ((Long) a.e(this.f6650d.get())).longValue();
            }
            this.f6648b = jLongValue - timeUs;
            notifyAll();
        }
        this.f6649c = timeUs;
        return timeUs + this.f6648b;
    }

    public synchronized long b(long pts90Khz) {
        if (pts90Khz == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = this.f6649c;
        if (j11 != -9223372036854775807L) {
            long jI = i(j11);
            long j12 = (4294967296L + jI) / 8589934592L;
            long j13 = ((j12 - 1) * 8589934592L) + pts90Khz;
            pts90Khz += j12 * 8589934592L;
            if (Math.abs(j13 - jI) < Math.abs(pts90Khz - jI)) {
                pts90Khz = j13;
            }
        }
        return a(f(pts90Khz));
    }

    public synchronized long c() {
        long j11;
        j11 = this.f6647a;
        if (j11 == LocationRequestCompat.PASSIVE_INTERVAL || j11 == 9223372036854775806L) {
            j11 = -9223372036854775807L;
        }
        return j11;
    }

    public synchronized long d() {
        long j11;
        j11 = this.f6649c;
        return j11 != -9223372036854775807L ? j11 + this.f6648b : c();
    }

    public synchronized long e() {
        return this.f6648b;
    }

    public synchronized void g(long firstSampleTimestampUs) {
        this.f6647a = firstSampleTimestampUs;
        this.f6648b = firstSampleTimestampUs == LocationRequestCompat.PASSIVE_INTERVAL ? 0L : -9223372036854775807L;
        this.f6649c = -9223372036854775807L;
    }

    public synchronized void h(boolean canInitialize, long nextSampleTimestampUs) throws InterruptedException {
        a.g(this.f6647a == 9223372036854775806L);
        if (this.f6648b != -9223372036854775807L) {
            return;
        }
        if (canInitialize) {
            this.f6650d.set(Long.valueOf(nextSampleTimestampUs));
        } else {
            while (this.f6648b == -9223372036854775807L) {
                wait();
            }
        }
    }
}
