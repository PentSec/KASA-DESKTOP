package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.x0;
import com.google.common.primitives.Longs;

/* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f4723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f4729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f4732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f4736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f4737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f4738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f4739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f4740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f4741s;

    /* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f4742a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4743b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4744c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f4745d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4746e = i.d(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f4747f = i.d(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f4748g = 0.999f;

        public l a() {
            return new l(this.f4742a, this.f4743b, this.f4744c, this.f4745d, this.f4746e, this.f4747f, this.f4748g);
        }
    }

    private void f(long liveOffsetUs) {
        long j11 = this.f4740r + (this.f4741s * 3);
        if (this.f4735m > j11) {
            float fD = i.d(this.f4725c);
            this.f4735m = Longs.h(j11, this.f4732j, this.f4735m - (((long) ((this.f4738p - 1.0f) * fD)) + ((long) ((this.f4736n - 1.0f) * fD))));
            return;
        }
        long jR = com.google.android.exoplayer2.util.s0.r(liveOffsetUs - ((long) (Math.max(0.0f, this.f4738p - 1.0f) / this.f4726d)), this.f4735m, j11);
        this.f4735m = jR;
        long j12 = this.f4734l;
        if (j12 == -9223372036854775807L || jR <= j12) {
            return;
        }
        this.f4735m = j12;
    }

    private void g() {
        long j11 = this.f4730h;
        if (j11 != -9223372036854775807L) {
            long j12 = this.f4731i;
            if (j12 != -9223372036854775807L) {
                j11 = j12;
            }
            long j13 = this.f4733k;
            if (j13 != -9223372036854775807L && j11 < j13) {
                j11 = j13;
            }
            long j14 = this.f4734l;
            if (j14 != -9223372036854775807L && j11 > j14) {
                j11 = j14;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        if (this.f4732j == j11) {
            return;
        }
        this.f4732j = j11;
        this.f4735m = j11;
        this.f4740r = -9223372036854775807L;
        this.f4741s = -9223372036854775807L;
        this.f4739q = -9223372036854775807L;
    }

    private static long h(long smoothedValue, long newValue, float smoothingFactor) {
        return (long) ((smoothedValue * smoothingFactor) + ((1.0f - smoothingFactor) * newValue));
    }

    private void i(long liveOffsetUs, long bufferedDurationUs) {
        long j11 = liveOffsetUs - bufferedDurationUs;
        long j12 = this.f4740r;
        if (j12 == -9223372036854775807L) {
            this.f4740r = j11;
            this.f4741s = 0L;
        } else {
            long jMax = Math.max(j11, h(j12, j11, this.f4729g));
            this.f4740r = jMax;
            this.f4741s = h(this.f4741s, Math.abs(j11 - jMax), this.f4729g);
        }
    }

    @Override // com.google.android.exoplayer2.v0
    public void a(x0.f liveConfiguration) {
        this.f4730h = i.d(liveConfiguration.f6901a);
        this.f4733k = i.d(liveConfiguration.f6902b);
        this.f4734l = i.d(liveConfiguration.f6903c);
        float f11 = liveConfiguration.f6904d;
        if (f11 == -3.4028235E38f) {
            f11 = this.f4723a;
        }
        this.f4737o = f11;
        float f12 = liveConfiguration.f6905e;
        if (f12 == -3.4028235E38f) {
            f12 = this.f4724b;
        }
        this.f4736n = f12;
        g();
    }

    @Override // com.google.android.exoplayer2.v0
    public float b(long liveOffsetUs, long bufferedDurationUs) {
        if (this.f4730h == -9223372036854775807L) {
            return 1.0f;
        }
        i(liveOffsetUs, bufferedDurationUs);
        if (this.f4739q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f4739q < this.f4725c) {
            return this.f4738p;
        }
        this.f4739q = SystemClock.elapsedRealtime();
        f(liveOffsetUs);
        long j11 = liveOffsetUs - this.f4735m;
        if (Math.abs(j11) < this.f4727e) {
            this.f4738p = 1.0f;
        } else {
            this.f4738p = com.google.android.exoplayer2.util.s0.p((this.f4726d * j11) + 1.0f, this.f4737o, this.f4736n);
        }
        return this.f4738p;
    }

    @Override // com.google.android.exoplayer2.v0
    public long c() {
        return this.f4735m;
    }

    @Override // com.google.android.exoplayer2.v0
    public void d() {
        long j11 = this.f4735m;
        if (j11 == -9223372036854775807L) {
            return;
        }
        long j12 = j11 + this.f4728f;
        this.f4735m = j12;
        long j13 = this.f4734l;
        if (j13 != -9223372036854775807L && j12 > j13) {
            this.f4735m = j13;
        }
        this.f4739q = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.v0
    public void e(long liveOffsetUs) {
        this.f4731i = liveOffsetUs;
        g();
    }

    private l(float fallbackMinPlaybackSpeed, float fallbackMaxPlaybackSpeed, long minUpdateIntervalMs, float proportionalControlFactor, long maxLiveOffsetErrorUsForUnitSpeed, long targetLiveOffsetRebufferDeltaUs, float minPossibleLiveOffsetSmoothingFactor) {
        this.f4723a = fallbackMinPlaybackSpeed;
        this.f4724b = fallbackMaxPlaybackSpeed;
        this.f4725c = minUpdateIntervalMs;
        this.f4726d = proportionalControlFactor;
        this.f4727e = maxLiveOffsetErrorUsForUnitSpeed;
        this.f4728f = targetLiveOffsetRebufferDeltaUs;
        this.f4729g = minPossibleLiveOffsetSmoothingFactor;
        this.f4730h = -9223372036854775807L;
        this.f4731i = -9223372036854775807L;
        this.f4733k = -9223372036854775807L;
        this.f4734l = -9223372036854775807L;
        this.f4737o = fallbackMinPlaybackSpeed;
        this.f4736n = fallbackMaxPlaybackSpeed;
        this.f4738p = 1.0f;
        this.f4739q = -9223372036854775807L;
        this.f4732j = -9223372036854775807L;
        this.f4735m = -9223372036854775807L;
        this.f4740r = -9223372036854775807L;
        this.f4741s = -9223372036854775807L;
    }
}
