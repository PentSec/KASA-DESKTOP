package k2;

import com.google.android.exoplayer2.util.s0;
import k2.w;

/* JADX INFO: compiled from: IndexSeekMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f80549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f80550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f80551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f80552d;

    public u(long[] positions, long[] timesUs, long durationUs) {
        com.google.android.exoplayer2.util.a.a(positions.length == timesUs.length);
        int length = timesUs.length;
        boolean z11 = length > 0;
        this.f80552d = z11;
        if (!z11 || timesUs[0] <= 0) {
            this.f80549a = positions;
            this.f80550b = timesUs;
        } else {
            int i11 = length + 1;
            long[] jArr = new long[i11];
            this.f80549a = jArr;
            long[] jArr2 = new long[i11];
            this.f80550b = jArr2;
            System.arraycopy(positions, 0, jArr, 1, length);
            System.arraycopy(timesUs, 0, jArr2, 1, length);
        }
        this.f80551c = durationUs;
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        if (!this.f80552d) {
            return new w.a(x.f80558c);
        }
        int i11 = s0.i(this.f80550b, timeUs, true, true);
        x xVar = new x(this.f80550b[i11], this.f80549a[i11]);
        if (xVar.f80559a == timeUs || i11 == this.f80550b.length - 1) {
            return new w.a(xVar);
        }
        int i12 = i11 + 1;
        return new w.a(xVar, new x(this.f80550b[i12], this.f80549a[i12]));
    }

    @Override // k2.w
    public boolean e() {
        return this.f80552d;
    }

    @Override // k2.w
    public long i() {
        return this.f80551c;
    }
}
