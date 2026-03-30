package d3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.x0;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f74361p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final x0 f74362q = new x0.c().h("SinglePeriodTimeline").m(Uri.EMPTY).a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f74363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f74364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f74365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f74366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f74367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f74368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f74369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f74370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f74371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f74372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private final Object f74373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private final x0 f74374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final x0.f f74375o;

    public t(long durationUs, boolean isSeekable, boolean isDynamic, boolean useLiveConfiguration, @Nullable Object manifest, x0 mediaItem) {
        this(durationUs, durationUs, 0L, 0L, isSeekable, isDynamic, useLiveConfiguration, manifest, mediaItem);
    }

    @Override // com.google.android.exoplayer2.u1
    public int b(Object uid) {
        return f74361p.equals(uid) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.u1
    public u1.b g(int periodIndex, u1.b period, boolean setIds) {
        com.google.android.exoplayer2.util.a.c(periodIndex, 0, 1);
        return period.r(null, setIds ? f74361p : null, 0, this.f74366f, -this.f74368h);
    }

    @Override // com.google.android.exoplayer2.u1
    public int i() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.u1
    public Object m(int periodIndex) {
        com.google.android.exoplayer2.util.a.c(periodIndex, 0, 1);
        return f74361p;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.u1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.u1.c o(int r25, com.google.android.exoplayer2.u1.c r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            com.google.android.exoplayer2.util.a.c(r3, r1, r2)
            long r1 = r0.f74369i
            boolean r14 = r0.f74371k
            if (r14 == 0) goto L2e
            boolean r3 = r0.f74372l
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f74367g
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r5
            goto L30
        L27:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = com.google.android.exoplayer2.u1.c.f5983r
            com.google.android.exoplayer2.x0 r5 = r0.f74374n
            java.lang.Object r6 = r0.f74373m
            long r7 = r0.f74363c
            long r9 = r0.f74364d
            long r11 = r0.f74365e
            boolean r13 = r0.f74370j
            com.google.android.exoplayer2.x0$f r15 = r0.f74375o
            long r1 = r0.f74367g
            r18 = r1
            r20 = 0
            r21 = 0
            long r1 = r0.f74368h
            r22 = r1
            r3 = r26
            com.google.android.exoplayer2.u1$c r1 = r3.g(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.t.o(int, com.google.android.exoplayer2.u1$c, long):com.google.android.exoplayer2.u1$c");
    }

    @Override // com.google.android.exoplayer2.u1
    public int p() {
        return 1;
    }

    public t(long periodDurationUs, long windowDurationUs, long windowPositionInPeriodUs, long windowDefaultStartPositionUs, boolean isSeekable, boolean isDynamic, boolean useLiveConfiguration, @Nullable Object manifest, x0 mediaItem) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, periodDurationUs, windowDurationUs, windowPositionInPeriodUs, windowDefaultStartPositionUs, isSeekable, isDynamic, false, manifest, mediaItem, useLiveConfiguration ? mediaItem.f6854c : null);
    }

    public t(long presentationStartTimeMs, long windowStartTimeMs, long elapsedRealtimeEpochOffsetMs, long periodDurationUs, long windowDurationUs, long windowPositionInPeriodUs, long windowDefaultStartPositionUs, boolean isSeekable, boolean isDynamic, boolean suppressPositionProjection, @Nullable Object manifest, x0 mediaItem, @Nullable x0.f liveConfiguration) {
        this.f74363c = presentationStartTimeMs;
        this.f74364d = windowStartTimeMs;
        this.f74365e = elapsedRealtimeEpochOffsetMs;
        this.f74366f = periodDurationUs;
        this.f74367g = windowDurationUs;
        this.f74368h = windowPositionInPeriodUs;
        this.f74369i = windowDefaultStartPositionUs;
        this.f74370j = isSeekable;
        this.f74371k = isDynamic;
        this.f74372l = suppressPositionProjection;
        this.f74373m = manifest;
        this.f74374n = (x0) com.google.android.exoplayer2.util.a.e(mediaItem);
        this.f74375o = liveConfiguration;
    }
}
