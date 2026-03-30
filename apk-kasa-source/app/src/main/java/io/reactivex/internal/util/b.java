package io.reactivex.internal.util;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: BackpressureHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static long a(AtomicLong atomicLong, long j11) {
        long j12;
        do {
            j12 = atomicLong.get();
            if (j12 == LocationRequestCompat.PASSIVE_INTERVAL) {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
        } while (!atomicLong.compareAndSet(j12, b(j12, j11)));
        return j12;
    }

    public static long b(long j11, long j12) {
        long j13 = j11 + j12;
        return j13 < 0 ? LocationRequestCompat.PASSIVE_INTERVAL : j13;
    }

    public static long c(AtomicLong atomicLong, long j11) {
        long j12;
        long j13;
        do {
            j12 = atomicLong.get();
            if (j12 == LocationRequestCompat.PASSIVE_INTERVAL) {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
            j13 = j12 - j11;
            if (j13 < 0) {
                if0.a.r(new IllegalStateException("More produced than requested: " + j13));
                j13 = 0L;
            }
        } while (!atomicLong.compareAndSet(j12, j13));
        return j13;
    }
}
