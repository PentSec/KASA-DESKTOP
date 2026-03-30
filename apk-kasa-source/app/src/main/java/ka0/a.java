package ka0;

import ma0.j;

/* JADX INFO: compiled from: AckHistoryEntry.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f80715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f80716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f80717c;

    public a(long ackSequenceNumber, long ackNumber, long sentTime) {
        this.f80715a = ackSequenceNumber;
        this.f80716b = ackNumber;
        this.f80717c = sentTime;
    }

    public long a() {
        return this.f80716b;
    }

    public long b() {
        return j.a() - this.f80717c;
    }

    public long c() {
        return this.f80717c;
    }
}
