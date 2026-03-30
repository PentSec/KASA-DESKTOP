package d2;

import d2.e;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f74208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f74211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f74212f;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f74213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f74214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f74215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f74216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f74217e;

        b() {
        }

        @Override // d2.e.a
        e a() {
            String str = "";
            if (this.f74213a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f74214b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f74215c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f74216d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f74217e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f74213a.longValue(), this.f74214b.intValue(), this.f74215c.intValue(), this.f74216d.longValue(), this.f74217e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d2.e.a
        e.a b(int i11) {
            this.f74215c = Integer.valueOf(i11);
            return this;
        }

        @Override // d2.e.a
        e.a c(long j11) {
            this.f74216d = Long.valueOf(j11);
            return this;
        }

        @Override // d2.e.a
        e.a d(int i11) {
            this.f74214b = Integer.valueOf(i11);
            return this;
        }

        @Override // d2.e.a
        e.a e(int i11) {
            this.f74217e = Integer.valueOf(i11);
            return this;
        }

        @Override // d2.e.a
        e.a f(long j11) {
            this.f74213a = Long.valueOf(j11);
            return this;
        }
    }

    @Override // d2.e
    int b() {
        return this.f74210d;
    }

    @Override // d2.e
    long c() {
        return this.f74211e;
    }

    @Override // d2.e
    int d() {
        return this.f74209c;
    }

    @Override // d2.e
    int e() {
        return this.f74212f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f74208b == eVar.f() && this.f74209c == eVar.d() && this.f74210d == eVar.b() && this.f74211e == eVar.c() && this.f74212f == eVar.e();
    }

    @Override // d2.e
    long f() {
        return this.f74208b;
    }

    public int hashCode() {
        long j11 = this.f74208b;
        int i11 = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f74209c) * 1000003) ^ this.f74210d) * 1000003;
        long j12 = this.f74211e;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f74212f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f74208b + ", loadBatchSize=" + this.f74209c + ", criticalSectionEnterTimeoutMs=" + this.f74210d + ", eventCleanUpAge=" + this.f74211e + ", maxBlobByteSizePerRow=" + this.f74212f + "}";
    }

    private a(long j11, int i11, int i12, long j12, int i13) {
        this.f74208b = j11;
        this.f74209c = i11;
        this.f74210d = i12;
        this.f74211e = j12;
        this.f74212f = i13;
    }
}
