package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.x0;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import r3.h;

/* JADX INFO: compiled from: ExoPlayerImplInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class s0 implements Handler.Callback, j.a, h.a, f1.d, n.a, j1.a {
    private final v0 A;
    private final long B;
    private q1 H;
    private g1 I;
    private e L;
    private boolean M;
    private boolean M1;
    private boolean P;
    private boolean Q;

    @Nullable
    private ExoPlaybackException V1;
    private boolean W;
    private boolean X;
    private int Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m1[] f5169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1[] f5170b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f5171b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f5172b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r3.h f5173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r3.i f5174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f5175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s3.d f5176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.n f5177g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HandlerThread f5178i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f5179i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Looper f5180k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final u1.c f5181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u1.b f5182p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f5183p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f5184p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f5185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f5186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f5187s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ArrayList<d> f5188v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private h f5189v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f5190w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f f5191x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f5192x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c1 f5193y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f5194y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f1 f5195z;

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    class a implements m1.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.m1.a
        public void a() {
            s0.this.f5177g.i(2);
        }

        @Override // com.google.android.exoplayer2.m1.a
        public void b(long wakeupDeadlineMs) {
            if (wakeupDeadlineMs >= 2000) {
                s0.this.f5171b1 = true;
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<f1.c> f5197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.x f5198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f5200d;

        /* synthetic */ b(List list, com.google.android.exoplayer2.source.x xVar, int i11, long j11, a aVar) {
            this(list, xVar, i11, j11);
        }

        private b(List<f1.c> mediaSourceHolders, com.google.android.exoplayer2.source.x shuffleOrder, int windowIndex, long positionUs) {
            this.f5197a = mediaSourceHolders;
            this.f5198b = shuffleOrder;
            this.f5199c = windowIndex;
            this.f5200d = positionUs;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.x f5204d;
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j1 f5205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f5207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f5208d;

        public d(j1 message) {
            this.f5205a = message;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d other) {
            Object obj = this.f5208d;
            if ((obj == null) != (other.f5208d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i11 = this.f5206b - other.f5206b;
            return i11 != 0 ? i11 : com.google.android.exoplayer2.util.s0.o(this.f5207c, other.f5207c);
        }

        public void b(int periodIndex, long periodTimeUs, Object periodUid) {
            this.f5206b = periodIndex;
            this.f5207c = periodTimeUs;
            this.f5208d = periodUid;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g1 f5210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5213e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5214f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5215g;

        public e(g1 playbackInfo) {
            this.f5210b = playbackInfo;
        }

        public void b(int operationAcks) {
            this.f5209a |= operationAcks > 0;
            this.f5211c += operationAcks;
        }

        public void c(int playWhenReadyChangeReason) {
            this.f5209a = true;
            this.f5214f = true;
            this.f5215g = playWhenReadyChangeReason;
        }

        public void d(g1 playbackInfo) {
            this.f5209a |= this.f5210b != playbackInfo;
            this.f5210b = playbackInfo;
        }

        public void e(int discontinuityReason) {
            if (this.f5212d && this.f5213e != 5) {
                com.google.android.exoplayer2.util.a.a(discontinuityReason == 5);
                return;
            }
            this.f5209a = true;
            this.f5212d = true;
            this.f5213e = discontinuityReason;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public interface f {
        void a(e playbackInfo);
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k.a f5216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f5219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f5220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f5221f;

        public g(k.a periodId, long periodPositionUs, long requestedContentPositionUs, boolean forceBufferingState, boolean endPlayback, boolean setTargetLiveOffset) {
            this.f5216a = periodId;
            this.f5217b = periodPositionUs;
            this.f5218c = requestedContentPositionUs;
            this.f5219d = forceBufferingState;
            this.f5220e = endPlayback;
            this.f5221f = setTargetLiveOffset;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u1 f5222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5224c;

        public h(u1 timeline, int windowIndex, long windowPositionUs) {
            this.f5222a = timeline;
            this.f5223b = windowIndex;
            this.f5224c = windowPositionUs;
        }
    }

    public s0(m1[] renderers, r3.h trackSelector, r3.i emptyTrackSelectorResult, w0 loadControl, s3.d bandwidthMeter, int repeatMode, boolean shuffleModeEnabled, @Nullable h2.h1 analyticsCollector, q1 seekParameters, v0 livePlaybackSpeedControl, long releaseTimeoutMs, boolean pauseAtEndOfWindow, Looper applicationLooper, com.google.android.exoplayer2.util.c clock, f playbackInfoUpdateListener) {
        this.f5191x = playbackInfoUpdateListener;
        this.f5169a = renderers;
        this.f5173c = trackSelector;
        this.f5174d = emptyTrackSelectorResult;
        this.f5175e = loadControl;
        this.f5176f = bandwidthMeter;
        this.Y = repeatMode;
        this.Z = shuffleModeEnabled;
        this.H = seekParameters;
        this.A = livePlaybackSpeedControl;
        this.B = releaseTimeoutMs;
        this.f5172b2 = releaseTimeoutMs;
        this.P = pauseAtEndOfWindow;
        this.f5190w = clock;
        this.f5185q = loadControl.g();
        this.f5186r = loadControl.c();
        g1 g1VarK = g1.k(emptyTrackSelectorResult);
        this.I = g1VarK;
        this.L = new e(g1VarK);
        this.f5170b = new n1[renderers.length];
        for (int i11 = 0; i11 < renderers.length; i11++) {
            renderers[i11].setIndex(i11);
            this.f5170b[i11] = renderers[i11].x();
        }
        this.f5187s = new n(this, clock);
        this.f5188v = new ArrayList<>();
        this.f5181o = new u1.c();
        this.f5182p = new u1.b();
        trackSelector.b(this, bandwidthMeter);
        this.M1 = true;
        Handler handler = new Handler(applicationLooper);
        this.f5193y = new c1(analyticsCollector, handler);
        this.f5195z = new f1(this, analyticsCollector, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f5178i = handlerThread;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        this.f5180k = looper;
        this.f5177g = clock.c(looper, this);
    }

    private long A() {
        z0 z0VarQ = this.f5193y.q();
        if (z0VarQ == null) {
            return 0L;
        }
        long jL = z0VarQ.l();
        if (!z0VarQ.f6976d) {
            return jL;
        }
        int i11 = 0;
        while (true) {
            m1[] m1VarArr = this.f5169a;
            if (i11 >= m1VarArr.length) {
                return jL;
            }
            if (Q(m1VarArr[i11]) && this.f5169a[i11].getStream() == z0VarQ.f6975c[i11]) {
                long jN = this.f5169a[i11].n();
                if (jN == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jL = Math.max(jN, jL);
            }
            i11++;
        }
    }

    private void A0(long thisOperationStartTimeMs, long intervalMs) {
        this.f5177g.k(2);
        this.f5177g.j(2, thisOperationStartTimeMs + intervalMs);
    }

    private Pair<k.a, Long> B(u1 timeline) {
        if (timeline.q()) {
            return Pair.create(g1.l(), 0L);
        }
        Pair<Object, Long> pairJ = timeline.j(this.f5181o, this.f5182p, timeline.a(this.Z), -9223372036854775807L);
        k.a aVarA = this.f5193y.A(timeline, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (aVarA.b()) {
            timeline.h(aVarA.f74330a, this.f5182p);
            jLongValue = aVarA.f74332c == this.f5182p.k(aVarA.f74331b) ? this.f5182p.g() : 0L;
        }
        return Pair.create(aVarA, Long.valueOf(jLongValue));
    }

    private void C0(boolean sendDiscontinuity) throws ExoPlaybackException {
        k.a aVar = this.f5193y.p().f6978f.f4076a;
        long jF0 = F0(aVar, this.I.f4668s, true, false);
        if (jF0 != this.I.f4668s) {
            g1 g1Var = this.I;
            this.I = M(aVar, jF0, g1Var.f4652c, g1Var.f4653d, sendDiscontinuity, 5);
        }
    }

    private long D() {
        return E(this.I.f4666q);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[Catch: all -> 0x0148, TryCatch #1 {all -> 0x0148, blocks: (B:22:0x00a2, B:24:0x00ac, B:27:0x00b2, B:29:0x00b8, B:30:0x00bb, B:32:0x00c1, B:34:0x00cb, B:36:0x00d3, B:40:0x00db, B:42:0x00e5, B:44:0x00f5, B:48:0x00ff, B:52:0x0111, B:56:0x011a), top: B:74:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void D0(com.google.android.exoplayer2.s0.h r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.s0.D0(com.google.android.exoplayer2.s0$h):void");
    }

    private long E(long bufferedPositionInLoadingPeriodUs) {
        z0 z0VarJ = this.f5193y.j();
        if (z0VarJ == null) {
            return 0L;
        }
        return Math.max(0L, bufferedPositionInLoadingPeriodUs - z0VarJ.y(this.f5192x1));
    }

    private long E0(k.a periodId, long periodPositionUs, boolean forceBufferingState) throws ExoPlaybackException {
        return F0(periodId, periodPositionUs, this.f5193y.p() != this.f5193y.q(), forceBufferingState);
    }

    private void F(com.google.android.exoplayer2.source.j mediaPeriod) {
        if (this.f5193y.v(mediaPeriod)) {
            this.f5193y.y(this.f5192x1);
            V();
        }
    }

    private long F0(k.a periodId, long periodPositionUs, boolean forceDisableRenderers, boolean forceBufferingState) throws ExoPlaybackException {
        k1();
        this.W = false;
        if (forceBufferingState || this.I.f4654e == 3) {
            b1(2);
        }
        z0 z0VarP = this.f5193y.p();
        z0 z0VarJ = z0VarP;
        while (z0VarJ != null && !periodId.equals(z0VarJ.f6978f.f4076a)) {
            z0VarJ = z0VarJ.j();
        }
        if (forceDisableRenderers || z0VarP != z0VarJ || (z0VarJ != null && z0VarJ.z(periodPositionUs) < 0)) {
            for (m1 m1Var : this.f5169a) {
                p(m1Var);
            }
            if (z0VarJ != null) {
                while (this.f5193y.p() != z0VarJ) {
                    this.f5193y.b();
                }
                this.f5193y.z(z0VarJ);
                z0VarJ.x(0L);
                s();
            }
        }
        if (z0VarJ != null) {
            this.f5193y.z(z0VarJ);
            if (z0VarJ.f6976d) {
                long j11 = z0VarJ.f6978f.f4080e;
                if (j11 != -9223372036854775807L && periodPositionUs >= j11) {
                    periodPositionUs = Math.max(0L, j11 - 1);
                }
                if (z0VarJ.f6977e) {
                    long jI = z0VarJ.f6973a.i(periodPositionUs);
                    z0VarJ.f6973a.u(jI - this.f5185q, this.f5186r);
                    periodPositionUs = jI;
                }
            } else {
                z0VarJ.f6978f = z0VarJ.f6978f.b(periodPositionUs);
            }
            t0(periodPositionUs);
            V();
        } else {
            this.f5193y.f();
            t0(periodPositionUs);
        }
        H(false);
        this.f5177g.i(2);
        return periodPositionUs;
    }

    private void G(IOException e11, int errorCode) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(e11, errorCode);
        z0 z0VarP = this.f5193y.p();
        if (z0VarP != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(z0VarP.f6978f.f4076a);
        }
        com.google.android.exoplayer2.util.s.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        j1(false, false);
        this.I = this.I.f(exoPlaybackExceptionCreateForSource);
    }

    private void G0(j1 message) throws ExoPlaybackException {
        if (message.e() == -9223372036854775807L) {
            H0(message);
            return;
        }
        if (this.I.f4650a.q()) {
            this.f5188v.add(new d(message));
            return;
        }
        d dVar = new d(message);
        u1 u1Var = this.I.f4650a;
        if (!v0(dVar, u1Var, u1Var, this.Y, this.Z, this.f5181o, this.f5182p)) {
            message.k(false);
        } else {
            this.f5188v.add(dVar);
            Collections.sort(this.f5188v);
        }
    }

    private void H(boolean loadingTrackSelectionChanged) {
        z0 z0VarJ = this.f5193y.j();
        k.a aVar = z0VarJ == null ? this.I.f4651b : z0VarJ.f6978f.f4076a;
        boolean z11 = !this.I.f4660k.equals(aVar);
        if (z11) {
            this.I = this.I.b(aVar);
        }
        g1 g1Var = this.I;
        g1Var.f4666q = z0VarJ == null ? g1Var.f4668s : z0VarJ.i();
        this.I.f4667r = D();
        if ((z11 || loadingTrackSelectionChanged) && z0VarJ != null && z0VarJ.f6976d) {
            n1(z0VarJ.n(), z0VarJ.o());
        }
    }

    private void H0(j1 message) throws ExoPlaybackException {
        if (message.c() != this.f5180k) {
            this.f5177g.c(15, message).a();
            return;
        }
        n(message);
        int i11 = this.I.f4654e;
        if (i11 == 3 || i11 == 2) {
            this.f5177g.i(2);
        }
    }

    private void I(u1 timeline, boolean isSourceRefresh) throws Throwable {
        int i11;
        int i12;
        boolean z11;
        g gVarX0 = x0(timeline, this.I, this.f5189v1, this.f5193y, this.Y, this.Z, this.f5181o, this.f5182p);
        k.a aVar = gVarX0.f5216a;
        long j11 = gVarX0.f5218c;
        boolean z12 = gVarX0.f5219d;
        long jE0 = gVarX0.f5217b;
        boolean z13 = (this.I.f4651b.equals(aVar) && jE0 == this.I.f4668s) ? false : true;
        h hVar = null;
        try {
            if (gVarX0.f5220e) {
                if (this.I.f4654e != 1) {
                    b1(4);
                }
                r0(false, false, false, true);
            }
            try {
                if (z13) {
                    i12 = 4;
                    z11 = false;
                    if (!timeline.q()) {
                        for (z0 z0VarP = this.f5193y.p(); z0VarP != null; z0VarP = z0VarP.j()) {
                            if (z0VarP.f6978f.f4076a.equals(aVar)) {
                                z0VarP.f6978f = this.f5193y.r(timeline, z0VarP.f6978f);
                                z0VarP.A();
                            }
                        }
                        jE0 = E0(aVar, jE0, z12);
                    }
                } else {
                    try {
                        i12 = 4;
                        z11 = false;
                        if (!this.f5193y.F(timeline, this.f5192x1, A())) {
                            C0(false);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i11 = 4;
                        g1 g1Var = this.I;
                        h hVar2 = hVar;
                        m1(timeline, aVar, g1Var.f4650a, g1Var.f4651b, gVarX0.f5221f ? jE0 : -9223372036854775807L);
                        if (z13 || j11 != this.I.f4652c) {
                            g1 g1Var2 = this.I;
                            Object obj = g1Var2.f4651b.f74330a;
                            u1 u1Var = g1Var2.f4650a;
                            this.I = M(aVar, jE0, j11, this.I.f4653d, z13 && isSourceRefresh && !u1Var.q() && !u1Var.h(obj, this.f5182p).f5981f, timeline.b(obj) == -1 ? i11 : 3);
                        }
                        s0();
                        w0(timeline, this.I.f4650a);
                        this.I = this.I.j(timeline);
                        if (!timeline.q()) {
                            this.f5189v1 = hVar2;
                        }
                        H(false);
                        throw th;
                    }
                }
                g1 g1Var3 = this.I;
                m1(timeline, aVar, g1Var3.f4650a, g1Var3.f4651b, gVarX0.f5221f ? jE0 : -9223372036854775807L);
                if (z13 || j11 != this.I.f4652c) {
                    g1 g1Var4 = this.I;
                    Object obj2 = g1Var4.f4651b.f74330a;
                    u1 u1Var2 = g1Var4.f4650a;
                    this.I = M(aVar, jE0, j11, this.I.f4653d, (!z13 || !isSourceRefresh || u1Var2.q() || u1Var2.h(obj2, this.f5182p).f5981f) ? z11 : true, timeline.b(obj2) == -1 ? i12 : 3);
                }
                s0();
                w0(timeline, this.I.f4650a);
                this.I = this.I.j(timeline);
                if (!timeline.q()) {
                    this.f5189v1 = null;
                }
                H(z11);
            } catch (Throwable th3) {
                th = th3;
                hVar = null;
            }
        } catch (Throwable th4) {
            th = th4;
            i11 = 4;
        }
    }

    private void I0(final j1 message) {
        Looper looperC = message.c();
        if (looperC.getThread().isAlive()) {
            this.f5190w.c(looperC, null).h(new Runnable() { // from class: com.google.android.exoplayer2.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5110a.U(message);
                }
            });
        } else {
            com.google.android.exoplayer2.util.s.h("TAG", "Trying to send message on a dead thread.");
            message.k(false);
        }
    }

    private void J(com.google.android.exoplayer2.source.j mediaPeriod) throws ExoPlaybackException {
        if (this.f5193y.v(mediaPeriod)) {
            z0 z0VarJ = this.f5193y.j();
            z0VarJ.p(this.f5187s.e().f4672a, this.I.f4650a);
            n1(z0VarJ.n(), z0VarJ.o());
            if (z0VarJ == this.f5193y.p()) {
                t0(z0VarJ.f6978f.f4077b);
                s();
                g1 g1Var = this.I;
                k.a aVar = g1Var.f4651b;
                long j11 = z0VarJ.f6978f.f4077b;
                this.I = M(aVar, j11, g1Var.f4652c, j11, false, 5);
            }
            V();
        }
    }

    private void J0(long streamEndPositionUs) {
        for (m1 m1Var : this.f5169a) {
            if (m1Var.getStream() != null) {
                K0(m1Var, streamEndPositionUs);
            }
        }
    }

    private void K(h1 playbackParameters, float currentPlaybackSpeed, boolean updatePlaybackInfo, boolean acknowledgeCommand) throws ExoPlaybackException {
        if (updatePlaybackInfo) {
            if (acknowledgeCommand) {
                this.L.b(1);
            }
            this.I = this.I.g(playbackParameters);
        }
        q1(playbackParameters.f4672a);
        for (m1 m1Var : this.f5169a) {
            if (m1Var != null) {
                m1Var.y(currentPlaybackSpeed, playbackParameters.f4672a);
            }
        }
    }

    private void K0(m1 renderer, long streamEndPositionUs) {
        renderer.s();
        if (renderer instanceof h3.k) {
            ((h3.k) renderer).Y(streamEndPositionUs);
        }
    }

    private void L(h1 playbackParameters, boolean acknowledgeCommand) throws ExoPlaybackException {
        K(playbackParameters, playbackParameters.f4672a, true, acknowledgeCommand);
    }

    private void L0(boolean foregroundMode, @Nullable AtomicBoolean processedFlag) {
        if (this.f5183p0 != foregroundMode) {
            this.f5183p0 = foregroundMode;
            if (!foregroundMode) {
                for (m1 m1Var : this.f5169a) {
                    if (!Q(m1Var)) {
                        m1Var.reset();
                    }
                }
            }
        }
        if (processedFlag != null) {
            synchronized (this) {
                processedFlag.set(true);
                notifyAll();
            }
        }
    }

    @CheckResult
    private g1 M(k.a mediaPeriodId, long positionUs, long contentPositionUs, long discontinuityStartPositionUs, boolean reportDiscontinuity, int discontinuityReason) {
        List<Metadata> listOf;
        TrackGroupArray trackGroupArray;
        r3.i iVar;
        this.M1 = (!this.M1 && positionUs == this.I.f4668s && mediaPeriodId.equals(this.I.f4651b)) ? false : true;
        s0();
        g1 g1Var = this.I;
        TrackGroupArray trackGroupArray2 = g1Var.f4657h;
        r3.i iVar2 = g1Var.f4658i;
        List<Metadata> list = g1Var.f4659j;
        if (this.f5195z.s()) {
            z0 z0VarP = this.f5193y.p();
            TrackGroupArray trackGroupArrayN = z0VarP == null ? TrackGroupArray.f5268d : z0VarP.n();
            r3.i iVarO = z0VarP == null ? this.f5174d : z0VarP.o();
            ImmutableList<Metadata> immutableListW = w(iVarO.f87628c);
            if (z0VarP != null) {
                a1 a1Var = z0VarP.f6978f;
                if (a1Var.f4078c != contentPositionUs) {
                    z0VarP.f6978f = a1Var.a(contentPositionUs);
                }
            }
            trackGroupArray = trackGroupArrayN;
            iVar = iVarO;
            listOf = immutableListW;
        } else if (mediaPeriodId.equals(this.I.f4651b)) {
            listOf = list;
            trackGroupArray = trackGroupArray2;
            iVar = iVar2;
        } else {
            trackGroupArray = TrackGroupArray.f5268d;
            iVar = this.f5174d;
            listOf = ImmutableList.of();
        }
        if (reportDiscontinuity) {
            this.L.e(discontinuityReason);
        }
        return this.I.c(mediaPeriodId, positionUs, contentPositionUs, discontinuityStartPositionUs, D(), trackGroupArray, iVar, listOf);
    }

    private void M0(b mediaSourceListUpdateMessage) throws Throwable {
        this.L.b(1);
        if (mediaSourceListUpdateMessage.f5199c != -1) {
            this.f5189v1 = new h(new k1(mediaSourceListUpdateMessage.f5197a, mediaSourceListUpdateMessage.f5198b), mediaSourceListUpdateMessage.f5199c, mediaSourceListUpdateMessage.f5200d);
        }
        I(this.f5195z.C(mediaSourceListUpdateMessage.f5197a, mediaSourceListUpdateMessage.f5198b), false);
    }

    private boolean N(m1 renderer, z0 reading) {
        z0 z0VarJ = reading.j();
        return reading.f6978f.f4081f && z0VarJ.f6976d && ((renderer instanceof h3.k) || renderer.n() >= z0VarJ.m());
    }

    private boolean O() {
        z0 z0VarQ = this.f5193y.q();
        if (!z0VarQ.f6976d) {
            return false;
        }
        int i11 = 0;
        while (true) {
            m1[] m1VarArr = this.f5169a;
            if (i11 >= m1VarArr.length) {
                return true;
            }
            m1 m1Var = m1VarArr[i11];
            d3.s sVar = z0VarQ.f6975c[i11];
            if (m1Var.getStream() != sVar || (sVar != null && !m1Var.h() && !N(m1Var, z0VarQ))) {
                break;
            }
            i11++;
        }
        return false;
    }

    private void O0(boolean offloadSchedulingEnabled) {
        if (offloadSchedulingEnabled == this.f5179i1) {
            return;
        }
        this.f5179i1 = offloadSchedulingEnabled;
        g1 g1Var = this.I;
        int i11 = g1Var.f4654e;
        if (offloadSchedulingEnabled || i11 == 4 || i11 == 1) {
            this.I = g1Var.d(offloadSchedulingEnabled);
        } else {
            this.f5177g.i(2);
        }
    }

    private boolean P() {
        z0 z0VarJ = this.f5193y.j();
        return (z0VarJ == null || z0VarJ.k() == Long.MIN_VALUE) ? false : true;
    }

    private void P0(boolean pauseAtEndOfWindow) throws ExoPlaybackException {
        this.P = pauseAtEndOfWindow;
        s0();
        if (!this.Q || this.f5193y.q() == this.f5193y.p()) {
            return;
        }
        C0(true);
        H(false);
    }

    private static boolean Q(m1 renderer) {
        return renderer.getState() != 0;
    }

    private boolean R() {
        z0 z0VarP = this.f5193y.p();
        long j11 = z0VarP.f6978f.f4080e;
        return z0VarP.f6976d && (j11 == -9223372036854775807L || this.I.f4668s < j11 || !e1());
    }

    private void R0(boolean z11, int i11, boolean z12, int i12) throws ExoPlaybackException {
        this.L.b(z12 ? 1 : 0);
        this.L.c(i12);
        this.I = this.I.e(z11, i11);
        this.W = false;
        g0(z11);
        if (!e1()) {
            k1();
            p1();
            return;
        }
        int i13 = this.I.f4654e;
        if (i13 == 3) {
            h1();
            this.f5177g.i(2);
        } else if (i13 == 2) {
            this.f5177g.i(2);
        }
    }

    private static boolean S(g1 playbackInfo, u1.b period) {
        k.a aVar = playbackInfo.f4651b;
        u1 u1Var = playbackInfo.f4650a;
        return u1Var.q() || u1Var.h(aVar.f74330a, period).f5981f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean T() {
        return Boolean.valueOf(this.M);
    }

    private void T0(h1 playbackParameters) throws ExoPlaybackException {
        this.f5187s.d(playbackParameters);
        L(this.f5187s.e(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(j1 j1Var) {
        try {
            n(j1Var);
        } catch (ExoPlaybackException e11) {
            com.google.android.exoplayer2.util.s.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e11);
            throw new RuntimeException(e11);
        }
    }

    private void V() {
        boolean zD1 = d1();
        this.X = zD1;
        if (zD1) {
            this.f5193y.j().d(this.f5192x1);
        }
        l1();
    }

    private void V0(int repeatMode) throws ExoPlaybackException {
        this.Y = repeatMode;
        if (!this.f5193y.G(this.I.f4650a, repeatMode)) {
            C0(true);
        }
        H(false);
    }

    private void W() {
        this.L.d(this.I);
        if (this.L.f5209a) {
            this.f5191x.a(this.L);
            this.L = new e(this.I);
        }
    }

    private boolean X(long operationStartTimeMs, long intervalMs) {
        if (this.f5179i1 && this.f5171b1) {
            return false;
        }
        A0(operationStartTimeMs, intervalMs);
        return true;
    }

    private void X0(q1 seekParameters) {
        this.H = seekParameters;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0074, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Y(long r8, long r10) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.s0.Y(long, long):void");
    }

    private void Z() throws ExoPlaybackException {
        a1 a1VarO;
        this.f5193y.y(this.f5192x1);
        if (this.f5193y.D() && (a1VarO = this.f5193y.o(this.f5192x1, this.I)) != null) {
            z0 z0VarG = this.f5193y.g(this.f5170b, this.f5173c, this.f5175e.getAllocator(), this.f5195z, a1VarO, this.f5174d);
            z0VarG.f6973a.r(this, a1VarO.f4077b);
            if (this.f5193y.p() == z0VarG) {
                t0(z0VarG.m());
            }
            H(false);
        }
        if (!this.X) {
            V();
        } else {
            this.X = P();
            l1();
        }
    }

    private void Z0(boolean shuffleModeEnabled) throws ExoPlaybackException {
        this.Z = shuffleModeEnabled;
        if (!this.f5193y.H(this.I.f4650a, shuffleModeEnabled)) {
            C0(true);
        }
        H(false);
    }

    private void a0() throws ExoPlaybackException {
        boolean z11 = false;
        while (c1()) {
            if (z11) {
                W();
            }
            z0 z0VarP = this.f5193y.p();
            z0 z0VarB = this.f5193y.b();
            a1 a1Var = z0VarB.f6978f;
            k.a aVar = a1Var.f4076a;
            long j11 = a1Var.f4077b;
            g1 g1VarM = M(aVar, j11, a1Var.f4078c, j11, true, 0);
            this.I = g1VarM;
            u1 u1Var = g1VarM.f4650a;
            m1(u1Var, z0VarB.f6978f.f4076a, u1Var, z0VarP.f6978f.f4076a, -9223372036854775807L);
            s0();
            p1();
            z11 = true;
        }
    }

    private void a1(com.google.android.exoplayer2.source.x shuffleOrder) throws Throwable {
        this.L.b(1);
        I(this.f5195z.D(shuffleOrder), false);
    }

    private void b0() {
        z0 z0VarQ = this.f5193y.q();
        if (z0VarQ == null) {
            return;
        }
        int i11 = 0;
        if (z0VarQ.j() != null && !this.Q) {
            if (O()) {
                if (z0VarQ.j().f6976d || this.f5192x1 >= z0VarQ.j().m()) {
                    r3.i iVarO = z0VarQ.o();
                    z0 z0VarC = this.f5193y.c();
                    r3.i iVarO2 = z0VarC.o();
                    if (z0VarC.f6976d && z0VarC.f6973a.j() != -9223372036854775807L) {
                        J0(z0VarC.m());
                        return;
                    }
                    for (int i12 = 0; i12 < this.f5169a.length; i12++) {
                        boolean zC = iVarO.c(i12);
                        boolean zC2 = iVarO2.c(i12);
                        if (zC && !this.f5169a[i12].k()) {
                            boolean z11 = this.f5170b[i12].f() == 7;
                            o1 o1Var = iVarO.f87627b[i12];
                            o1 o1Var2 = iVarO2.f87627b[i12];
                            if (!zC2 || !o1Var2.equals(o1Var) || z11) {
                                K0(this.f5169a[i12], z0VarC.m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!z0VarQ.f6978f.f4084i && !this.Q) {
            return;
        }
        while (true) {
            m1[] m1VarArr = this.f5169a;
            if (i11 >= m1VarArr.length) {
                return;
            }
            m1 m1Var = m1VarArr[i11];
            d3.s sVar = z0VarQ.f6975c[i11];
            if (sVar != null && m1Var.getStream() == sVar && m1Var.h()) {
                long j11 = z0VarQ.f6978f.f4080e;
                K0(m1Var, (j11 == -9223372036854775807L || j11 == Long.MIN_VALUE) ? -9223372036854775807L : z0VarQ.l() + z0VarQ.f6978f.f4080e);
            }
            i11++;
        }
    }

    private void b1(int state) {
        g1 g1Var = this.I;
        if (g1Var.f4654e != state) {
            this.I = g1Var.h(state);
        }
    }

    private void c0() throws ExoPlaybackException {
        z0 z0VarQ = this.f5193y.q();
        if (z0VarQ == null || this.f5193y.p() == z0VarQ || z0VarQ.f6979g || !p0()) {
            return;
        }
        s();
    }

    private boolean c1() {
        z0 z0VarP;
        z0 z0VarJ;
        return e1() && !this.Q && (z0VarP = this.f5193y.p()) != null && (z0VarJ = z0VarP.j()) != null && this.f5192x1 >= z0VarJ.m() && z0VarJ.f6979g;
    }

    private void d0() throws Throwable {
        I(this.f5195z.i(), true);
    }

    private boolean d1() {
        if (!P()) {
            return false;
        }
        z0 z0VarJ = this.f5193y.j();
        return this.f5175e.f(z0VarJ == this.f5193y.p() ? z0VarJ.y(this.f5192x1) : z0VarJ.y(this.f5192x1) - z0VarJ.f6978f.f4077b, E(z0VarJ.k()), this.f5187s.e().f4672a);
    }

    private void e0(c moveMediaItemsMessage) throws Throwable {
        this.L.b(1);
        I(this.f5195z.v(moveMediaItemsMessage.f5201a, moveMediaItemsMessage.f5202b, moveMediaItemsMessage.f5203c, moveMediaItemsMessage.f5204d), false);
    }

    private boolean e1() {
        g1 g1Var = this.I;
        return g1Var.f4661l && g1Var.f4662m == 0;
    }

    private void f0() {
        for (z0 z0VarP = this.f5193y.p(); z0VarP != null; z0VarP = z0VarP.j()) {
            for (com.google.android.exoplayer2.trackselection.b bVar : z0VarP.o().f87628c) {
                if (bVar != null) {
                    bVar.f();
                }
            }
        }
    }

    private boolean f1(boolean renderersReadyOrEnded) {
        if (this.f5184p1 == 0) {
            return R();
        }
        if (!renderersReadyOrEnded) {
            return false;
        }
        g1 g1Var = this.I;
        if (!g1Var.f4656g) {
            return true;
        }
        long jC = g1(g1Var.f4650a, this.f5193y.p().f6978f.f4076a) ? this.A.c() : -9223372036854775807L;
        z0 z0VarJ = this.f5193y.j();
        return (z0VarJ.q() && z0VarJ.f6978f.f4084i) || (z0VarJ.f6978f.f4076a.b() && !z0VarJ.f6976d) || this.f5175e.h(D(), this.f5187s.e().f4672a, this.W, jC);
    }

    private void g0(boolean playWhenReady) {
        for (z0 z0VarP = this.f5193y.p(); z0VarP != null; z0VarP = z0VarP.j()) {
            for (com.google.android.exoplayer2.trackselection.b bVar : z0VarP.o().f87628c) {
                if (bVar != null) {
                    bVar.r(playWhenReady);
                }
            }
        }
    }

    private boolean g1(u1 timeline, k.a mediaPeriodId) {
        if (mediaPeriodId.b() || timeline.q()) {
            return false;
        }
        timeline.n(timeline.h(mediaPeriodId.f74330a, this.f5182p).f5978c, this.f5181o);
        if (!this.f5181o.f()) {
            return false;
        }
        u1.c cVar = this.f5181o;
        return cVar.f5995i && cVar.f5992f != -9223372036854775807L;
    }

    private void h0() {
        for (z0 z0VarP = this.f5193y.p(); z0VarP != null; z0VarP = z0VarP.j()) {
            for (com.google.android.exoplayer2.trackselection.b bVar : z0VarP.o().f87628c) {
                if (bVar != null) {
                    bVar.m();
                }
            }
        }
    }

    private void h1() throws ExoPlaybackException {
        this.W = false;
        this.f5187s.h();
        for (m1 m1Var : this.f5169a) {
            if (Q(m1Var)) {
                m1Var.start();
            }
        }
    }

    private void j1(boolean z11, boolean z12) {
        r0(z11 || !this.f5183p0, false, true, false);
        this.L.b(z12 ? 1 : 0);
        this.f5175e.i();
        b1(1);
    }

    private void k(b addMessage, int insertionIndex) throws Throwable {
        this.L.b(1);
        f1 f1Var = this.f5195z;
        if (insertionIndex == -1) {
            insertionIndex = f1Var.q();
        }
        I(f1Var.f(insertionIndex, addMessage.f5197a, addMessage.f5198b), false);
    }

    private void k0() {
        this.L.b(1);
        r0(false, false, false, true);
        this.f5175e.b();
        b1(this.I.f4650a.q() ? 4 : 2);
        this.f5195z.w(this.f5176f.g());
        this.f5177g.i(2);
    }

    private void k1() throws ExoPlaybackException {
        this.f5187s.i();
        for (m1 m1Var : this.f5169a) {
            if (Q(m1Var)) {
                u(m1Var);
            }
        }
    }

    private void l() throws ExoPlaybackException {
        C0(true);
    }

    private void l1() {
        z0 z0VarJ = this.f5193y.j();
        boolean z11 = this.X || (z0VarJ != null && z0VarJ.f6973a.a());
        g1 g1Var = this.I;
        if (z11 != g1Var.f4656g) {
            this.I = g1Var.a(z11);
        }
    }

    private void m0() {
        r0(true, false, true, false);
        this.f5175e.e();
        b1(1);
        this.f5178i.quit();
        synchronized (this) {
            this.M = true;
            notifyAll();
        }
    }

    private void m1(u1 newTimeline, k.a newPeriodId, u1 oldTimeline, k.a oldPeriodId, long positionForTargetOffsetOverrideUs) {
        if (newTimeline.q() || !g1(newTimeline, newPeriodId)) {
            float f11 = this.f5187s.e().f4672a;
            h1 h1Var = this.I.f4663n;
            if (f11 != h1Var.f4672a) {
                this.f5187s.d(h1Var);
                return;
            }
            return;
        }
        newTimeline.n(newTimeline.h(newPeriodId.f74330a, this.f5182p).f5978c, this.f5181o);
        this.A.a((x0.f) com.google.android.exoplayer2.util.s0.j(this.f5181o.f5997k));
        if (positionForTargetOffsetOverrideUs != -9223372036854775807L) {
            this.A.e(z(newTimeline, newPeriodId.f74330a, positionForTargetOffsetOverrideUs));
            return;
        }
        if (com.google.android.exoplayer2.util.s0.c(!oldTimeline.q() ? oldTimeline.n(oldTimeline.h(oldPeriodId.f74330a, this.f5182p).f5978c, this.f5181o).f5987a : null, this.f5181o.f5987a)) {
            return;
        }
        this.A.e(-9223372036854775807L);
    }

    private void n(j1 message) throws ExoPlaybackException {
        if (message.j()) {
            return;
        }
        try {
            message.f().j(message.h(), message.d());
        } finally {
            message.k(true);
        }
    }

    private void n0(int fromIndex, int toIndex, com.google.android.exoplayer2.source.x shuffleOrder) throws Throwable {
        this.L.b(1);
        I(this.f5195z.A(fromIndex, toIndex, shuffleOrder), false);
    }

    private void n1(TrackGroupArray trackGroups, r3.i trackSelectorResult) {
        this.f5175e.d(this.f5169a, trackGroups, trackSelectorResult.f87628c);
    }

    private void o1() throws ExoPlaybackException, IOException {
        if (this.I.f4650a.q() || !this.f5195z.s()) {
            return;
        }
        Z();
        b0();
        c0();
        a0();
    }

    private void p(m1 renderer) throws ExoPlaybackException {
        if (Q(renderer)) {
            this.f5187s.a(renderer);
            u(renderer);
            renderer.b();
            this.f5184p1--;
        }
    }

    private boolean p0() throws ExoPlaybackException {
        z0 z0VarQ = this.f5193y.q();
        r3.i iVarO = z0VarQ.o();
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            m1[] m1VarArr = this.f5169a;
            if (i11 >= m1VarArr.length) {
                return !z11;
            }
            m1 m1Var = m1VarArr[i11];
            if (Q(m1Var)) {
                boolean z12 = m1Var.getStream() != z0VarQ.f6975c[i11];
                if (!iVarO.c(i11) || z12) {
                    if (!m1Var.k()) {
                        m1Var.r(y(iVarO.f87628c[i11]), z0VarQ.f6975c[i11], z0VarQ.m(), z0VarQ.l());
                    } else if (m1Var.c()) {
                        p(m1Var);
                    } else {
                        z11 = true;
                    }
                }
            }
            i11++;
        }
    }

    private void p1() throws ExoPlaybackException {
        z0 z0VarP = this.f5193y.p();
        if (z0VarP == null) {
            return;
        }
        long j11 = z0VarP.f6976d ? z0VarP.f6973a.j() : -9223372036854775807L;
        if (j11 != -9223372036854775807L) {
            t0(j11);
            if (j11 != this.I.f4668s) {
                g1 g1Var = this.I;
                this.I = M(g1Var.f4651b, j11, g1Var.f4652c, j11, true, 5);
            }
        } else {
            long j12 = this.f5187s.j(z0VarP != this.f5193y.q());
            this.f5192x1 = j12;
            long jY = z0VarP.y(j12);
            Y(this.I.f4668s, jY);
            this.I.f4668s = jY;
        }
        this.I.f4666q = this.f5193y.j().i();
        this.I.f4667r = D();
        g1 g1Var2 = this.I;
        if (g1Var2.f4661l && g1Var2.f4654e == 3 && g1(g1Var2.f4650a, g1Var2.f4651b) && this.I.f4663n.f4672a == 1.0f) {
            float fB = this.A.b(x(), D());
            if (this.f5187s.e().f4672a != fB) {
                this.f5187s.d(this.I.f4663n.b(fB));
                K(this.I.f4663n, this.f5187s.e().f4672a, false, false);
            }
        }
    }

    private void q() throws ExoPlaybackException, IOException {
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        long jA = this.f5190w.a();
        o1();
        int i12 = this.I.f4654e;
        if (i12 == 1 || i12 == 4) {
            this.f5177g.k(2);
            return;
        }
        z0 z0VarP = this.f5193y.p();
        if (z0VarP == null) {
            A0(jA, 10L);
            return;
        }
        com.google.android.exoplayer2.util.p0.a("doSomeWork");
        p1();
        if (z0VarP.f6976d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            z0VarP.f6973a.u(this.I.f4668s - this.f5185q, this.f5186r);
            z11 = true;
            z12 = true;
            int i13 = 0;
            while (true) {
                m1[] m1VarArr = this.f5169a;
                if (i13 >= m1VarArr.length) {
                    break;
                }
                m1 m1Var = m1VarArr[i13];
                if (Q(m1Var)) {
                    m1Var.m(this.f5192x1, jElapsedRealtime);
                    z11 = z11 && m1Var.c();
                    boolean z14 = z0VarP.f6975c[i13] != m1Var.getStream();
                    boolean z15 = z14 || (!z14 && m1Var.h()) || m1Var.isReady() || m1Var.c();
                    z12 = z12 && z15;
                    if (!z15) {
                        m1Var.v();
                    }
                }
                i13++;
            }
        } else {
            z0VarP.f6973a.t();
            z11 = true;
            z12 = true;
        }
        long j11 = z0VarP.f6978f.f4080e;
        boolean z16 = z11 && z0VarP.f6976d && (j11 == -9223372036854775807L || j11 <= this.I.f4668s);
        if (z16 && this.Q) {
            this.Q = false;
            R0(false, this.I.f4662m, false, 5);
        }
        if (z16 && z0VarP.f6978f.f4084i) {
            b1(4);
            k1();
        } else if (this.I.f4654e == 2 && f1(z12)) {
            b1(3);
            this.V1 = null;
            if (e1()) {
                h1();
            }
        } else if (this.I.f4654e == 3 && (this.f5184p1 != 0 ? !z12 : !R())) {
            this.W = e1();
            b1(2);
            if (this.W) {
                h0();
                this.A.d();
            }
            k1();
        }
        if (this.I.f4654e == 2) {
            int i14 = 0;
            while (true) {
                m1[] m1VarArr2 = this.f5169a;
                if (i14 >= m1VarArr2.length) {
                    break;
                }
                if (Q(m1VarArr2[i14]) && this.f5169a[i14].getStream() == z0VarP.f6975c[i14]) {
                    this.f5169a[i14].v();
                }
                i14++;
            }
            g1 g1Var = this.I;
            if (!g1Var.f4656g && g1Var.f4667r < 500000 && P()) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        }
        boolean z17 = this.f5179i1;
        g1 g1Var2 = this.I;
        if (z17 != g1Var2.f4664o) {
            this.I = g1Var2.d(z17);
        }
        if ((e1() && this.I.f4654e == 3) || (i11 = this.I.f4654e) == 2) {
            z13 = !X(jA, 10L);
        } else {
            if (this.f5184p1 == 0 || i11 == 4) {
                this.f5177g.k(2);
            } else {
                A0(jA, 1000L);
            }
            z13 = false;
        }
        g1 g1Var3 = this.I;
        if (g1Var3.f4665p != z13) {
            this.I = g1Var3.i(z13);
        }
        this.f5171b1 = false;
        com.google.android.exoplayer2.util.p0.c();
    }

    private void q0() throws ExoPlaybackException {
        float f11 = this.f5187s.e().f4672a;
        z0 z0VarQ = this.f5193y.q();
        boolean z11 = true;
        for (z0 z0VarP = this.f5193y.p(); z0VarP != null && z0VarP.f6976d; z0VarP = z0VarP.j()) {
            r3.i iVarV = z0VarP.v(f11, this.I.f4650a);
            if (!iVarV.a(z0VarP.o())) {
                if (z11) {
                    z0 z0VarP2 = this.f5193y.p();
                    boolean z12 = this.f5193y.z(z0VarP2);
                    boolean[] zArr = new boolean[this.f5169a.length];
                    long jB = z0VarP2.b(iVarV, this.I.f4668s, z12, zArr);
                    g1 g1Var = this.I;
                    boolean z13 = (g1Var.f4654e == 4 || jB == g1Var.f4668s) ? false : true;
                    g1 g1Var2 = this.I;
                    this.I = M(g1Var2.f4651b, jB, g1Var2.f4652c, g1Var2.f4653d, z13, 5);
                    if (z13) {
                        t0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f5169a.length];
                    int i11 = 0;
                    while (true) {
                        m1[] m1VarArr = this.f5169a;
                        if (i11 >= m1VarArr.length) {
                            break;
                        }
                        m1 m1Var = m1VarArr[i11];
                        boolean zQ = Q(m1Var);
                        zArr2[i11] = zQ;
                        d3.s sVar = z0VarP2.f6975c[i11];
                        if (zQ) {
                            if (sVar != m1Var.getStream()) {
                                p(m1Var);
                            } else if (zArr[i11]) {
                                m1Var.o(this.f5192x1);
                            }
                        }
                        i11++;
                    }
                    t(zArr2);
                } else {
                    this.f5193y.z(z0VarP);
                    if (z0VarP.f6976d) {
                        z0VarP.a(iVarV, Math.max(z0VarP.f6978f.f4077b, z0VarP.y(this.f5192x1)), false);
                    }
                }
                H(true);
                if (this.I.f4654e != 4) {
                    V();
                    p1();
                    this.f5177g.i(2);
                    return;
                }
                return;
            }
            if (z0VarP == z0VarQ) {
                z11 = false;
            }
        }
    }

    private void q1(float playbackSpeed) {
        for (z0 z0VarP = this.f5193y.p(); z0VarP != null; z0VarP = z0VarP.j()) {
            for (com.google.android.exoplayer2.trackselection.b bVar : z0VarP.o().f87628c) {
                if (bVar != null) {
                    bVar.p(playbackSpeed);
                }
            }
        }
    }

    private void r(int rendererIndex, boolean wasRendererEnabled) throws ExoPlaybackException {
        m1 m1Var = this.f5169a[rendererIndex];
        if (Q(m1Var)) {
            return;
        }
        z0 z0VarQ = this.f5193y.q();
        boolean z11 = z0VarQ == this.f5193y.p();
        r3.i iVarO = z0VarQ.o();
        o1 o1Var = iVarO.f87627b[rendererIndex];
        Format[] formatArrY = y(iVarO.f87628c[rendererIndex]);
        boolean z12 = e1() && this.I.f4654e == 3;
        boolean z13 = !wasRendererEnabled && z12;
        this.f5184p1++;
        m1Var.w(o1Var, formatArrY, z0VarQ.f6975c[rendererIndex], this.f5192x1, z13, z11, z0VarQ.m(), z0VarQ.l());
        m1Var.j(103, new a());
        this.f5187s.b(m1Var);
        if (z12) {
            m1Var.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[PHI: r4 r5 r7
  0x0097: PHI (r4v3 com.google.android.exoplayer2.source.k$a) = (r4v2 com.google.android.exoplayer2.source.k$a), (r4v9 com.google.android.exoplayer2.source.k$a) binds: [B:29:0x006e, B:31:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x0097: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:29:0x006e, B:31:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x0097: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:29:0x006e, B:31:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void r0(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.s0.r0(boolean, boolean, boolean, boolean):void");
    }

    private synchronized void r1(com.google.common.base.q<Boolean> condition, long timeoutMs) {
        long jElapsedRealtime = this.f5190w.elapsedRealtime() + timeoutMs;
        boolean z11 = false;
        while (!condition.get().booleanValue() && timeoutMs > 0) {
            try {
                this.f5190w.b();
                wait(timeoutMs);
            } catch (InterruptedException unused) {
                z11 = true;
            }
            timeoutMs = jElapsedRealtime - this.f5190w.elapsedRealtime();
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
    }

    private void s() throws ExoPlaybackException {
        t(new boolean[this.f5169a.length]);
    }

    private void s0() {
        z0 z0VarP = this.f5193y.p();
        this.Q = z0VarP != null && z0VarP.f6978f.f4083h && this.P;
    }

    private void t(boolean[] rendererWasEnabledFlags) throws ExoPlaybackException {
        z0 z0VarQ = this.f5193y.q();
        r3.i iVarO = z0VarQ.o();
        for (int i11 = 0; i11 < this.f5169a.length; i11++) {
            if (!iVarO.c(i11)) {
                this.f5169a[i11].reset();
            }
        }
        for (int i12 = 0; i12 < this.f5169a.length; i12++) {
            if (iVarO.c(i12)) {
                r(i12, rendererWasEnabledFlags[i12]);
            }
        }
        z0VarQ.f6979g = true;
    }

    private void t0(long periodPositionUs) throws ExoPlaybackException {
        z0 z0VarP = this.f5193y.p();
        if (z0VarP != null) {
            periodPositionUs = z0VarP.z(periodPositionUs);
        }
        this.f5192x1 = periodPositionUs;
        this.f5187s.c(periodPositionUs);
        for (m1 m1Var : this.f5169a) {
            if (Q(m1Var)) {
                m1Var.o(this.f5192x1);
            }
        }
        f0();
    }

    private void u(m1 renderer) throws ExoPlaybackException {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    private static void u0(u1 timeline, d messageInfo, u1.c window, u1.b period) {
        int i11 = timeline.n(timeline.h(messageInfo.f5208d, period).f5978c, window).f6002p;
        Object obj = timeline.g(i11, period, true).f5977b;
        long j11 = period.f5979d;
        messageInfo.b(i11, j11 != -9223372036854775807L ? j11 - 1 : LocationRequestCompat.PASSIVE_INTERVAL, obj);
    }

    private static boolean v0(d pendingMessageInfo, u1 newTimeline, u1 previousTimeline, int repeatMode, boolean shuffleModeEnabled, u1.c window, u1.b period) {
        Object obj = pendingMessageInfo.f5208d;
        if (obj == null) {
            Pair<Object, Long> pairY0 = y0(newTimeline, new h(pendingMessageInfo.f5205a.g(), pendingMessageInfo.f5205a.i(), pendingMessageInfo.f5205a.e() == Long.MIN_VALUE ? -9223372036854775807L : i.d(pendingMessageInfo.f5205a.e())), false, repeatMode, shuffleModeEnabled, window, period);
            if (pairY0 == null) {
                return false;
            }
            pendingMessageInfo.b(newTimeline.b(pairY0.first), ((Long) pairY0.second).longValue(), pairY0.first);
            if (pendingMessageInfo.f5205a.e() == Long.MIN_VALUE) {
                u0(newTimeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int iB = newTimeline.b(obj);
        if (iB == -1) {
            return false;
        }
        if (pendingMessageInfo.f5205a.e() == Long.MIN_VALUE) {
            u0(newTimeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.f5206b = iB;
        previousTimeline.h(pendingMessageInfo.f5208d, period);
        if (period.f5981f && previousTimeline.n(period.f5978c, window).f6001o == previousTimeline.b(pendingMessageInfo.f5208d)) {
            Pair<Object, Long> pairJ = newTimeline.j(window, period, newTimeline.h(pendingMessageInfo.f5208d, period).f5978c, pendingMessageInfo.f5207c + period.n());
            pendingMessageInfo.b(newTimeline.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    private ImmutableList<Metadata> w(com.google.android.exoplayer2.trackselection.b[] trackSelections) {
        ImmutableList.a aVar = new ImmutableList.a();
        boolean z11 = false;
        for (com.google.android.exoplayer2.trackselection.b bVar : trackSelections) {
            if (bVar != null) {
                Metadata metadata = bVar.o(0).f4035o;
                if (metadata == null) {
                    aVar.a(new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.a(metadata);
                    z11 = true;
                }
            }
        }
        return z11 ? aVar.k() : ImmutableList.of();
    }

    private void w0(u1 newTimeline, u1 previousTimeline) {
        if (newTimeline.q() && previousTimeline.q()) {
            return;
        }
        for (int size = this.f5188v.size() - 1; size >= 0; size--) {
            if (!v0(this.f5188v.get(size), newTimeline, previousTimeline, this.Y, this.Z, this.f5181o, this.f5182p)) {
                this.f5188v.get(size).f5205a.k(false);
                this.f5188v.remove(size);
            }
        }
        Collections.sort(this.f5188v);
    }

    private long x() {
        g1 g1Var = this.I;
        return z(g1Var.f4650a, g1Var.f4651b.f74330a, g1Var.f4668s);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.s0.g x0(com.google.android.exoplayer2.u1 r30, com.google.android.exoplayer2.g1 r31, @androidx.annotation.Nullable com.google.android.exoplayer2.s0.h r32, com.google.android.exoplayer2.c1 r33, int r34, boolean r35, com.google.android.exoplayer2.u1.c r36, com.google.android.exoplayer2.u1.b r37) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.s0.x0(com.google.android.exoplayer2.u1, com.google.android.exoplayer2.g1, com.google.android.exoplayer2.s0$h, com.google.android.exoplayer2.c1, int, boolean, com.google.android.exoplayer2.u1$c, com.google.android.exoplayer2.u1$b):com.google.android.exoplayer2.s0$g");
    }

    private static Format[] y(com.google.android.exoplayer2.trackselection.b newSelection) {
        int length = newSelection != null ? newSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i11 = 0; i11 < length; i11++) {
            formatArr[i11] = newSelection.o(i11);
        }
        return formatArr;
    }

    @Nullable
    private static Pair<Object, Long> y0(u1 timeline, h seekPosition, boolean trySubsequentPeriods, int repeatMode, boolean shuffleModeEnabled, u1.c window, u1.b period) {
        Pair<Object, Long> pairJ;
        Object objZ0;
        u1 u1Var = seekPosition.f5222a;
        if (timeline.q()) {
            return null;
        }
        u1 u1Var2 = u1Var.q() ? timeline : u1Var;
        try {
            pairJ = u1Var2.j(window, period, seekPosition.f5223b, seekPosition.f5224c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(u1Var2)) {
            return pairJ;
        }
        if (timeline.b(pairJ.first) != -1) {
            return (u1Var2.h(pairJ.first, period).f5981f && u1Var2.n(period.f5978c, window).f6001o == u1Var2.b(pairJ.first)) ? timeline.j(window, period, timeline.h(pairJ.first, period).f5978c, seekPosition.f5224c) : pairJ;
        }
        if (trySubsequentPeriods && (objZ0 = z0(window, period, repeatMode, shuffleModeEnabled, pairJ.first, u1Var2, timeline)) != null) {
            return timeline.j(window, period, timeline.h(objZ0, period).f5978c, -9223372036854775807L);
        }
        return null;
    }

    private long z(u1 timeline, Object periodUid, long periodPositionUs) {
        timeline.n(timeline.h(periodUid, this.f5182p).f5978c, this.f5181o);
        u1.c cVar = this.f5181o;
        if (cVar.f5992f != -9223372036854775807L && cVar.f()) {
            u1.c cVar2 = this.f5181o;
            if (cVar2.f5995i) {
                return i.d(cVar2.a() - this.f5181o.f5992f) - (periodPositionUs + this.f5182p.n());
            }
        }
        return -9223372036854775807L;
    }

    @Nullable
    static Object z0(u1.c window, u1.b period, int repeatMode, boolean shuffleModeEnabled, Object oldPeriodUid, u1 oldTimeline, u1 newTimeline) {
        int iB = oldTimeline.b(oldPeriodUid);
        int i11 = oldTimeline.i();
        int iD = iB;
        int iB2 = -1;
        for (int i12 = 0; i12 < i11 && iB2 == -1; i12++) {
            iD = oldTimeline.d(iD, period, window, repeatMode, shuffleModeEnabled);
            if (iD == -1) {
                break;
            }
            iB2 = newTimeline.b(oldTimeline.m(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return newTimeline.m(iB2);
    }

    public void B0(u1 timeline, int windowIndex, long positionUs) {
        this.f5177g.c(3, new h(timeline, windowIndex, positionUs)).a();
    }

    public Looper C() {
        return this.f5180k;
    }

    public void N0(List<f1.c> mediaSources, int windowIndex, long positionUs, com.google.android.exoplayer2.source.x shuffleOrder) {
        this.f5177g.c(17, new b(mediaSources, shuffleOrder, windowIndex, positionUs, null)).a();
    }

    public void Q0(boolean z11, int i11) {
        this.f5177g.e(1, z11 ? 1 : 0, i11).a();
    }

    public void S0(h1 playbackParameters) {
        this.f5177g.c(4, playbackParameters).a();
    }

    public void U0(int repeatMode) {
        this.f5177g.e(11, repeatMode, 0).a();
    }

    public void W0(q1 seekParameters) {
        this.f5177g.c(5, seekParameters).a();
    }

    public void Y0(boolean z11) {
        this.f5177g.e(12, z11 ? 1 : 0, 0).a();
    }

    @Override // r3.h.a
    public void a() {
        this.f5177g.i(10);
    }

    @Override // com.google.android.exoplayer2.n.a
    public void c(h1 newPlaybackParameters) {
        this.f5177g.c(16, newPlaybackParameters).a();
    }

    @Override // com.google.android.exoplayer2.f1.d
    public void d() {
        this.f5177g.i(22);
    }

    @Override // com.google.android.exoplayer2.j1.a
    public synchronized void e(j1 message) {
        if (!this.M && this.f5178i.isAlive()) {
            this.f5177g.c(14, message).a();
            return;
        }
        com.google.android.exoplayer2.util.s.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        message.k(false);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) throws Throwable {
        int i11;
        z0 z0VarQ;
        try {
            switch (msg.what) {
                case 0:
                    k0();
                    break;
                case 1:
                    R0(msg.arg1 != 0, msg.arg2, true, 1);
                    break;
                case 2:
                    q();
                    break;
                case 3:
                    D0((h) msg.obj);
                    break;
                case 4:
                    T0((h1) msg.obj);
                    break;
                case 5:
                    X0((q1) msg.obj);
                    break;
                case 6:
                    j1(false, true);
                    break;
                case 7:
                    m0();
                    return true;
                case 8:
                    J((com.google.android.exoplayer2.source.j) msg.obj);
                    break;
                case 9:
                    F((com.google.android.exoplayer2.source.j) msg.obj);
                    break;
                case 10:
                    q0();
                    break;
                case 11:
                    V0(msg.arg1);
                    break;
                case 12:
                    Z0(msg.arg1 != 0);
                    break;
                case 13:
                    L0(msg.arg1 != 0, (AtomicBoolean) msg.obj);
                    break;
                case 14:
                    G0((j1) msg.obj);
                    break;
                case 15:
                    I0((j1) msg.obj);
                    break;
                case 16:
                    L((h1) msg.obj, false);
                    break;
                case 17:
                    M0((b) msg.obj);
                    break;
                case 18:
                    k((b) msg.obj, msg.arg1);
                    break;
                case 19:
                    e0((c) msg.obj);
                    break;
                case 20:
                    n0(msg.arg1, msg.arg2, (com.google.android.exoplayer2.source.x) msg.obj);
                    break;
                case 21:
                    a1((com.google.android.exoplayer2.source.x) msg.obj);
                    break;
                case 22:
                    d0();
                    break;
                case 23:
                    P0(msg.arg1 != 0);
                    break;
                case 24:
                    O0(msg.arg1 == 1);
                    break;
                case 25:
                    l();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e11) {
            e = e11;
            if (e.type == 1 && (z0VarQ = this.f5193y.q()) != null) {
                e = e.copyWithMediaPeriodId(z0VarQ.f6978f.f4076a);
            }
            if (e.isRecoverable && this.V1 == null) {
                com.google.android.exoplayer2.util.s.i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.V1 = e;
                com.google.android.exoplayer2.util.n nVar = this.f5177g;
                nVar.f(nVar.c(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.V1;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.V1;
                }
                com.google.android.exoplayer2.util.s.d("ExoPlayerImplInternal", "Playback error", e);
                j1(true, false);
                this.I = this.I.f(e);
            }
        } catch (ParserException e12) {
            int i12 = e12.dataType;
            if (i12 == 1) {
                i11 = e12.contentIsMalformed ? PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED : PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED;
            } else {
                if (i12 == 4) {
                    i11 = e12.contentIsMalformed ? PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED : PlaybackException.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED;
                }
                G(e12, i);
            }
            i = i11;
            G(e12, i);
        } catch (DrmSession.DrmSessionException e13) {
            G(e13, e13.errorCode);
        } catch (BehindLiveWindowException e14) {
            G(e14, 1002);
        } catch (DataSourceException e15) {
            G(e15, e15.reason);
        } catch (IOException e16) {
            G(e16, PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
        } catch (RuntimeException e17) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e17, ((e17 instanceof IllegalStateException) || (e17 instanceof IllegalArgumentException)) ? 1004 : 1000);
            com.google.android.exoplayer2.util.s.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            j1(true, false);
            this.I = this.I.f(exoPlaybackExceptionCreateForUnexpected);
        }
        W();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void m(com.google.android.exoplayer2.source.j source) {
        this.f5177g.c(9, source).a();
    }

    public void i1() {
        this.f5177g.a(6).a();
    }

    public void j0() {
        this.f5177g.a(0).a();
    }

    public synchronized boolean l0() {
        if (!this.M && this.f5178i.isAlive()) {
            this.f5177g.i(7);
            r1(new com.google.common.base.q() { // from class: com.google.android.exoplayer2.q0
                @Override // com.google.common.base.q
                public final Object get() {
                    return this.f5101a.T();
                }
            }, this.B);
            return this.M;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.j.a
    public void o(com.google.android.exoplayer2.source.j source) {
        this.f5177g.c(8, source).a();
    }

    public void o0(int fromIndex, int toIndex, com.google.android.exoplayer2.source.x shuffleOrder) {
        this.f5177g.g(20, fromIndex, toIndex, shuffleOrder).a();
    }

    public void v(long setForegroundModeTimeoutMs) {
        this.f5172b2 = setForegroundModeTimeoutMs;
    }
}
