package k2;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f80558c = new x(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f80559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f80560b;

    public x(long timeUs, long position) {
        this.f80559a = timeUs;
        this.f80560b = position;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        return this.f80559a == xVar.f80559a && this.f80560b == xVar.f80560b;
    }

    public int hashCode() {
        return (((int) this.f80559a) * 31) + ((int) this.f80560b);
    }

    public String toString() {
        long j11 = this.f80559a;
        long j12 = this.f80560b;
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(j11);
        sb2.append(", position=");
        sb2.append(j12);
        sb2.append("]");
        return sb2.toString();
    }
}
