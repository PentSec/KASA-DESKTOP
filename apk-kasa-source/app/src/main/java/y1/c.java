package y1;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f92975c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<LogEventDropped> f92977b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f92978a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<LogEventDropped> f92979b = new ArrayList();

        a() {
        }

        public c a() {
            return new c(this.f92978a, Collections.unmodifiableList(this.f92979b));
        }

        public a b(List<LogEventDropped> list) {
            this.f92979b = list;
            return this;
        }

        public a c(String str) {
            this.f92978a = str;
            return this;
        }
    }

    c(String str, List<LogEventDropped> list) {
        this.f92976a = str;
        this.f92977b = list;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logEventDropped")
    public List<LogEventDropped> a() {
        return this.f92977b;
    }

    @Protobuf(tag = 1)
    public String b() {
        return this.f92976a;
    }
}
