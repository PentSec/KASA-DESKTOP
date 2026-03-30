package u3;

import java.util.Arrays;

/* JADX INFO: compiled from: FixedFrameRateEstimator.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f90496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f90497d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f90499f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f90494a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f90495b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f90498e = -9223372036854775807L;

    /* JADX INFO: compiled from: FixedFrameRateEstimator.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f90500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f90501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f90502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f90503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f90504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f90505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f90506g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f90507h;

        private static int c(long frameCount) {
            return (int) (frameCount % 15);
        }

        public long a() {
            long j11 = this.f90504e;
            if (j11 == 0) {
                return 0L;
            }
            return this.f90505f / j11;
        }

        public long b() {
            return this.f90505f;
        }

        public boolean d() {
            long j11 = this.f90503d;
            if (j11 == 0) {
                return false;
            }
            return this.f90506g[c(j11 - 1)];
        }

        public boolean e() {
            return this.f90503d > 15 && this.f90507h == 0;
        }

        public void f(long framePresentationTimeNs) {
            long j11 = this.f90503d;
            if (j11 == 0) {
                this.f90500a = framePresentationTimeNs;
            } else if (j11 == 1) {
                long j12 = framePresentationTimeNs - this.f90500a;
                this.f90501b = j12;
                this.f90505f = j12;
                this.f90504e = 1L;
            } else {
                long j13 = framePresentationTimeNs - this.f90502c;
                int iC = c(j11);
                if (Math.abs(j13 - this.f90501b) <= 1000000) {
                    this.f90504e++;
                    this.f90505f += j13;
                    boolean[] zArr = this.f90506g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f90507h--;
                    }
                } else {
                    boolean[] zArr2 = this.f90506g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f90507h++;
                    }
                }
            }
            this.f90503d++;
            this.f90502c = framePresentationTimeNs;
        }

        public void g() {
            this.f90503d = 0L;
            this.f90504e = 0L;
            this.f90505f = 0L;
            this.f90507h = 0;
            Arrays.fill(this.f90506g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f90494a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f90494a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f90499f;
    }

    public long d() {
        if (e()) {
            return this.f90494a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f90494a.e();
    }

    public void f(long framePresentationTimeNs) {
        this.f90494a.f(framePresentationTimeNs);
        if (this.f90494a.e() && !this.f90497d) {
            this.f90496c = false;
        } else if (this.f90498e != -9223372036854775807L) {
            if (!this.f90496c || this.f90495b.d()) {
                this.f90495b.g();
                this.f90495b.f(this.f90498e);
            }
            this.f90496c = true;
            this.f90495b.f(framePresentationTimeNs);
        }
        if (this.f90496c && this.f90495b.e()) {
            a aVar = this.f90494a;
            this.f90494a = this.f90495b;
            this.f90495b = aVar;
            this.f90496c = false;
            this.f90497d = false;
        }
        this.f90498e = framePresentationTimeNs;
        this.f90499f = this.f90494a.e() ? 0 : this.f90499f + 1;
    }

    public void g() {
        this.f90494a.g();
        this.f90495b.g();
        this.f90496c = false;
        this.f90498e = -9223372036854775807L;
        this.f90499f = 0;
    }
}
