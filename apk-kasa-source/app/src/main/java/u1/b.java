package u1;

import androidx.annotation.Nullable;
import java.util.Map;
import u1.i;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f90336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f90337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f90338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f90339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f90340f;

    /* JADX INFO: renamed from: u1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class C0745b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f90341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f90342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f90343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f90344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f90345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f90346f;

        C0745b() {
        }

        @Override // u1.i.a
        public i d() {
            String str = "";
            if (this.f90341a == null) {
                str = " transportName";
            }
            if (this.f90343c == null) {
                str = str + " encodedPayload";
            }
            if (this.f90344d == null) {
                str = str + " eventMillis";
            }
            if (this.f90345e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f90346f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f90341a, this.f90342b, this.f90343c, this.f90344d.longValue(), this.f90345e.longValue(), this.f90346f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u1.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f90346f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // u1.i.a
        protected i.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f90346f = map;
            return this;
        }

        @Override // u1.i.a
        public i.a g(Integer num) {
            this.f90342b = num;
            return this;
        }

        @Override // u1.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f90343c = hVar;
            return this;
        }

        @Override // u1.i.a
        public i.a i(long j11) {
            this.f90344d = Long.valueOf(j11);
            return this;
        }

        @Override // u1.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f90341a = str;
            return this;
        }

        @Override // u1.i.a
        public i.a k(long j11) {
            this.f90345e = Long.valueOf(j11);
            return this;
        }
    }

    @Override // u1.i
    protected Map<String, String> c() {
        return this.f90340f;
    }

    @Override // u1.i
    @Nullable
    public Integer d() {
        return this.f90336b;
    }

    @Override // u1.i
    public h e() {
        return this.f90337c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f90335a.equals(iVar.j()) && ((num = this.f90336b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f90337c.equals(iVar.e()) && this.f90338d == iVar.f() && this.f90339e == iVar.k() && this.f90340f.equals(iVar.c());
    }

    @Override // u1.i
    public long f() {
        return this.f90338d;
    }

    public int hashCode() {
        int iHashCode = (this.f90335a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f90336b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f90337c.hashCode()) * 1000003;
        long j11 = this.f90338d;
        int i11 = (iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f90339e;
        return ((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f90340f.hashCode();
    }

    @Override // u1.i
    public String j() {
        return this.f90335a;
    }

    @Override // u1.i
    public long k() {
        return this.f90339e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f90335a + ", code=" + this.f90336b + ", encodedPayload=" + this.f90337c + ", eventMillis=" + this.f90338d + ", uptimeMillis=" + this.f90339e + ", autoMetadata=" + this.f90340f + "}";
    }

    private b(String str, @Nullable Integer num, h hVar, long j11, long j12, Map<String, String> map) {
        this.f90335a = str;
        this.f90336b = num;
        this.f90337c = hVar;
        this.f90338d = j11;
        this.f90339e = j12;
        this.f90340f = map;
    }
}
