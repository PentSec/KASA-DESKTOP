package d3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MediaPeriodId.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f74330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f74333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74334e;

    public j(Object periodUid) {
        this(periodUid, -1L);
    }

    public j a(Object newPeriodUid) {
        return this.f74330a.equals(newPeriodUid) ? this : new j(newPeriodUid, this.f74331b, this.f74332c, this.f74333d, this.f74334e);
    }

    public boolean b() {
        return this.f74331b != -1;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f74330a.equals(jVar.f74330a) && this.f74331b == jVar.f74331b && this.f74332c == jVar.f74332c && this.f74333d == jVar.f74333d && this.f74334e == jVar.f74334e;
    }

    public int hashCode() {
        return ((((((((527 + this.f74330a.hashCode()) * 31) + this.f74331b) * 31) + this.f74332c) * 31) + ((int) this.f74333d)) * 31) + this.f74334e;
    }

    public j(Object periodUid, long windowSequenceNumber) {
        this(periodUid, -1, -1, windowSequenceNumber, -1);
    }

    public j(Object periodUid, long windowSequenceNumber, int nextAdGroupIndex) {
        this(periodUid, -1, -1, windowSequenceNumber, nextAdGroupIndex);
    }

    public j(Object periodUid, int adGroupIndex, int adIndexInAdGroup, long windowSequenceNumber) {
        this(periodUid, adGroupIndex, adIndexInAdGroup, windowSequenceNumber, -1);
    }

    protected j(j mediaPeriodId) {
        this.f74330a = mediaPeriodId.f74330a;
        this.f74331b = mediaPeriodId.f74331b;
        this.f74332c = mediaPeriodId.f74332c;
        this.f74333d = mediaPeriodId.f74333d;
        this.f74334e = mediaPeriodId.f74334e;
    }

    private j(Object periodUid, int adGroupIndex, int adIndexInAdGroup, long windowSequenceNumber, int nextAdGroupIndex) {
        this.f74330a = periodUid;
        this.f74331b = adGroupIndex;
        this.f74332c = adIndexInAdGroup;
        this.f74333d = windowSequenceNumber;
        this.f74334e = nextAdGroupIndex;
    }
}
