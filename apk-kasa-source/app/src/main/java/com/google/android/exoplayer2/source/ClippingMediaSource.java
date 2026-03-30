package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.x0;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ClippingMediaSource extends c<Void> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f5235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f5237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f5238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f5239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f5240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<b> f5241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u1.c f5242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private a f5243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private IllegalClippingException f5244s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f5245t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f5246u;

    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        /* JADX WARN: Illegal instructions before constructor call */
        public IllegalClippingException(int reason) {
            String strValueOf = String.valueOf(getReasonDescription(reason));
            super(strValueOf.length() != 0 ? "Illegal clipping: ".concat(strValueOf) : new String("Illegal clipping: "));
            this.reason = reason;
        }

        private static String getReasonDescription(int reason) {
            return reason != 0 ? reason != 1 ? reason != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    private static final class a extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f5247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f5248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f5249f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5250g;

        public a(u1 timeline, long startUs, long endUs) throws IllegalClippingException {
            super(timeline);
            boolean z11 = false;
            if (timeline.i() != 1) {
                throw new IllegalClippingException(0);
            }
            u1.c cVarN = timeline.n(0, new u1.c());
            long jMax = Math.max(0L, startUs);
            if (!cVarN.f5998l && jMax != 0 && !cVarN.f5994h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = endUs == Long.MIN_VALUE ? cVarN.f6000n : Math.max(0L, endUs);
            long j11 = cVarN.f6000n;
            if (j11 != -9223372036854775807L) {
                jMax2 = jMax2 > j11 ? j11 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f5247d = jMax;
            this.f5248e = jMax2;
            this.f5249f = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarN.f5995i && (jMax2 == -9223372036854775807L || (j11 != -9223372036854775807L && jMax2 == j11))) {
                z11 = true;
            }
            this.f5250g = z11;
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.b g(int periodIndex, u1.b period, boolean setIds) {
            this.f5340c.g(0, period, setIds);
            long jN = period.n() - this.f5247d;
            long j11 = this.f5249f;
            return period.r(period.f5976a, period.f5977b, 0, j11 == -9223372036854775807L ? -9223372036854775807L : j11 - jN, jN);
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
            this.f5340c.o(0, window, 0L);
            long j11 = window.f6003q;
            long j12 = this.f5247d;
            window.f6003q = j11 + j12;
            window.f6000n = this.f5249f;
            window.f5995i = this.f5250g;
            long j13 = window.f5999m;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                window.f5999m = jMax;
                long j14 = this.f5248e;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                window.f5999m = jMax - this.f5247d;
            }
            long jE = com.google.android.exoplayer2.i.e(this.f5247d);
            long j15 = window.f5991e;
            if (j15 != -9223372036854775807L) {
                window.f5991e = j15 + jE;
            }
            long j16 = window.f5992f;
            if (j16 != -9223372036854775807L) {
                window.f5992f = j16 + jE;
            }
            return window;
        }
    }

    public ClippingMediaSource(k mediaSource, long startPositionUs, long endPositionUs, boolean enableInitialDiscontinuity, boolean allowDynamicClippingUpdates, boolean relativeToDefaultPosition) {
        com.google.android.exoplayer2.util.a.a(startPositionUs >= 0);
        this.f5235j = (k) com.google.android.exoplayer2.util.a.e(mediaSource);
        this.f5236k = startPositionUs;
        this.f5237l = endPositionUs;
        this.f5238m = enableInitialDiscontinuity;
        this.f5239n = allowDynamicClippingUpdates;
        this.f5240o = relativeToDefaultPosition;
        this.f5241p = new ArrayList<>();
        this.f5242q = new u1.c();
    }

    private void L(u1 timeline) {
        long j11;
        long j12;
        timeline.n(0, this.f5242q);
        long jE = this.f5242q.e();
        if (this.f5243r == null || this.f5241p.isEmpty() || this.f5239n) {
            long j13 = this.f5236k;
            long j14 = this.f5237l;
            if (this.f5240o) {
                long jC = this.f5242q.c();
                j13 += jC;
                j14 += jC;
            }
            this.f5245t = jE + j13;
            this.f5246u = this.f5237l != Long.MIN_VALUE ? jE + j14 : Long.MIN_VALUE;
            int size = this.f5241p.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f5241p.get(i11).v(this.f5245t, this.f5246u);
            }
            j11 = j13;
            j12 = j14;
        } else {
            long j15 = this.f5245t - jE;
            j12 = this.f5237l != Long.MIN_VALUE ? this.f5246u - jE : Long.MIN_VALUE;
            j11 = j15;
        }
        try {
            a aVar = new a(timeline, j11, j12);
            this.f5243r = aVar;
            y(aVar);
        } catch (IllegalClippingException e11) {
            this.f5244s = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void G(Void id2, k mediaSource, u1 timeline) {
        if (this.f5244s != null) {
            return;
        }
        L(timeline);
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f5235j.c();
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.k
    public void d() throws IOException {
        IllegalClippingException illegalClippingException = this.f5244s;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.d();
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        com.google.android.exoplayer2.util.a.g(this.f5241p.remove(mediaPeriod));
        this.f5235j.h(((b) mediaPeriod).f5281a);
        if (!this.f5241p.isEmpty() || this.f5239n) {
            return;
        }
        L(((a) com.google.android.exoplayer2.util.a.e(this.f5243r)).f5340c);
    }

    @Override // com.google.android.exoplayer2.source.k
    public j j(k.a id2, s3.b allocator, long startPositionUs) {
        b bVar = new b(this.f5235j.j(id2, allocator, startPositionUs), this.f5238m, this.f5245t, this.f5246u);
        this.f5241p.add(bVar);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r mediaTransferListener) {
        super.x(mediaTransferListener);
        I(null, this.f5235j);
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void z() {
        super.z();
        this.f5244s = null;
        this.f5243r = null;
    }
}
