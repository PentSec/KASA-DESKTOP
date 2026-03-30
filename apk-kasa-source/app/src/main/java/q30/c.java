package q30;

/* JADX INFO: compiled from: SnowflakeIdWorker.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f86986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f86988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f86989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f86990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f86991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f86992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f86993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f86994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f86995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f86996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f86997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f86998n;

    /* JADX INFO: compiled from: SnowflakeIdWorker.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f86999a = new c(1, 1);

        public static long a() {
            return f86999a.a();
        }
    }

    public synchronized long a() {
        long jC;
        jC = c();
        long j11 = this.f86998n;
        if (j11 == jC) {
            long j12 = (this.f86997m + 1) & 4095;
            this.f86997m = j12;
            if (j12 == 0) {
                jC = b(j11);
            }
        } else {
            this.f86997m = 0L;
        }
        this.f86998n = jC;
        return ((jC - 1420041600000L) << 22) | (this.f86996l << 17) | (this.f86995k << 12) | this.f86997m;
    }

    protected long b(long j11) {
        long jC = c();
        while (jC <= j11) {
            jC = c();
        }
        return jC;
    }

    protected long c() {
        return System.currentTimeMillis();
    }

    private c(long j11, long j12) {
        this.f86985a = 1420041600000L;
        this.f86986b = 5L;
        this.f86987c = 5L;
        this.f86988d = 31L;
        this.f86989e = 31L;
        this.f86990f = 12L;
        this.f86991g = 12L;
        this.f86992h = 17L;
        this.f86993i = 22L;
        this.f86994j = 4095L;
        this.f86997m = 0L;
        this.f86998n = -1L;
        if (j11 > 31 || j11 < 0) {
            throw new IllegalArgumentException(String.format("worker Id can't be greater than %d or less than 0", 31L));
        }
        if (j12 > 31 || j12 < 0) {
            throw new IllegalArgumentException(String.format("datacenter Id can't be greater than %d or less than 0", 31L));
        }
        this.f86995k = j11;
        this.f86996l = j12;
    }
}
