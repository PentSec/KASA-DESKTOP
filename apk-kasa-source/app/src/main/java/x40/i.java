package x40;

/* JADX INFO: compiled from: TimeAdjuster.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f92491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f92492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f92493c;

    public i(long syncTimestampUs) {
        g(syncTimestampUs);
    }

    private synchronized long a(long timeUs) {
        if (timeUs < 0) {
            return -1L;
        }
        long j11 = this.f92493c;
        if (j11 > -1) {
            long j12 = timeUs - j11;
            if (j12 < f(90000L)) {
                this.f92492b += j12;
            } else {
                this.f92492b = 0L;
            }
        }
        this.f92493c = timeUs;
        return timeUs;
    }

    public static long f(long pts) {
        return (pts * 1000000) / 90000;
    }

    public static long i(long us2) {
        return (us2 * 90000) / 1000000;
    }

    public synchronized long b(long pts90Khz) {
        if (pts90Khz < 0) {
            return -1L;
        }
        long j11 = this.f92493c;
        if (j11 > -1) {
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
        return this.f92493c;
    }

    public synchronized long d() {
        return this.f92492b;
    }

    public synchronized long e() {
        return this.f92493c > -1 ? this.f92491a + this.f92492b : this.f92491a;
    }

    public synchronized void g(long timestampUs) {
        this.f92491a = timestampUs;
        this.f92492b = 0L;
        this.f92493c = -1L;
    }

    public synchronized void h(long timestampUs) {
        this.f92491a = timestampUs;
        this.f92492b = 0L;
    }
}
