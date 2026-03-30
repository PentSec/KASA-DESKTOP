package y1;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f92972b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f92973a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f92974a = null;

        a() {
        }

        public b a() {
            return new b(this.f92974a);
        }

        public a b(d dVar) {
            this.f92974a = dVar;
            return this;
        }
    }

    b(d dVar) {
        this.f92973a = dVar;
    }

    public static a b() {
        return new a();
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "storageMetrics")
    public d a() {
        return this.f92973a;
    }
}
