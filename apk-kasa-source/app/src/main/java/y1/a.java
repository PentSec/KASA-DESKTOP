package y1;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u1.l;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f92963e = new C0803a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f92964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f92965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f92966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f92967d;

    /* JADX INFO: renamed from: y1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0803a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f92968a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f92969b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f92970c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f92971d = "";

        C0803a() {
        }

        public C0803a a(c cVar) {
            this.f92969b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.f92968a, Collections.unmodifiableList(this.f92969b), this.f92970c, this.f92971d);
        }

        public C0803a c(String str) {
            this.f92971d = str;
            return this;
        }

        public C0803a d(b bVar) {
            this.f92970c = bVar;
            return this;
        }

        public C0803a e(e eVar) {
            this.f92968a = eVar;
            return this;
        }
    }

    a(e eVar, List<c> list, b bVar, String str) {
        this.f92964a = eVar;
        this.f92965b = list;
        this.f92966c = bVar;
        this.f92967d = str;
    }

    public static C0803a e() {
        return new C0803a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.f92967d;
    }

    @Protobuf(tag = 3)
    @Encodable.Field(name = "globalMetrics")
    public b b() {
        return this.f92966c;
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logSourceMetrics")
    public List<c> c() {
        return this.f92965b;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "window")
    public e d() {
        return this.f92964a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
