package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: classes.dex */
final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.j f6973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d3.s[] f6975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a1 f6978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f6980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n1[] f6981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r3.h f6982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f1 f6983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private z0 f6984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TrackGroupArray f6985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r3.i f6986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6987o;

    public z0(n1[] rendererCapabilities, long rendererPositionOffsetUs, r3.h trackSelector, s3.b allocator, f1 mediaSourceList, a1 info, r3.i emptyTrackSelectorResult) {
        this.f6981i = rendererCapabilities;
        this.f6987o = rendererPositionOffsetUs;
        this.f6982j = trackSelector;
        this.f6983k = mediaSourceList;
        k.a aVar = info.f4076a;
        this.f6974b = aVar.f74330a;
        this.f6978f = info;
        this.f6985m = TrackGroupArray.f5268d;
        this.f6986n = emptyTrackSelectorResult;
        this.f6975c = new d3.s[rendererCapabilities.length];
        this.f6980h = new boolean[rendererCapabilities.length];
        this.f6973a = e(aVar, mediaSourceList, allocator, info.f4077b, info.f4079d);
    }

    private void c(d3.s[] sampleStreams) {
        int i11 = 0;
        while (true) {
            n1[] n1VarArr = this.f6981i;
            if (i11 >= n1VarArr.length) {
                return;
            }
            if (n1VarArr[i11].f() == 7 && this.f6986n.c(i11)) {
                sampleStreams[i11] = new d3.g();
            }
            i11++;
        }
    }

    private static com.google.android.exoplayer2.source.j e(k.a id2, f1 mediaSourceList, s3.b allocator, long startPositionUs, long endPositionUs) {
        com.google.android.exoplayer2.source.j jVarH = mediaSourceList.h(id2, allocator, startPositionUs);
        return endPositionUs != -9223372036854775807L ? new com.google.android.exoplayer2.source.b(jVarH, true, 0L, endPositionUs) : jVarH;
    }

    private void f() {
        if (!r()) {
            return;
        }
        int i11 = 0;
        while (true) {
            r3.i iVar = this.f6986n;
            if (i11 >= iVar.f87626a) {
                return;
            }
            boolean zC = iVar.c(i11);
            com.google.android.exoplayer2.trackselection.b bVar = this.f6986n.f87628c[i11];
            if (zC && bVar != null) {
                bVar.b();
            }
            i11++;
        }
    }

    private void g(d3.s[] sampleStreams) {
        int i11 = 0;
        while (true) {
            n1[] n1VarArr = this.f6981i;
            if (i11 >= n1VarArr.length) {
                return;
            }
            if (n1VarArr[i11].f() == 7) {
                sampleStreams[i11] = null;
            }
            i11++;
        }
    }

    private void h() {
        if (!r()) {
            return;
        }
        int i11 = 0;
        while (true) {
            r3.i iVar = this.f6986n;
            if (i11 >= iVar.f87626a) {
                return;
            }
            boolean zC = iVar.c(i11);
            com.google.android.exoplayer2.trackselection.b bVar = this.f6986n.f87628c[i11];
            if (zC && bVar != null) {
                bVar.c();
            }
            i11++;
        }
    }

    private boolean r() {
        return this.f6984l == null;
    }

    private static void u(f1 mediaSourceList, com.google.android.exoplayer2.source.j mediaPeriod) {
        try {
            if (mediaPeriod instanceof com.google.android.exoplayer2.source.b) {
                mediaSourceList.z(((com.google.android.exoplayer2.source.b) mediaPeriod).f5281a);
            } else {
                mediaSourceList.z(mediaPeriod);
            }
        } catch (RuntimeException e11) {
            com.google.android.exoplayer2.util.s.d("MediaPeriodHolder", "Period release failed.", e11);
        }
    }

    public void A() {
        com.google.android.exoplayer2.source.j jVar = this.f6973a;
        if (jVar instanceof com.google.android.exoplayer2.source.b) {
            long j11 = this.f6978f.f4079d;
            if (j11 == -9223372036854775807L) {
                j11 = Long.MIN_VALUE;
            }
            ((com.google.android.exoplayer2.source.b) jVar).v(0L, j11);
        }
    }

    public long a(r3.i trackSelectorResult, long positionUs, boolean forceRecreateStreams) {
        return b(trackSelectorResult, positionUs, forceRecreateStreams, new boolean[this.f6981i.length]);
    }

    public long b(r3.i newTrackSelectorResult, long positionUs, boolean forceRecreateStreams, boolean[] streamResetFlags) {
        int i11 = 0;
        while (true) {
            boolean z11 = true;
            if (i11 >= newTrackSelectorResult.f87626a) {
                break;
            }
            boolean[] zArr = this.f6980h;
            if (forceRecreateStreams || !newTrackSelectorResult.b(this.f6986n, i11)) {
                z11 = false;
            }
            zArr[i11] = z11;
            i11++;
        }
        g(this.f6975c);
        f();
        this.f6986n = newTrackSelectorResult;
        h();
        long jH = this.f6973a.h(newTrackSelectorResult.f87628c, this.f6980h, this.f6975c, streamResetFlags, positionUs);
        c(this.f6975c);
        this.f6977e = false;
        int i12 = 0;
        while (true) {
            d3.s[] sVarArr = this.f6975c;
            if (i12 >= sVarArr.length) {
                return jH;
            }
            if (sVarArr[i12] != null) {
                com.google.android.exoplayer2.util.a.g(newTrackSelectorResult.c(i12));
                if (this.f6981i[i12].f() != 7) {
                    this.f6977e = true;
                }
            } else {
                com.google.android.exoplayer2.util.a.g(newTrackSelectorResult.f87628c[i12] == null);
            }
            i12++;
        }
    }

    public void d(long rendererPositionUs) {
        com.google.android.exoplayer2.util.a.g(r());
        this.f6973a.c(y(rendererPositionUs));
    }

    public long i() {
        if (!this.f6976d) {
            return this.f6978f.f4077b;
        }
        long jD = this.f6977e ? this.f6973a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f6978f.f4080e : jD;
    }

    @Nullable
    public z0 j() {
        return this.f6984l;
    }

    public long k() {
        if (this.f6976d) {
            return this.f6973a.f();
        }
        return 0L;
    }

    public long l() {
        return this.f6987o;
    }

    public long m() {
        return this.f6978f.f4077b + this.f6987o;
    }

    public TrackGroupArray n() {
        return this.f6985m;
    }

    public r3.i o() {
        return this.f6986n;
    }

    public void p(float playbackSpeed, u1 timeline) throws ExoPlaybackException {
        this.f6976d = true;
        this.f6985m = this.f6973a.n();
        r3.i iVarV = v(playbackSpeed, timeline);
        a1 a1Var = this.f6978f;
        long jMax = a1Var.f4077b;
        long j11 = a1Var.f4080e;
        if (j11 != -9223372036854775807L && jMax >= j11) {
            jMax = Math.max(0L, j11 - 1);
        }
        long jA = a(iVarV, jMax, false);
        long j12 = this.f6987o;
        a1 a1Var2 = this.f6978f;
        this.f6987o = j12 + (a1Var2.f4077b - jA);
        this.f6978f = a1Var2.b(jA);
    }

    public boolean q() {
        return this.f6976d && (!this.f6977e || this.f6973a.d() == Long.MIN_VALUE);
    }

    public void s(long rendererPositionUs) {
        com.google.android.exoplayer2.util.a.g(r());
        if (this.f6976d) {
            this.f6973a.e(y(rendererPositionUs));
        }
    }

    public void t() {
        f();
        u(this.f6983k, this.f6973a);
    }

    public r3.i v(float playbackSpeed, u1 timeline) throws ExoPlaybackException {
        r3.i iVarE = this.f6982j.e(this.f6981i, n(), this.f6978f.f4076a, timeline);
        for (com.google.android.exoplayer2.trackselection.b bVar : iVarE.f87628c) {
            if (bVar != null) {
                bVar.p(playbackSpeed);
            }
        }
        return iVarE;
    }

    public void w(@Nullable z0 nextMediaPeriodHolder) {
        if (nextMediaPeriodHolder == this.f6984l) {
            return;
        }
        f();
        this.f6984l = nextMediaPeriodHolder;
        h();
    }

    public void x(long rendererPositionOffsetUs) {
        this.f6987o = rendererPositionOffsetUs;
    }

    public long y(long rendererTimeUs) {
        return rendererTimeUs - l();
    }

    public long z(long periodTimeUs) {
        return periodTimeUs + l();
    }
}
