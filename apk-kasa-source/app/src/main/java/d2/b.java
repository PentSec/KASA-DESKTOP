package d2;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f74218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u1.o f74219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u1.i f74220c;

    b(long j11, u1.o oVar, u1.i iVar) {
        this.f74218a = j11;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f74219b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f74220c = iVar;
    }

    @Override // d2.k
    public u1.i b() {
        return this.f74220c;
    }

    @Override // d2.k
    public long c() {
        return this.f74218a;
    }

    @Override // d2.k
    public u1.o d() {
        return this.f74219b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f74218a == kVar.c() && this.f74219b.equals(kVar.d()) && this.f74220c.equals(kVar.b());
    }

    public int hashCode() {
        long j11 = this.f74218a;
        return ((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f74219b.hashCode()) * 1000003) ^ this.f74220c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f74218a + ", transportContext=" + this.f74219b + ", event=" + this.f74220c + "}";
    }
}
