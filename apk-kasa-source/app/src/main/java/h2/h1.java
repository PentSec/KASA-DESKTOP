package h2;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.r;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import h2.i1;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import s3.d;

/* JADX INFO: compiled from: AnalyticsCollector.java */
/* JADX INFO: loaded from: classes.dex */
public class h1 implements i1.e, com.google.android.exoplayer2.audio.s, u3.x, com.google.android.exoplayer2.source.l, d.a, com.google.android.exoplayer2.drm.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f76865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u1.b f76866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u1.c f76867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f76868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<i1.a> f76869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.exoplayer2.util.r<i1> f76870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.exoplayer2.i1 f76871g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.exoplayer2.util.n f76872i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f76873k;

    /* JADX INFO: compiled from: AnalyticsCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1.b f76874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImmutableList<k.a> f76875b = ImmutableList.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImmutableMap<k.a, u1> f76876c = ImmutableMap.of();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private k.a f76877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private k.a f76878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k.a f76879f;

        public a(u1.b period) {
            this.f76874a = period;
        }

        private void b(ImmutableMap.b<k.a, u1> mediaPeriodTimelinesBuilder, @Nullable k.a mediaPeriodId, u1 preferredTimeline) {
            if (mediaPeriodId == null) {
                return;
            }
            if (preferredTimeline.b(mediaPeriodId.f74330a) != -1) {
                mediaPeriodTimelinesBuilder.g(mediaPeriodId, preferredTimeline);
                return;
            }
            u1 u1Var = this.f76876c.get(mediaPeriodId);
            if (u1Var != null) {
                mediaPeriodTimelinesBuilder.g(mediaPeriodId, u1Var);
            }
        }

        @Nullable
        private static k.a c(com.google.android.exoplayer2.i1 player, ImmutableList<k.a> mediaPeriodQueue, @Nullable k.a playingMediaPeriod, u1.b period) {
            u1 u1VarL = player.L();
            int iZ = player.z();
            Object objM = u1VarL.q() ? null : u1VarL.m(iZ);
            int iD = (player.h() || u1VarL.q()) ? -1 : u1VarL.f(iZ, period).d(com.google.android.exoplayer2.i.d(player.getCurrentPosition()) - period.n());
            for (int i11 = 0; i11 < mediaPeriodQueue.size(); i11++) {
                k.a aVar = mediaPeriodQueue.get(i11);
                if (i(aVar, objM, player.h(), player.p(), player.A(), iD)) {
                    return aVar;
                }
            }
            if (mediaPeriodQueue.isEmpty() && playingMediaPeriod != null) {
                if (i(playingMediaPeriod, objM, player.h(), player.p(), player.A(), iD)) {
                    return playingMediaPeriod;
                }
            }
            return null;
        }

        private static boolean i(k.a mediaPeriodId, @Nullable Object playerPeriodUid, boolean isPlayingAd, int playerAdGroupIndex, int playerAdIndexInAdGroup, int playerNextAdGroupIndex) {
            if (mediaPeriodId.f74330a.equals(playerPeriodUid)) {
                return (isPlayingAd && mediaPeriodId.f74331b == playerAdGroupIndex && mediaPeriodId.f74332c == playerAdIndexInAdGroup) || (!isPlayingAd && mediaPeriodId.f74331b == -1 && mediaPeriodId.f74334e == playerNextAdGroupIndex);
            }
            return false;
        }

        private void m(u1 preferredTimeline) {
            ImmutableMap.b<k.a, u1> bVarBuilder = ImmutableMap.builder();
            if (this.f76875b.isEmpty()) {
                b(bVarBuilder, this.f76878e, preferredTimeline);
                if (!com.google.common.base.i.a(this.f76879f, this.f76878e)) {
                    b(bVarBuilder, this.f76879f, preferredTimeline);
                }
                if (!com.google.common.base.i.a(this.f76877d, this.f76878e) && !com.google.common.base.i.a(this.f76877d, this.f76879f)) {
                    b(bVarBuilder, this.f76877d, preferredTimeline);
                }
            } else {
                for (int i11 = 0; i11 < this.f76875b.size(); i11++) {
                    b(bVarBuilder, this.f76875b.get(i11), preferredTimeline);
                }
                if (!this.f76875b.contains(this.f76877d)) {
                    b(bVarBuilder, this.f76877d, preferredTimeline);
                }
            }
            this.f76876c = bVarBuilder.a();
        }

        @Nullable
        public k.a d() {
            return this.f76877d;
        }

        @Nullable
        public k.a e() {
            if (this.f76875b.isEmpty()) {
                return null;
            }
            return (k.a) com.google.common.collect.e0.f(this.f76875b);
        }

        @Nullable
        public u1 f(k.a mediaPeriodId) {
            return this.f76876c.get(mediaPeriodId);
        }

        @Nullable
        public k.a g() {
            return this.f76878e;
        }

        @Nullable
        public k.a h() {
            return this.f76879f;
        }

        public void j(com.google.android.exoplayer2.i1 player) {
            this.f76877d = c(player, this.f76875b, this.f76878e, this.f76874a);
        }

        public void k(List<k.a> queue, @Nullable k.a readingPeriod, com.google.android.exoplayer2.i1 player) {
            this.f76875b = ImmutableList.copyOf((Collection) queue);
            if (!queue.isEmpty()) {
                this.f76878e = queue.get(0);
                this.f76879f = (k.a) com.google.android.exoplayer2.util.a.e(readingPeriod);
            }
            if (this.f76877d == null) {
                this.f76877d = c(player, this.f76875b, this.f76878e, this.f76874a);
            }
            m(player.L());
        }

        public void l(com.google.android.exoplayer2.i1 player) {
            this.f76877d = c(player, this.f76875b, this.f76878e, this.f76874a);
            m(player.L());
        }
    }

    public h1(com.google.android.exoplayer2.util.c clock) {
        this.f76865a = (com.google.android.exoplayer2.util.c) com.google.android.exoplayer2.util.a.e(clock);
        this.f76870f = new com.google.android.exoplayer2.util.r<>(com.google.android.exoplayer2.util.s0.M(), clock, new r.b() { // from class: h2.a
            @Override // com.google.android.exoplayer2.util.r.b
            public final void a(Object obj, com.google.android.exoplayer2.util.l lVar) {
                h1.C1((i1) obj, lVar);
            }
        });
        u1.b bVar = new u1.b();
        this.f76866b = bVar;
        this.f76867c = new u1.c();
        this.f76868d = new a(bVar);
        this.f76869e = new SparseArray<>();
    }

    private i1.a A1() {
        return x1(this.f76868d.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A2(i1.a aVar, com.google.android.exoplayer2.decoder.d dVar, i1 i1Var) {
        i1Var.s(aVar, dVar);
        i1Var.o0(aVar, 2, dVar);
    }

    private i1.a B1() {
        return x1(this.f76868d.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B2(i1.a aVar, com.google.android.exoplayer2.decoder.d dVar, i1 i1Var) {
        i1Var.n(aVar, dVar);
        i1Var.b0(aVar, 2, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D2(i1.a aVar, Format format, com.google.android.exoplayer2.decoder.e eVar, i1 i1Var) {
        i1Var.k0(aVar, format);
        i1Var.W(aVar, format, eVar);
        i1Var.i(aVar, 2, format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E2(i1.a aVar, u3.y yVar, i1 i1Var) {
        i1Var.Z(aVar, yVar);
        i1Var.n0(aVar, yVar.f90599a, yVar.f90600b, yVar.f90601c, yVar.f90602d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F1(i1.a aVar, String str, long j11, long j12, i1 i1Var) {
        i1Var.h(aVar, str, j11);
        i1Var.m0(aVar, str, j12, j11);
        i1Var.E(aVar, 1, str, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H1(i1.a aVar, com.google.android.exoplayer2.decoder.d dVar, i1 i1Var) {
        i1Var.j(aVar, dVar);
        i1Var.o0(aVar, 1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H2() {
        this.f76870f.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I1(i1.a aVar, com.google.android.exoplayer2.decoder.d dVar, i1 i1Var) {
        i1Var.O(aVar, dVar);
        i1Var.b0(aVar, 1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I2(com.google.android.exoplayer2.i1 i1Var, i1 i1Var2, com.google.android.exoplayer2.util.l lVar) {
        i1Var2.e0(i1Var, new i1.b(lVar, this.f76869e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J1(i1.a aVar, Format format, com.google.android.exoplayer2.decoder.e eVar, i1 i1Var) {
        i1Var.o(aVar, format);
        i1Var.w(aVar, format, eVar);
        i1Var.i(aVar, 1, format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T1(i1.a aVar, int i11, i1 i1Var) {
        i1Var.J(aVar);
        i1Var.q0(aVar, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X1(i1.a aVar, boolean z11, i1 i1Var) {
        i1Var.g0(aVar, z11);
        i1Var.u(aVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m2(i1.a aVar, int i11, i1.f fVar, i1.f fVar2, i1 i1Var) {
        i1Var.k(aVar, i11);
        i1Var.c0(aVar, fVar, fVar2, i11);
    }

    private i1.a x1(@Nullable k.a mediaPeriodId) {
        com.google.android.exoplayer2.util.a.e(this.f76871g);
        u1 u1VarF = mediaPeriodId == null ? null : this.f76868d.f(mediaPeriodId);
        if (mediaPeriodId != null && u1VarF != null) {
            return w1(u1VarF, u1VarF.h(mediaPeriodId.f74330a, this.f76866b).f5978c, mediaPeriodId);
        }
        int iG = this.f76871g.G();
        u1 u1VarL = this.f76871g.L();
        if (!(iG < u1VarL.p())) {
            u1VarL = u1.f5973a;
        }
        return w1(u1VarL, iG, null);
    }

    private i1.a y1() {
        return x1(this.f76868d.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y2(i1.a aVar, String str, long j11, long j12, i1 i1Var) {
        i1Var.G(aVar, str, j11);
        i1Var.m(aVar, str, j12, j11);
        i1Var.E(aVar, 2, str, j11);
    }

    private i1.a z1(int windowIndex, @Nullable k.a mediaPeriodId) {
        com.google.android.exoplayer2.util.a.e(this.f76871g);
        if (mediaPeriodId != null) {
            return this.f76868d.f(mediaPeriodId) != null ? x1(mediaPeriodId) : w1(u1.f5973a, windowIndex, mediaPeriodId);
        }
        u1 u1VarL = this.f76871g.L();
        if (!(windowIndex < u1VarL.p())) {
            u1VarL = u1.f5973a;
        }
        return w1(u1VarL, windowIndex, null);
    }

    @Override // u3.x
    public final void B(final String decoderName) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1024, new r.a() { // from class: h2.j
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).z(aVarB1, decoderName);
            }
        });
    }

    @Override // s3.d.a
    public final void C(final int elapsedMs, final long bytesTransferred, final long bitrateEstimate) {
        final i1.a aVarY1 = y1();
        L2(aVarY1, PointerIconCompat.TYPE_CELL, new r.a() { // from class: h2.i0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).I(aVarY1, elapsedMs, bytesTransferred, bitrateEstimate);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void D(final String decoderName) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_ALL_SCROLL, new r.a() { // from class: h2.d0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).A(aVarB1, decoderName);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void E(final String decoderName, final long initializedTimestampMs, final long initializationDurationMs) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_VERTICAL_TEXT, new r.a() { // from class: h2.y
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.F1(aVarB1, decoderName, initializationDurationMs, initializedTimestampMs, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void F(int windowIndex, @Nullable k.a mediaPeriodId, final d3.h loadEventInfo, final d3.i mediaLoadData) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1001, new r.a() { // from class: h2.c0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).d0(aVarZ1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void G(int windowIndex, @Nullable k.a mediaPeriodId, final d3.h loadEventInfo, final d3.i mediaLoadData) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1000, new r.a() { // from class: h2.u
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).H(aVarZ1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void H(int windowIndex, @Nullable k.a mediaPeriodId, final d3.h loadEventInfo, final d3.i mediaLoadData, final IOException error, final boolean wasCanceled) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1003, new r.a() { // from class: h2.q
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).T(aVarZ1, loadEventInfo, mediaLoadData, error, wasCanceled);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void I(int windowIndex, @Nullable k.a mediaPeriodId, final d3.i mediaLoadData) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1004, new r.a() { // from class: h2.q0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).R(aVarZ1, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.c
    public final void J() {
        final i1.a aVarV1 = v1();
        L2(aVarV1, -1, new r.a() { // from class: h2.f1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).U(aVarV1);
            }
        });
    }

    public final void J2() {
        if (this.f76873k) {
            return;
        }
        final i1.a aVarV1 = v1();
        this.f76873k = true;
        L2(aVarV1, -1, new r.a() { // from class: h2.d1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).P(aVarV1);
            }
        });
    }

    @Override // u3.x
    public final void K(final int count, final long elapsedMs) {
        final i1.a aVarA1 = A1();
        L2(aVarA1, 1023, new r.a() { // from class: h2.f
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).D(aVarA1, count, elapsedMs);
            }
        });
    }

    @CallSuper
    public void K2() {
        final i1.a aVarV1 = v1();
        this.f76869e.put(1036, aVarV1);
        L2(aVarV1, 1036, new r.a() { // from class: h2.h0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).l(aVarV1);
            }
        });
        ((com.google.android.exoplayer2.util.n) com.google.android.exoplayer2.util.a.i(this.f76872i)).h(new Runnable() { // from class: h2.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f76945a.H2();
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void L(final Format format, @Nullable final com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_ALIAS, new r.a() { // from class: h2.p
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.J1(aVarB1, format, decoderReuseEvaluation, (i1) obj);
            }
        });
    }

    protected final void L2(i1.a eventTime, int eventFlag, r.a<i1> eventInvocation) {
        this.f76869e.put(eventFlag, eventTime);
        this.f76870f.k(eventFlag, eventInvocation);
    }

    @CallSuper
    public void M2(final com.google.android.exoplayer2.i1 player, Looper looper) {
        com.google.android.exoplayer2.util.a.g(this.f76871g == null || this.f76868d.f76875b.isEmpty());
        this.f76871g = (com.google.android.exoplayer2.i1) com.google.android.exoplayer2.util.a.e(player);
        this.f76872i = this.f76865a.c(looper, null);
        this.f76870f = this.f76870f.d(looper, new r.b() { // from class: h2.e1
            @Override // com.google.android.exoplayer2.util.r.b
            public final void a(Object obj, com.google.android.exoplayer2.util.l lVar) {
                this.f76847a.I2(player, (i1) obj, lVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void N(int windowIndex, @Nullable k.a mediaPeriodId) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1031, new r.a() { // from class: h2.z0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).B(aVarZ1);
            }
        });
    }

    public final void N2(List<k.a> queue, @Nullable k.a readingPeriod) {
        this.f76868d.k(queue, readingPeriod, (com.google.android.exoplayer2.i1) com.google.android.exoplayer2.util.a.e(this.f76871g));
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void O(final Exception audioCodecError) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1037, new r.a() { // from class: h2.r0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).e(aVarB1, audioCodecError);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void P(int windowIndex, @Nullable k.a mediaPeriodId, final int state) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1030, new r.a() { // from class: h2.z
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.T1(aVarZ1, state, (i1) obj);
            }
        });
    }

    @Override // u3.x
    public final void Q(final long totalProcessingOffsetUs, final int frameCount) {
        final i1.a aVarA1 = A1();
        L2(aVarA1, 1026, new r.a() { // from class: h2.o
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).t(aVarA1, totalProcessingOffsetUs, frameCount);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void R(int windowIndex, @Nullable k.a mediaPeriodId) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1033, new r.a() { // from class: h2.a1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).a(aVarZ1);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void S(final com.google.android.exoplayer2.decoder.d counters) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_TEXT, new r.a() { // from class: h2.s
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.I1(aVarB1, counters, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.c
    @Deprecated
    public final void T(final List<Metadata> metadataList) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 3, new r.a() { // from class: h2.t
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).M(aVarV1, metadataList);
            }
        });
    }

    @Override // u3.x
    public final void U(final String decoderName, final long initializedTimestampMs, final long initializationDurationMs) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_GRABBING, new r.a() { // from class: h2.w0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.y2(aVarB1, decoderName, initializationDurationMs, initializedTimestampMs, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void V(int windowIndex, @Nullable k.a mediaPeriodId) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1034, new r.a() { // from class: h2.y0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).N(aVarZ1);
            }
        });
    }

    @Override // u3.x
    public final void Y(final Format format, @Nullable final com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1022, new r.a() { // from class: h2.m
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.D2(aVarB1, format, decoderReuseEvaluation, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void Z(final long playoutStartSystemTimeMs) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_COPY, new r.a() { // from class: h2.u0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).F(aVarB1, playoutStartSystemTimeMs);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.audio.h
    public final void a(final boolean skipSilenceEnabled) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new r.a() { // from class: h2.x0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).K(aVarB1, skipSilenceEnabled);
            }
        });
    }

    @Override // u3.x
    public final void a0(final Exception videoCodecError) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1038, new r.a() { // from class: h2.f0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).v(aVarB1, videoCodecError);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, u3.m
    public final void b(final u3.y videoSize) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1028, new r.a() { // from class: h2.c
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.E2(aVarB1, videoSize, (i1) obj);
            }
        });
    }

    @Override // u3.x
    public final void b0(final com.google.android.exoplayer2.decoder.d counters) {
        final i1.a aVarA1 = A1();
        L2(aVarA1, InputDeviceCompat.SOURCE_GAMEPAD, new r.a() { // from class: h2.b0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.A2(aVarA1, counters, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void c(final com.google.android.exoplayer2.h1 playbackParameters) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 13, new r.a() { // from class: h2.e0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).p(aVarV1, playbackParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void d(final Exception audioSinkError) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_ZOOM_IN, new r.a() { // from class: h2.k0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).l0(aVarB1, audioSinkError);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void d0(final com.google.android.exoplayer2.decoder.d counters) {
        final i1.a aVarA1 = A1();
        L2(aVarA1, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, new r.a() { // from class: h2.e
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.H1(aVarA1, counters, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void e(final i1.f oldPosition, final i1.f newPosition, final int reason) {
        if (reason == 1) {
            this.f76873k = false;
        }
        this.f76868d.j((com.google.android.exoplayer2.i1) com.google.android.exoplayer2.util.a.e(this.f76871g));
        final i1.a aVarV1 = v1();
        L2(aVarV1, 12, new r.a() { // from class: h2.j0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.m2(aVarV1, reason, oldPosition, newPosition, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void e0(int windowIndex, @Nullable k.a mediaPeriodId, final Exception error) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1032, new r.a() { // from class: h2.x
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).y(aVarZ1, error);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void f(u1 timeline, final int reason) {
        this.f76868d.l((com.google.android.exoplayer2.i1) com.google.android.exoplayer2.util.a.e(this.f76871g));
        final i1.a aVarV1 = v1();
        L2(aVarV1, 0, new r.a() { // from class: h2.k
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).a0(aVarV1, reason);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void f0(int windowIndex, @Nullable k.a mediaPeriodId, final d3.i mediaLoadData) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, GeofenceStatusCodes.GEOFENCE_REQUEST_TOO_FREQUENT, new r.a() { // from class: h2.g0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).L(aVarZ1, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public void g(final com.google.android.exoplayer2.y0 mediaMetadata) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 15, new r.a() { // from class: h2.a0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).b(aVarV1, mediaMetadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.c
    public final void g0(final boolean playWhenReady, final int playbackState) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, -1, new r.a() { // from class: h2.i
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).Q(aVarV1, playWhenReady, playbackState);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void h(final boolean shuffleModeEnabled) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 10, new r.a() { // from class: h2.r
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).j0(aVarV1, shuffleModeEnabled);
            }
        });
    }

    @Override // u3.x
    public final void h0(final Object output, final long renderTimeMs) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1027, new r.a() { // from class: h2.n
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).h0(aVarB1, output, renderTimeMs);
            }
        });
    }

    @Override // u3.x
    public final void i0(final com.google.android.exoplayer2.decoder.d counters) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_GRAB, new r.a() { // from class: h2.m0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.B2(aVarB1, counters, (i1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void k(final PlaybackException error) {
        d3.j jVar;
        final i1.a aVarX1 = (!(error instanceof ExoPlaybackException) || (jVar = ((ExoPlaybackException) error).mediaPeriodId) == null) ? null : x1(new k.a(jVar));
        if (aVarX1 == null) {
            aVarX1 = v1();
        }
        L2(aVarX1, 11, new r.a() { // from class: h2.g1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).X(aVarX1, error);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.l
    public final void k0(int windowIndex, @Nullable k.a mediaPeriodId, final d3.h loadEventInfo, final d3.i mediaLoadData) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1002, new r.a() { // from class: h2.d
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).f(aVarZ1, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.q
    public final void l0(int windowIndex, @Nullable k.a mediaPeriodId) {
        final i1.a aVarZ1 = z1(windowIndex, mediaPeriodId);
        L2(aVarZ1, 1035, new r.a() { // from class: h2.p0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).Y(aVarZ1);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void m(final boolean playWhenReady, final int reason) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 6, new r.a() { // from class: h2.g
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).q(aVarV1, playWhenReady, reason);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.s
    public final void m0(final int bufferSize, final long bufferSizeMs, final long elapsedSinceLastFeedMs) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_NO_DROP, new r.a() { // from class: h2.b1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).c(aVarB1, bufferSize, bufferSizeMs, elapsedSinceLastFeedMs);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public void n(final boolean isPlaying) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 8, new r.a() { // from class: h2.t0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).d(aVarV1, isPlaying);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void o(final int playbackSuppressionReason) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 7, new r.a() { // from class: h2.b
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).p0(aVarV1, playbackSuppressionReason);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void onRepeatModeChanged(final int repeatMode) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 9, new r.a() { // from class: h2.h
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).r(aVarV1, repeatMode);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public void p(final i1.b availableCommands) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 14, new r.a() { // from class: h2.n0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).i0(aVarV1, availableCommands);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void q(final int playbackState) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 5, new r.a() { // from class: h2.o0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).f0(aVarV1, playbackState);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, v2.d
    public final void r(final Metadata metadata) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, PointerIconCompat.TYPE_CROSSHAIR, new r.a() { // from class: h2.l
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).C(aVarV1, metadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, u3.m
    public void u(final int width, final int height) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, 1029, new r.a() { // from class: h2.w
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).S(aVarB1, width, height);
            }
        });
    }

    @CallSuper
    public void u1(i1 listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f76870f.c(listener);
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void v(final boolean isLoading) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 4, new r.a() { // from class: h2.l0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                h1.X1(aVarV1, isLoading, (i1) obj);
            }
        });
    }

    protected final i1.a v1() {
        return x1(this.f76868d.d());
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.audio.h
    public final void w(final float volume) {
        final i1.a aVarB1 = B1();
        L2(aVarB1, PointerIconCompat.TYPE_ZOOM_OUT, new r.a() { // from class: h2.c1
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).x(aVarB1, volume);
            }
        });
    }

    protected final i1.a w1(u1 timeline, int windowIndex, @Nullable k.a mediaPeriodId) {
        long jU;
        k.a aVar = timeline.q() ? null : mediaPeriodId;
        long jElapsedRealtime = this.f76865a.elapsedRealtime();
        boolean z11 = timeline.equals(this.f76871g.L()) && windowIndex == this.f76871g.G();
        long jB = 0;
        if (aVar != null && aVar.b()) {
            if (z11 && this.f76871g.p() == aVar.f74331b && this.f76871g.A() == aVar.f74332c) {
                jB = this.f76871g.getCurrentPosition();
            }
        } else {
            if (z11) {
                jU = this.f76871g.U();
                return new i1.a(jElapsedRealtime, timeline, windowIndex, aVar, jU, this.f76871g.L(), this.f76871g.G(), this.f76868d.d(), this.f76871g.getCurrentPosition(), this.f76871g.i());
            }
            if (!timeline.q()) {
                jB = timeline.n(windowIndex, this.f76867c).b();
            }
        }
        jU = jB;
        return new i1.a(jElapsedRealtime, timeline, windowIndex, aVar, jU, this.f76871g.L(), this.f76871g.G(), this.f76868d.d(), this.f76871g.getCurrentPosition(), this.f76871g.i());
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void y(@Nullable final com.google.android.exoplayer2.x0 mediaItem, final int reason) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 1, new r.a() { // from class: h2.v
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).V(aVarV1, mediaItem, reason);
            }
        });
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public final void z(final TrackGroupArray trackGroups, final r3.g trackSelections) {
        final i1.a aVarV1 = v1();
        L2(aVarV1, 2, new r.a() { // from class: h2.v0
            @Override // com.google.android.exoplayer2.util.r.a
            public final void invoke(Object obj) {
                ((i1) obj).g(aVarV1, trackGroups, trackSelections);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C1(i1 i1Var, com.google.android.exoplayer2.util.l lVar) {
    }
}
