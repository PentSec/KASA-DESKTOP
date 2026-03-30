package ka0;

import ma0.j;

/* JADX INFO: compiled from: ReceiverLossListEntry.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements Comparable<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f80719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f80720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f80721c = 2;

    public f(long sequenceNumber) {
        if (sequenceNumber > 0) {
            this.f80719a = sequenceNumber;
            this.f80720b = j.a();
        } else {
            throw new IllegalArgumentException("Got sequence number " + sequenceNumber);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f o11) {
        return (int) (this.f80719a - o11.f80719a);
    }

    public void b() {
        this.f80721c++;
        this.f80720b = j.a();
    }

    public long c() {
        return this.f80721c;
    }

    public long d() {
        return this.f80720b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f80719a == ((f) obj).f80719a;
    }

    public long f() {
        return this.f80719a;
    }

    public int hashCode() {
        long j11 = this.f80721c;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) + 31) * 31;
        long j12 = this.f80719a;
        return i11 + ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return this.f80719a + "[k=" + this.f80721c + ",time=" + this.f80720b + "]";
    }
}
