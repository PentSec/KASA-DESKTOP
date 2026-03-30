package t1;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89497a;

    a(long j11) {
        this.f89497a = j11;
    }

    @Override // t1.b
    public long c() {
        return this.f89497a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f89497a == ((b) obj).c();
    }

    public int hashCode() {
        long j11 = this.f89497a;
        return ((int) (j11 ^ (j11 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f89497a + "}";
    }
}
