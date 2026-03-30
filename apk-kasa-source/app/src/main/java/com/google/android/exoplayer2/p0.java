package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.r;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ExoPlayerImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class p0 extends f implements q {
    private q1 A;
    private com.google.android.exoplayer2.source.x B;
    private boolean C;
    private i1.b D;
    private y0 E;
    private y0 F;
    private g1 G;
    private int H;
    private int I;
    private long J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r3.i f5074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i1.b f5075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m1[] f5076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r3.h f5077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.n f5078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s0.f f5079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s0 f5080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.r<i1.c> f5081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArraySet<q.a> f5082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u1.b f5083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<a> f5084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f5085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d3.q f5086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final h2.h1 f5087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Looper f5088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final s3.d f5089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f5090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f5091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f5092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5093u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5094v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5095w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5097y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f5098z;

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class a implements d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f5099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u1 f5100b;

        public a(Object uid, u1 timeline) {
            this.f5099a = uid;
            this.f5100b = timeline;
        }

        @Override // com.google.android.exoplayer2.d1
        public u1 a() {
            return this.f5100b;
        }

        @Override // com.google.android.exoplayer2.d1
        public Object getUid() {
            return this.f5099a;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public p0(m1[] renderers, r3.h trackSelector, d3.q mediaSourceFactory, w0 loadControl, s3.d bandwidthMeter, @Nullable h2.h1 analyticsCollector, boolean useLazyPreparation, q1 seekParameters, long seekBackIncrementMs, long seekForwardIncrementMs, v0 livePlaybackSpeedControl, long releaseTimeoutMs, boolean pauseAtEndOfMediaItems, com.google.android.exoplayer2.util.c clock, Looper applicationLooper, @Nullable i1 wrappingPlayer, i1.b additionalPermanentAvailableCommands) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = com.google.android.exoplayer2.util.s0.f6673e;
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb2.append("Init ");
        sb2.append(hexString);
        sb2.append(" [");
        sb2.append("ExoPlayerLib/2.15.0");
        sb2.append("] [");
        sb2.append(str);
        sb2.append("]");
        com.google.android.exoplayer2.util.s.f("ExoPlayerImpl", sb2.toString());
        com.google.android.exoplayer2.util.a.g(renderers.length > 0);
        this.f5076d = (m1[]) com.google.android.exoplayer2.util.a.e(renderers);
        this.f5077e = (r3.h) com.google.android.exoplayer2.util.a.e(trackSelector);
        this.f5086n = mediaSourceFactory;
        this.f5089q = bandwidthMeter;
        this.f5087o = analyticsCollector;
        this.f5085m = useLazyPreparation;
        this.A = seekParameters;
        this.f5090r = seekBackIncrementMs;
        this.f5091s = seekForwardIncrementMs;
        this.C = pauseAtEndOfMediaItems;
        this.f5088p = applicationLooper;
        this.f5092t = clock;
        this.f5093u = 0;
        final i1 i1Var = wrappingPlayer != null ? wrappingPlayer : this;
        this.f5081i = new com.google.android.exoplayer2.util.r<>(applicationLooper, clock, new r.b() { // from class: com.google.android.exoplayer2.d0
            @Override // com.google.android.exoplayer2.util.r.b
            public final void a(Object obj, com.google.android.exoplayer2.util.l lVar) {
                p0.i1(i1Var, (i1.c) obj, lVar);
            }
        });
        this.f5082j = new CopyOnWriteArraySet<>();
        this.f5084l = new ArrayList();
        this.B = new x.a(0);
        r3.i iVar = new r3.i(new o1[renderers.length], new com.google.android.exoplayer2.trackselection.b[renderers.length], null);
        this.f5074b = iVar;
        this.f5083k = new u1.b();
        i1.b bVarE = new i1.b.a().c(1, 2, 12, 13, 14, 15, 16, 17, 18, 19).b(additionalPermanentAvailableCommands).e();
        this.f5075c = bVarE;
        this.D = new i1.b.a().b(bVarE).a(3).a(9).e();
        y0 y0Var = y0.E;
        this.E = y0Var;
        this.F = y0Var;
        this.H = -1;
        this.f5078f = clock.c(applicationLooper, null);
        s0.f fVar = new s0.f() { // from class: com.google.android.exoplayer2.e0
            @Override // com.google.android.exoplayer2.s0.f
            public final void a(s0.e eVar) {
                this.f4577a.k1(eVar);
            }
        };
        this.f5079g = fVar;
        this.G = g1.k(iVar);
        if (analyticsCollector != null) {
            analyticsCollector.M2(i1Var, applicationLooper);
            V(analyticsCollector);
            bandwidthMeter.h(new Handler(applicationLooper), analyticsCollector);
        }
        this.f5080h = new s0(renderers, trackSelector, iVar, loadControl, bandwidthMeter, this.f5093u, this.f5094v, analyticsCollector, seekParameters, livePlaybackSpeedControl, releaseTimeoutMs, pauseAtEndOfMediaItems, applicationLooper, clock, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A1(g1 g1Var, i1.c cVar) {
        cVar.o(g1Var.f4662m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B1(g1 g1Var, i1.c cVar) {
        cVar.n(h1(g1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C1(g1 g1Var, i1.c cVar) {
        cVar.c(g1Var.f4663n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D1(g1 g1Var, int i11, i1.c cVar) {
        cVar.f(g1Var.f4650a, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E1(int i11, i1.f fVar, i1.f fVar2, i1.c cVar) {
        cVar.c0(i11);
        cVar.e(fVar, fVar2, i11);
    }

    private g1 F1(g1 playbackInfo, u1 timeline, @Nullable Pair<Object, Long> periodPosition) {
        com.google.android.exoplayer2.util.a.a(timeline.q() || periodPosition != null);
        u1 u1Var = playbackInfo.f4650a;
        g1 g1VarJ = playbackInfo.j(timeline);
        if (timeline.q()) {
            k.a aVarL = g1.l();
            long jD = i.d(this.J);
            g1 g1VarB = g1VarJ.c(aVarL, jD, jD, jD, 0L, TrackGroupArray.f5268d, this.f5074b, ImmutableList.of()).b(aVarL);
            g1VarB.f4666q = g1VarB.f4668s;
            return g1VarB;
        }
        Object obj = g1VarJ.f4651b.f74330a;
        boolean z11 = !obj.equals(((Pair) com.google.android.exoplayer2.util.s0.j(periodPosition)).first);
        k.a aVar = z11 ? new k.a(periodPosition.first) : g1VarJ.f4651b;
        long jLongValue = ((Long) periodPosition.second).longValue();
        long jD2 = i.d(U());
        if (!u1Var.q()) {
            jD2 -= u1Var.h(obj, this.f5083k).n();
        }
        if (z11 || jLongValue < jD2) {
            com.google.android.exoplayer2.util.a.g(!aVar.b());
            g1 g1VarB2 = g1VarJ.c(aVar, jLongValue, jLongValue, jLongValue, 0L, z11 ? TrackGroupArray.f5268d : g1VarJ.f4657h, z11 ? this.f5074b : g1VarJ.f4658i, z11 ? ImmutableList.of() : g1VarJ.f4659j).b(aVar);
            g1VarB2.f4666q = jLongValue;
            return g1VarB2;
        }
        if (jLongValue == jD2) {
            int iB = timeline.b(g1VarJ.f4660k.f74330a);
            if (iB == -1 || timeline.f(iB, this.f5083k).f5978c != timeline.h(aVar.f74330a, this.f5083k).f5978c) {
                timeline.h(aVar.f74330a, this.f5083k);
                long jB = aVar.b() ? this.f5083k.b(aVar.f74331b, aVar.f74332c) : this.f5083k.f5979d;
                g1VarJ = g1VarJ.c(aVar, g1VarJ.f4668s, g1VarJ.f4668s, g1VarJ.f4653d, jB - g1VarJ.f4668s, g1VarJ.f4657h, g1VarJ.f4658i, g1VarJ.f4659j).b(aVar);
                g1VarJ.f4666q = jB;
            }
        } else {
            com.google.android.exoplayer2.util.a.g(!aVar.b());
            long jMax = Math.max(0L, g1VarJ.f4667r - (jLongValue - jD2));
            long j11 = g1VarJ.f4666q;
            if (g1VarJ.f4660k.equals(g1VarJ.f4651b)) {
                j11 = jLongValue + jMax;
            }
            g1VarJ = g1VarJ.c(aVar, jLongValue, jLongValue, jLongValue, jMax, g1VarJ.f4657h, g1VarJ.f4658i, g1VarJ.f4659j);
            g1VarJ.f4666q = j11;
        }
        return g1VarJ;
    }

    private long H1(u1 timeline, k.a periodId, long positionUs) {
        timeline.h(periodId.f74330a, this.f5083k);
        return positionUs + this.f5083k.n();
    }

    private g1 J1(int fromIndex, int toIndex) {
        boolean z11 = false;
        com.google.android.exoplayer2.util.a.a(fromIndex >= 0 && toIndex >= fromIndex && toIndex <= this.f5084l.size());
        int iG = G();
        u1 u1VarL = L();
        int size = this.f5084l.size();
        this.f5095w++;
        K1(fromIndex, toIndex);
        u1 u1VarS0 = S0();
        g1 g1VarF1 = F1(this.G, u1VarS0, b1(u1VarL, u1VarS0));
        int i11 = g1VarF1.f4654e;
        if (i11 != 1 && i11 != 4 && fromIndex < toIndex && toIndex == size && iG >= g1VarF1.f4650a.p()) {
            z11 = true;
        }
        if (z11) {
            g1VarF1 = g1VarF1.h(4);
        }
        this.f5080h.o0(fromIndex, toIndex, this.B);
        return g1VarF1;
    }

    private void K1(int fromIndex, int toIndexExclusive) {
        for (int i11 = toIndexExclusive - 1; i11 >= fromIndex; i11--) {
            this.f5084l.remove(i11);
        }
        this.B = this.B.f(fromIndex, toIndexExclusive);
    }

    private void N1(List<com.google.android.exoplayer2.source.k> mediaSources, int startWindowIndex, long startPositionMs, boolean resetToDefaultPosition) {
        int iA;
        long j11;
        int iA1 = a1();
        long currentPosition = getCurrentPosition();
        this.f5095w++;
        if (!this.f5084l.isEmpty()) {
            K1(0, this.f5084l.size());
        }
        List<f1.c> listR0 = R0(0, mediaSources);
        u1 u1VarS0 = S0();
        if (!u1VarS0.q() && startWindowIndex >= u1VarS0.p()) {
            throw new IllegalSeekPositionException(u1VarS0, startWindowIndex, startPositionMs);
        }
        if (resetToDefaultPosition) {
            j11 = -9223372036854775807L;
            iA = u1VarS0.a(this.f5094v);
        } else if (startWindowIndex == -1) {
            iA = iA1;
            j11 = currentPosition;
        } else {
            iA = startWindowIndex;
            j11 = startPositionMs;
        }
        g1 g1VarF1 = F1(this.G, u1VarS0, c1(u1VarS0, iA, j11));
        int i11 = g1VarF1.f4654e;
        if (iA != -1 && i11 != 1) {
            i11 = (u1VarS0.q() || iA >= u1VarS0.p()) ? 4 : 2;
        }
        g1 g1VarH = g1VarF1.h(i11);
        this.f5080h.N0(listR0, iA, i.d(j11), this.B);
        S1(g1VarH, 0, 1, false, (this.G.f4651b.f74330a.equals(g1VarH.f4651b.f74330a) || this.G.f4650a.q()) ? false : true, 4, Z0(g1VarH), -1);
    }

    private List<f1.c> R0(int index, List<com.google.android.exoplayer2.source.k> mediaSources) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < mediaSources.size(); i11++) {
            f1.c cVar = new f1.c(mediaSources.get(i11), this.f5085m);
            arrayList.add(cVar);
            this.f5084l.add(i11 + index, new a(cVar.f4632b, cVar.f4631a.O()));
        }
        this.B = this.B.g(index, arrayList.size());
        return arrayList;
    }

    private void R1() {
        i1.b bVar = this.D;
        i1.b bVarE0 = e0(this.f5075c);
        this.D = bVarE0;
        if (bVarE0.equals(bVar)) {
            return;
        }
        this.f5081i.h(14, new r.a() { // from class: com.google.android.exoplayer2.g0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                this.f4648a.p1((i1.c) obj);
            }
        });
    }

    private u1 S0() {
        return new k1(this.f5084l, this.B);
    }

    private void S1(final g1 playbackInfo, final int timelineChangeReason, final int playWhenReadyChangeReason, boolean seekProcessed, boolean positionDiscontinuity, final int positionDiscontinuityReason, long discontinuityWindowStartPositionUs, int oldMaskingWindowIndex) {
        g1 g1Var = this.G;
        this.G = playbackInfo;
        Pair<Boolean, Integer> pairV0 = V0(playbackInfo, g1Var, positionDiscontinuity, positionDiscontinuityReason, !g1Var.f4650a.equals(playbackInfo.f4650a));
        boolean zBooleanValue = ((Boolean) pairV0.first).booleanValue();
        final int iIntValue = ((Integer) pairV0.second).intValue();
        y0 y0VarF = this.E;
        if (zBooleanValue) {
            x0Var = playbackInfo.f4650a.q() ? null : playbackInfo.f4650a.n(playbackInfo.f4650a.h(playbackInfo.f4651b.f74330a, this.f5083k).f5978c, this.f4610a).f5989c;
            y0VarF = x0Var != null ? x0Var.f6855d : y0.E;
        }
        if (!g1Var.f4659j.equals(playbackInfo.f4659j)) {
            y0VarF = y0VarF.a().I(playbackInfo.f4659j).F();
        }
        boolean z11 = !y0VarF.equals(this.E);
        this.E = y0VarF;
        if (!g1Var.f4650a.equals(playbackInfo.f4650a)) {
            this.f5081i.h(0, new r.a() { // from class: com.google.android.exoplayer2.c0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.D1(playbackInfo, timelineChangeReason, (i1.c) obj);
                }
            });
        }
        if (positionDiscontinuity) {
            final i1.f fVarE1 = e1(positionDiscontinuityReason, g1Var, oldMaskingWindowIndex);
            final i1.f fVarD1 = d1(discontinuityWindowStartPositionUs);
            this.f5081i.h(12, new r.a() { // from class: com.google.android.exoplayer2.n0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.E1(positionDiscontinuityReason, fVarE1, fVarD1, (i1.c) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f5081i.h(1, new r.a() { // from class: com.google.android.exoplayer2.o0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    ((i1.c) obj).y(x0Var, iIntValue);
                }
            });
        }
        if (g1Var.f4655f != playbackInfo.f4655f) {
            this.f5081i.h(11, new r.a() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.r1(playbackInfo, (i1.c) obj);
                }
            });
            if (playbackInfo.f4655f != null) {
                this.f5081i.h(11, new r.a() { // from class: com.google.android.exoplayer2.t
                    @Override // com.google.android.exoplayer2.util.r.a
                    public final void invoke(Object obj) {
                        p0.s1(playbackInfo, (i1.c) obj);
                    }
                });
            }
        }
        r3.i iVar = g1Var.f4658i;
        r3.i iVar2 = playbackInfo.f4658i;
        if (iVar != iVar2) {
            this.f5077e.d(iVar2.f87629d);
            final r3.g gVar = new r3.g(playbackInfo.f4658i.f87628c);
            this.f5081i.h(2, new r.a() { // from class: com.google.android.exoplayer2.u
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.t1(playbackInfo, gVar, (i1.c) obj);
                }
            });
        }
        if (!g1Var.f4659j.equals(playbackInfo.f4659j)) {
            this.f5081i.h(3, new r.a() { // from class: com.google.android.exoplayer2.v
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.u1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (z11) {
            final y0 y0Var = this.E;
            this.f5081i.h(15, new r.a() { // from class: com.google.android.exoplayer2.w
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    ((i1.c) obj).g(y0Var);
                }
            });
        }
        if (g1Var.f4656g != playbackInfo.f4656g) {
            this.f5081i.h(4, new r.a() { // from class: com.google.android.exoplayer2.x
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.w1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (g1Var.f4654e != playbackInfo.f4654e || g1Var.f4661l != playbackInfo.f4661l) {
            this.f5081i.h(-1, new r.a() { // from class: com.google.android.exoplayer2.y
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.x1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (g1Var.f4654e != playbackInfo.f4654e) {
            this.f5081i.h(5, new r.a() { // from class: com.google.android.exoplayer2.h0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.y1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (g1Var.f4661l != playbackInfo.f4661l) {
            this.f5081i.h(6, new r.a() { // from class: com.google.android.exoplayer2.i0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.z1(playbackInfo, playWhenReadyChangeReason, (i1.c) obj);
                }
            });
        }
        if (g1Var.f4662m != playbackInfo.f4662m) {
            this.f5081i.h(7, new r.a() { // from class: com.google.android.exoplayer2.j0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.A1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (h1(g1Var) != h1(playbackInfo)) {
            this.f5081i.h(8, new r.a() { // from class: com.google.android.exoplayer2.k0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.B1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (!g1Var.f4663n.equals(playbackInfo.f4663n)) {
            this.f5081i.h(13, new r.a() { // from class: com.google.android.exoplayer2.l0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.C1(playbackInfo, (i1.c) obj);
                }
            });
        }
        if (seekProcessed) {
            this.f5081i.h(-1, new r.a() { // from class: com.google.android.exoplayer2.m0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    ((i1.c) obj).J();
                }
            });
        }
        R1();
        this.f5081i.e();
        if (g1Var.f4664o != playbackInfo.f4664o) {
            Iterator<q.a> it = this.f5082j.iterator();
            while (it.hasNext()) {
                it.next().R(playbackInfo.f4664o);
            }
        }
        if (g1Var.f4665p != playbackInfo.f4665p) {
            Iterator<q.a> it2 = this.f5082j.iterator();
            while (it2.hasNext()) {
                it2.next().F(playbackInfo.f4665p);
            }
        }
    }

    private List<com.google.android.exoplayer2.source.k> T0(List<x0> mediaItems) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < mediaItems.size(); i11++) {
            arrayList.add(this.f5086n.a(mediaItems.get(i11)));
        }
        return arrayList;
    }

    private Pair<Boolean, Integer> V0(g1 playbackInfo, g1 oldPlaybackInfo, boolean positionDiscontinuity, int positionDiscontinuityReason, boolean timelineChanged) {
        u1 u1Var = oldPlaybackInfo.f4650a;
        u1 u1Var2 = playbackInfo.f4650a;
        if (u1Var2.q() && u1Var.q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (u1Var2.q() != u1Var.q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (u1Var.n(u1Var.h(oldPlaybackInfo.f4651b.f74330a, this.f5083k).f5978c, this.f4610a).f5987a.equals(u1Var2.n(u1Var2.h(playbackInfo.f4651b.f74330a, this.f5083k).f5978c, this.f4610a).f5987a)) {
            return (positionDiscontinuity && positionDiscontinuityReason == 0 && oldPlaybackInfo.f4651b.f74333d < playbackInfo.f4651b.f74333d) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
        }
        if (positionDiscontinuity && positionDiscontinuityReason == 0) {
            i11 = 1;
        } else if (positionDiscontinuity && positionDiscontinuityReason == 1) {
            i11 = 2;
        } else if (!timelineChanged) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i11));
    }

    private long Z0(g1 playbackInfo) {
        return playbackInfo.f4650a.q() ? i.d(this.J) : playbackInfo.f4651b.b() ? playbackInfo.f4668s : H1(playbackInfo.f4650a, playbackInfo.f4651b, playbackInfo.f4668s);
    }

    private int a1() {
        if (this.G.f4650a.q()) {
            return this.H;
        }
        g1 g1Var = this.G;
        return g1Var.f4650a.h(g1Var.f4651b.f74330a, this.f5083k).f5978c;
    }

    @Nullable
    private Pair<Object, Long> b1(u1 oldTimeline, u1 newTimeline) {
        long jU = U();
        if (oldTimeline.q() || newTimeline.q()) {
            boolean z11 = !oldTimeline.q() && newTimeline.q();
            int iA1 = z11 ? -1 : a1();
            if (z11) {
                jU = -9223372036854775807L;
            }
            return c1(newTimeline, iA1, jU);
        }
        Pair<Object, Long> pairJ = oldTimeline.j(this.f4610a, this.f5083k, G(), i.d(jU));
        Object obj = ((Pair) com.google.android.exoplayer2.util.s0.j(pairJ)).first;
        if (newTimeline.b(obj) != -1) {
            return pairJ;
        }
        Object objZ0 = s0.z0(this.f4610a, this.f5083k, this.f5093u, this.f5094v, obj, oldTimeline, newTimeline);
        if (objZ0 == null) {
            return c1(newTimeline, -1, -9223372036854775807L);
        }
        newTimeline.h(objZ0, this.f5083k);
        int i11 = this.f5083k.f5978c;
        return c1(newTimeline, i11, newTimeline.n(i11, this.f4610a).b());
    }

    @Nullable
    private Pair<Object, Long> c1(u1 timeline, int windowIndex, long windowPositionMs) {
        if (timeline.q()) {
            this.H = windowIndex;
            if (windowPositionMs == -9223372036854775807L) {
                windowPositionMs = 0;
            }
            this.J = windowPositionMs;
            this.I = 0;
            return null;
        }
        if (windowIndex == -1 || windowIndex >= timeline.p()) {
            windowIndex = timeline.a(this.f5094v);
            windowPositionMs = timeline.n(windowIndex, this.f4610a).b();
        }
        return timeline.j(this.f4610a, this.f5083k, windowIndex, i.d(windowPositionMs));
    }

    private i1.f d1(long discontinuityWindowStartPositionUs) {
        Object obj;
        int iB;
        Object obj2;
        int iG = G();
        if (this.G.f4650a.q()) {
            obj = null;
            iB = -1;
            obj2 = null;
        } else {
            g1 g1Var = this.G;
            Object obj3 = g1Var.f4651b.f74330a;
            g1Var.f4650a.h(obj3, this.f5083k);
            iB = this.G.f4650a.b(obj3);
            obj = obj3;
            obj2 = this.G.f4650a.n(iG, this.f4610a).f5987a;
        }
        long jE = i.e(discontinuityWindowStartPositionUs);
        long jE2 = this.G.f4651b.b() ? i.e(f1(this.G)) : jE;
        k.a aVar = this.G.f4651b;
        return new i1.f(obj2, iG, obj, iB, jE, jE2, aVar.f74331b, aVar.f74332c);
    }

    private i1.f e1(int positionDiscontinuityReason, g1 oldPlaybackInfo, int oldMaskingWindowIndex) {
        int i11;
        Object obj;
        Object obj2;
        int iB;
        long jF1;
        long jF12;
        u1.b bVar = new u1.b();
        if (oldPlaybackInfo.f4650a.q()) {
            i11 = oldMaskingWindowIndex;
            obj = null;
            obj2 = null;
            iB = -1;
        } else {
            Object obj3 = oldPlaybackInfo.f4651b.f74330a;
            oldPlaybackInfo.f4650a.h(obj3, bVar);
            int i12 = bVar.f5978c;
            obj2 = obj3;
            iB = oldPlaybackInfo.f4650a.b(obj3);
            obj = oldPlaybackInfo.f4650a.n(i12, this.f4610a).f5987a;
            i11 = i12;
        }
        if (positionDiscontinuityReason == 0) {
            jF1 = bVar.f5980e + bVar.f5979d;
            if (oldPlaybackInfo.f4651b.b()) {
                k.a aVar = oldPlaybackInfo.f4651b;
                jF1 = bVar.b(aVar.f74331b, aVar.f74332c);
                jF12 = f1(oldPlaybackInfo);
            } else {
                if (oldPlaybackInfo.f4651b.f74334e != -1 && this.G.f4651b.b()) {
                    jF1 = f1(this.G);
                }
                jF12 = jF1;
            }
        } else if (oldPlaybackInfo.f4651b.b()) {
            jF1 = oldPlaybackInfo.f4668s;
            jF12 = f1(oldPlaybackInfo);
        } else {
            jF1 = bVar.f5980e + oldPlaybackInfo.f4668s;
            jF12 = jF1;
        }
        long jE = i.e(jF1);
        long jE2 = i.e(jF12);
        k.a aVar2 = oldPlaybackInfo.f4651b;
        return new i1.f(obj, i11, obj2, iB, jE, jE2, aVar2.f74331b, aVar2.f74332c);
    }

    private static long f1(g1 playbackInfo) {
        u1.c cVar = new u1.c();
        u1.b bVar = new u1.b();
        playbackInfo.f4650a.h(playbackInfo.f4651b.f74330a, bVar);
        return playbackInfo.f4652c == -9223372036854775807L ? playbackInfo.f4650a.n(bVar.f5978c, cVar).c() : bVar.n() + playbackInfo.f4652c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public void j1(s0.e playbackInfoUpdate) {
        long j11;
        boolean z11;
        long jH1;
        int i11 = this.f5095w - playbackInfoUpdate.f5211c;
        this.f5095w = i11;
        boolean z12 = true;
        if (playbackInfoUpdate.f5212d) {
            this.f5096x = playbackInfoUpdate.f5213e;
            this.f5097y = true;
        }
        if (playbackInfoUpdate.f5214f) {
            this.f5098z = playbackInfoUpdate.f5215g;
        }
        if (i11 == 0) {
            u1 u1Var = playbackInfoUpdate.f5210b.f4650a;
            if (!this.G.f4650a.q() && u1Var.q()) {
                this.H = -1;
                this.J = 0L;
                this.I = 0;
            }
            if (!u1Var.q()) {
                List<u1> listE = ((k1) u1Var).E();
                com.google.android.exoplayer2.util.a.g(listE.size() == this.f5084l.size());
                for (int i12 = 0; i12 < listE.size(); i12++) {
                    this.f5084l.get(i12).f5100b = listE.get(i12);
                }
            }
            if (this.f5097y) {
                if (playbackInfoUpdate.f5210b.f4651b.equals(this.G.f4651b) && playbackInfoUpdate.f5210b.f4653d == this.G.f4668s) {
                    z12 = false;
                }
                if (z12) {
                    if (u1Var.q() || playbackInfoUpdate.f5210b.f4651b.b()) {
                        jH1 = playbackInfoUpdate.f5210b.f4653d;
                    } else {
                        g1 g1Var = playbackInfoUpdate.f5210b;
                        jH1 = H1(u1Var, g1Var.f4651b, g1Var.f4653d);
                    }
                    j11 = jH1;
                } else {
                    j11 = -9223372036854775807L;
                }
                z11 = z12;
            } else {
                j11 = -9223372036854775807L;
                z11 = false;
            }
            this.f5097y = false;
            S1(playbackInfoUpdate.f5210b, 1, this.f5098z, false, z11, this.f5096x, j11, -1);
        }
    }

    private static boolean h1(g1 playbackInfo) {
        return playbackInfo.f4654e == 3 && playbackInfo.f4661l && playbackInfo.f4662m == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i1(i1 i1Var, i1.c cVar, com.google.android.exoplayer2.util.l lVar) {
        cVar.x(i1Var, new i1.d(lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(final s0.e eVar) {
        this.f5078f.h(new Runnable() { // from class: com.google.android.exoplayer2.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f4611a.j1(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(i1.c cVar) {
        cVar.g(this.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m1(i1.c cVar) {
        cVar.k(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(i1.c cVar) {
        cVar.p(this.D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r1(g1 g1Var, i1.c cVar) {
        cVar.j(g1Var.f4655f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s1(g1 g1Var, i1.c cVar) {
        cVar.k(g1Var.f4655f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t1(g1 g1Var, r3.g gVar, i1.c cVar) {
        cVar.z(g1Var.f4657h, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u1(g1 g1Var, i1.c cVar) {
        cVar.T(g1Var.f4659j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w1(g1 g1Var, i1.c cVar) {
        cVar.A(g1Var.f4656g);
        cVar.v(g1Var.f4656g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x1(g1 g1Var, i1.c cVar) {
        cVar.g0(g1Var.f4661l, g1Var.f4654e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y1(g1 g1Var, i1.c cVar) {
        cVar.q(g1Var.f4654e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z1(g1 g1Var, int i11, i1.c cVar) {
        cVar.m(g1Var.f4661l, i11);
    }

    @Override // com.google.android.exoplayer2.i1
    public int A() {
        if (h()) {
            return this.G.f4651b.f74332c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i1
    public long C() {
        return this.f5091s;
    }

    @Override // com.google.android.exoplayer2.i1
    public long D() {
        if (this.G.f4650a.q()) {
            return this.J;
        }
        g1 g1Var = this.G;
        if (g1Var.f4660k.f74333d != g1Var.f4651b.f74333d) {
            return g1Var.f4650a.n(G(), this.f4610a).d();
        }
        long j11 = g1Var.f4666q;
        if (this.G.f4660k.b()) {
            g1 g1Var2 = this.G;
            u1.b bVarH = g1Var2.f4650a.h(g1Var2.f4660k.f74330a, this.f5083k);
            long jF = bVarH.f(this.G.f4660k.f74331b);
            j11 = jF == Long.MIN_VALUE ? bVarH.f5979d : jF;
        }
        g1 g1Var3 = this.G;
        return i.e(H1(g1Var3.f4650a, g1Var3.f4660k, j11));
    }

    @Override // com.google.android.exoplayer2.i1
    public int G() {
        int iA1 = a1();
        if (iA1 == -1) {
            return 0;
        }
        return iA1;
    }

    public void G1(Metadata metadata) {
        y0 y0VarF = this.E.a().H(metadata).F();
        if (y0VarF.equals(this.E)) {
            return;
        }
        this.E = y0VarF;
        this.f5081i.k(15, new r.a() { // from class: com.google.android.exoplayer2.b0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                this.f4360a.l1((i1.c) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1
    public void I(boolean playWhenReady) {
        O1(playWhenReady, 0, 1);
    }

    public void I1(i1.c listener) {
        this.f5081i.j(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public int K() {
        return this.G.f4662m;
    }

    @Override // com.google.android.exoplayer2.i1
    public u1 L() {
        return this.G.f4650a;
    }

    public void L1(List<com.google.android.exoplayer2.source.k> mediaSources) {
        M1(mediaSources, true);
    }

    @Override // com.google.android.exoplayer2.i1
    public Looper M() {
        return this.f5088p;
    }

    public void M1(List<com.google.android.exoplayer2.source.k> mediaSources, boolean resetPosition) {
        N1(mediaSources, -1, -9223372036854775807L, resetPosition);
    }

    @Override // com.google.android.exoplayer2.i1
    public r3.g O() {
        return new r3.g(this.G.f4658i.f87628c);
    }

    public void O1(boolean playWhenReady, int playbackSuppressionReason, int playWhenReadyChangeReason) {
        g1 g1Var = this.G;
        if (g1Var.f4661l == playWhenReady && g1Var.f4662m == playbackSuppressionReason) {
            return;
        }
        this.f5095w++;
        g1 g1VarE = g1Var.e(playWhenReady, playbackSuppressionReason);
        this.f5080h.Q0(playWhenReady, playbackSuppressionReason);
        S1(g1VarE, 0, playWhenReadyChangeReason, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.q
    public int P(int index) {
        return this.f5076d[index].f();
    }

    public void P0(q.a listener) {
        this.f5082j.add(listener);
    }

    public void P1(@Nullable q1 seekParameters) {
        if (seekParameters == null) {
            seekParameters = q1.f5106g;
        }
        if (this.A.equals(seekParameters)) {
            return;
        }
        this.A = seekParameters;
        this.f5080h.W0(seekParameters);
    }

    @Override // com.google.android.exoplayer2.i1
    public void Q(int windowIndex, long positionMs) {
        u1 u1Var = this.G.f4650a;
        if (windowIndex < 0 || (!u1Var.q() && windowIndex >= u1Var.p())) {
            throw new IllegalSeekPositionException(u1Var, windowIndex, positionMs);
        }
        this.f5095w++;
        if (h()) {
            com.google.android.exoplayer2.util.s.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            s0.e eVar = new s0.e(this.G);
            eVar.b(1);
            this.f5079g.a(eVar);
            return;
        }
        int i11 = getPlaybackState() != 1 ? 2 : 1;
        int iG = G();
        g1 g1VarF1 = F1(this.G.h(i11), u1Var, c1(u1Var, windowIndex, positionMs));
        this.f5080h.B0(u1Var, windowIndex, i.d(positionMs));
        S1(g1VarF1, 0, 1, true, true, 1, Z0(g1VarF1), iG);
    }

    public void Q0(i1.c listener) {
        this.f5081i.c(listener);
    }

    public void Q1(boolean reset, @Nullable ExoPlaybackException error) {
        g1 g1VarB;
        if (reset) {
            g1VarB = J1(0, this.f5084l.size()).f(null);
        } else {
            g1 g1Var = this.G;
            g1VarB = g1Var.b(g1Var.f4651b);
            g1VarB.f4666q = g1VarB.f4668s;
            g1VarB.f4667r = 0L;
        }
        g1 g1VarH = g1VarB.h(1);
        if (error != null) {
            g1VarH = g1VarH.f(error);
        }
        g1 g1Var2 = g1VarH;
        this.f5095w++;
        this.f5080h.i1();
        S1(g1Var2, 0, 1, false, g1Var2.f4650a.q() && !this.G.f4650a.q(), 4, Z0(g1Var2), -1);
    }

    @Override // com.google.android.exoplayer2.i1
    public i1.b R() {
        return this.D;
    }

    @Override // com.google.android.exoplayer2.i1
    public u3.y T() {
        return u3.y.f90597e;
    }

    @Override // com.google.android.exoplayer2.i1
    public long U() {
        if (!h()) {
            return getCurrentPosition();
        }
        g1 g1Var = this.G;
        g1Var.f4650a.h(g1Var.f4651b.f74330a, this.f5083k);
        g1 g1Var2 = this.G;
        return g1Var2.f4652c == -9223372036854775807L ? g1Var2.f4650a.n(G(), this.f4610a).b() : this.f5083k.m() + i.e(this.G.f4652c);
    }

    public j1 U0(j1.b target) {
        return new j1(this.f5080h, target, this.G.f4650a, G(), this.f5092t, this.f5080h.C());
    }

    @Override // com.google.android.exoplayer2.i1
    public void V(i1.e listener) {
        Q0(listener);
    }

    public boolean W0() {
        return this.G.f4665p;
    }

    @Override // com.google.android.exoplayer2.i1
    public long X() {
        if (!h()) {
            return D();
        }
        g1 g1Var = this.G;
        return g1Var.f4660k.equals(g1Var.f4651b) ? i.e(this.G.f4666q) : getDuration();
    }

    public void X0(long timeoutMs) {
        this.f5080h.v(timeoutMs);
    }

    @Override // com.google.android.exoplayer2.i1
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public ImmutableList<h3.a> J() {
        return ImmutableList.of();
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean Z() {
        return this.f5094v;
    }

    @Override // com.google.android.exoplayer2.i1
    public y0 b0() {
        return this.E;
    }

    @Override // com.google.android.exoplayer2.i1
    public long c0() {
        return this.f5090r;
    }

    @Override // com.google.android.exoplayer2.i1
    public void d(h1 playbackParameters) {
        if (playbackParameters == null) {
            playbackParameters = h1.f4670d;
        }
        if (this.G.f4663n.equals(playbackParameters)) {
            return;
        }
        g1 g1VarG = this.G.g(playbackParameters);
        this.f5095w++;
        this.f5080h.S0(playbackParameters);
        S1(g1VarG, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.i1
    public h1 e() {
        return this.G.f4663n;
    }

    @Override // com.google.android.exoplayer2.i1
    public long getCurrentPosition() {
        return i.e(Z0(this.G));
    }

    @Override // com.google.android.exoplayer2.i1
    public long getDuration() {
        if (!h()) {
            return f0();
        }
        g1 g1Var = this.G;
        k.a aVar = g1Var.f4651b;
        g1Var.f4650a.h(aVar.f74330a, this.f5083k);
        return i.e(this.f5083k.b(aVar.f74331b, aVar.f74332c));
    }

    @Override // com.google.android.exoplayer2.i1
    public int getPlaybackState() {
        return this.G.f4654e;
    }

    @Override // com.google.android.exoplayer2.i1
    public int getRepeatMode() {
        return this.f5093u;
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean h() {
        return this.G.f4651b.b();
    }

    @Override // com.google.android.exoplayer2.i1
    public long i() {
        return i.e(this.G.f4667r);
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public r3.h j() {
        return this.f5077e;
    }

    @Override // com.google.android.exoplayer2.q
    public void k(com.google.android.exoplayer2.source.k mediaSource) {
        L1(Collections.singletonList(mediaSource));
    }

    @Override // com.google.android.exoplayer2.i1
    public void l(i1.e listener) {
        I1(listener);
    }

    @Override // com.google.android.exoplayer2.i1
    public void m(List<x0> mediaItems, boolean resetPosition) {
        M1(T0(mediaItems), resetPosition);
    }

    @Override // com.google.android.exoplayer2.i1
    public void n(int fromIndex, int toIndex) {
        g1 g1VarJ1 = J1(fromIndex, Math.min(toIndex, this.f5084l.size()));
        S1(g1VarJ1, 0, 1, false, !g1VarJ1.f4651b.f74330a.equals(this.G.f4651b.f74330a), 4, Z0(g1VarJ1), -1);
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public q.c o() {
        return null;
    }

    @Override // com.google.android.exoplayer2.i1
    public int p() {
        if (h()) {
            return this.G.f4651b.f74331b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i1
    public void prepare() {
        g1 g1Var = this.G;
        if (g1Var.f4654e != 1) {
            return;
        }
        g1 g1VarF = g1Var.f(null);
        g1 g1VarH = g1VarF.h(g1VarF.f4650a.q() ? 4 : 2);
        this.f5095w++;
        this.f5080h.j0();
        S1(g1VarH, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.i1
    public TrackGroupArray r() {
        return this.G.f4657h;
    }

    @Override // com.google.android.exoplayer2.i1
    public void release() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = com.google.android.exoplayer2.util.s0.f6673e;
        String strB = t0.b();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(strB).length());
        sb2.append("Release ");
        sb2.append(hexString);
        sb2.append(" [");
        sb2.append("ExoPlayerLib/2.15.0");
        sb2.append("] [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(strB);
        sb2.append("]");
        com.google.android.exoplayer2.util.s.f("ExoPlayerImpl", sb2.toString());
        if (!this.f5080h.l0()) {
            this.f5081i.k(11, new r.a() { // from class: com.google.android.exoplayer2.z
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    p0.m1((i1.c) obj);
                }
            });
        }
        this.f5081i.i();
        this.f5078f.d(null);
        h2.h1 h1Var = this.f5087o;
        if (h1Var != null) {
            this.f5089q.e(h1Var);
        }
        g1 g1VarH = this.G.h(1);
        this.G = g1VarH;
        g1 g1VarB = g1VarH.b(g1VarH.f4651b);
        this.G = g1VarB;
        g1VarB.f4666q = g1VarB.f4668s;
        this.G.f4667r = 0L;
    }

    @Override // com.google.android.exoplayer2.i1
    public void setRepeatMode(final int repeatMode) {
        if (this.f5093u != repeatMode) {
            this.f5093u = repeatMode;
            this.f5080h.U0(repeatMode);
            this.f5081i.h(9, new r.a() { // from class: com.google.android.exoplayer2.a0
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    ((i1.c) obj).onRepeatModeChanged(repeatMode);
                }
            });
            R1();
            this.f5081i.e();
        }
    }

    @Override // com.google.android.exoplayer2.q
    @Nullable
    public q.b u() {
        return null;
    }

    @Override // com.google.android.exoplayer2.i1
    public boolean v() {
        return this.G.f4661l;
    }

    @Override // com.google.android.exoplayer2.i1
    public void w(final boolean shuffleModeEnabled) {
        if (this.f5094v != shuffleModeEnabled) {
            this.f5094v = shuffleModeEnabled;
            this.f5080h.Y0(shuffleModeEnabled);
            this.f5081i.h(10, new r.a() { // from class: com.google.android.exoplayer2.r
                @Override // com.google.android.exoplayer2.util.r.a
                public final void invoke(Object obj) {
                    ((i1.c) obj).h(shuffleModeEnabled);
                }
            });
            R1();
            this.f5081i.e();
        }
    }

    @Override // com.google.android.exoplayer2.i1
    public int y() {
        return 3000;
    }

    @Override // com.google.android.exoplayer2.i1
    public int z() {
        if (this.G.f4650a.q()) {
            return this.I;
        }
        g1 g1Var = this.G;
        return g1Var.f4650a.b(g1Var.f4651b.f74330a);
    }

    @Override // com.google.android.exoplayer2.i1, com.google.android.exoplayer2.q
    @Nullable
    public ExoPlaybackException a() {
        return this.G.f4655f;
    }

    @Override // com.google.android.exoplayer2.i1
    public void b(@Nullable SurfaceView surfaceView) {
    }

    @Override // com.google.android.exoplayer2.i1
    public void c(@Nullable TextureView textureView) {
    }

    @Override // com.google.android.exoplayer2.i1
    public void f(@Nullable TextureView textureView) {
    }

    @Override // com.google.android.exoplayer2.i1
    public void g(@Nullable SurfaceView surfaceView) {
    }
}
