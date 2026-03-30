package y1;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f92980c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f92981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f92982b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f92983a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f92984b = 0;

        a() {
        }

        public d a() {
            return new d(this.f92983a, this.f92984b);
        }

        public a b(long j11) {
            this.f92983a = j11;
            return this;
        }

        public a c(long j11) {
            this.f92984b = j11;
            return this;
        }
    }

    d(long j11, long j12) {
        this.f92981a = j11;
        this.f92982b = j12;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.f92981a;
    }

    @Protobuf(tag = 2)
    public long b() {
        return this.f92982b;
    }
}
