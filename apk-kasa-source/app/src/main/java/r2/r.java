package r2;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f87599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f87600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f87601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f87602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f87603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f87604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f87605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f87606h;

    public r(o track, long[] offsets, int[] sizes, int maximumSize, long[] timestampsUs, int[] flags, long durationUs) {
        com.google.android.exoplayer2.util.a.a(sizes.length == timestampsUs.length);
        com.google.android.exoplayer2.util.a.a(offsets.length == timestampsUs.length);
        com.google.android.exoplayer2.util.a.a(flags.length == timestampsUs.length);
        this.f87599a = track;
        this.f87601c = offsets;
        this.f87602d = sizes;
        this.f87603e = maximumSize;
        this.f87604f = timestampsUs;
        this.f87605g = flags;
        this.f87606h = durationUs;
        this.f87600b = offsets.length;
        if (flags.length > 0) {
            int length = flags.length - 1;
            flags[length] = flags[length] | 536870912;
        }
    }

    public int a(long timeUs) {
        for (int i11 = s0.i(this.f87604f, timeUs, true, false); i11 >= 0; i11--) {
            if ((this.f87605g[i11] & 1) != 0) {
                return i11;
            }
        }
        return -1;
    }

    public int b(long timeUs) {
        for (int iE = s0.e(this.f87604f, timeUs, true, false); iE < this.f87604f.length; iE++) {
            if ((this.f87605g[iE] & 1) != 0) {
                return iE;
            }
        }
        return -1;
    }
}
