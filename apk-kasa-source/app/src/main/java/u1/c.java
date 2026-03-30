package u1;

import u1.n;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f90347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s1.c<?> f90349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s1.d<?, byte[]> f90350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s1.b f90351e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f90352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f90353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private s1.c<?> f90354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private s1.d<?, byte[]> f90355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s1.b f90356e;

        b() {
        }

        @Override // u1.n.a
        public n a() {
            String str = "";
            if (this.f90352a == null) {
                str = " transportContext";
            }
            if (this.f90353b == null) {
                str = str + " transportName";
            }
            if (this.f90354c == null) {
                str = str + " event";
            }
            if (this.f90355d == null) {
                str = str + " transformer";
            }
            if (this.f90356e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f90352a, this.f90353b, this.f90354c, this.f90355d, this.f90356e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u1.n.a
        n.a b(s1.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f90356e = bVar;
            return this;
        }

        @Override // u1.n.a
        n.a c(s1.c<?> cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f90354c = cVar;
            return this;
        }

        @Override // u1.n.a
        n.a d(s1.d<?, byte[]> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f90355d = dVar;
            return this;
        }

        @Override // u1.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f90352a = oVar;
            return this;
        }

        @Override // u1.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f90353b = str;
            return this;
        }
    }

    @Override // u1.n
    public s1.b b() {
        return this.f90351e;
    }

    @Override // u1.n
    s1.c<?> c() {
        return this.f90349c;
    }

    @Override // u1.n
    s1.d<?, byte[]> e() {
        return this.f90350d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f90347a.equals(nVar.f()) && this.f90348b.equals(nVar.g()) && this.f90349c.equals(nVar.c()) && this.f90350d.equals(nVar.e()) && this.f90351e.equals(nVar.b());
    }

    @Override // u1.n
    public o f() {
        return this.f90347a;
    }

    @Override // u1.n
    public String g() {
        return this.f90348b;
    }

    public int hashCode() {
        return ((((((((this.f90347a.hashCode() ^ 1000003) * 1000003) ^ this.f90348b.hashCode()) * 1000003) ^ this.f90349c.hashCode()) * 1000003) ^ this.f90350d.hashCode()) * 1000003) ^ this.f90351e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f90347a + ", transportName=" + this.f90348b + ", event=" + this.f90349c + ", transformer=" + this.f90350d + ", encoding=" + this.f90351e + "}";
    }

    private c(o oVar, String str, s1.c<?> cVar, s1.d<?, byte[]> dVar, s1.b bVar) {
        this.f90347a = oVar;
        this.f90348b = str;
        this.f90349c = cVar;
        this.f90350d = dVar;
        this.f90351e = bVar;
    }
}
