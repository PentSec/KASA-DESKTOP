package y1;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f92985c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f92986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f92987b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f92988a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f92989b = 0;

        a() {
        }

        public e a() {
            return new e(this.f92988a, this.f92989b);
        }

        public a b(long j11) {
            this.f92989b = j11;
            return this;
        }

        public a c(long j11) {
            this.f92988a = j11;
            return this;
        }
    }

    e(long j11, long j12) {
        this.f92986a = j11;
        this.f92987b = j12;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long a() {
        return this.f92987b;
    }

    @Protobuf(tag = 1)
    public long b() {
        return this.f92986a;
    }
}
