package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends com.google.android.exoplayer2.source.a implements HlsPlaylistTracker.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f5356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0.g f5357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f5358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d3.d f5359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f5360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f5362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f5363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f5364o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final HlsPlaylistTracker f5365p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f5366q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final x0 f5367r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x0.f f5368s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private s3.r f5369t;

    public static final class Factory implements d3.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f5370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f5371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g3.e f5372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HlsPlaylistTracker.a f5373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d3.d f5374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t f5375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f5376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5377h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f5378i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f5379j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<StreamKey> f5380k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        private Object f5381l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f5382m;

        public Factory(a.InterfaceC0085a dataSourceFactory) {
            this(new c(dataSourceFactory));
        }

        @Override // d3.q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource a(x0 mediaItem) {
            x0 x0VarA = mediaItem;
            com.google.android.exoplayer2.util.a.e(x0VarA.f6853b);
            g3.e cVar = this.f5372c;
            List<StreamKey> list = x0VarA.f6853b.f6910e.isEmpty() ? this.f5380k : x0VarA.f6853b.f6910e;
            if (!list.isEmpty()) {
                cVar = new g3.c(cVar, list);
            }
            x0.g gVar = x0VarA.f6853b;
            boolean z11 = gVar.f6913h == null && this.f5381l != null;
            boolean z12 = gVar.f6910e.isEmpty() && !list.isEmpty();
            if (z11 && z12) {
                x0VarA = mediaItem.a().l(this.f5381l).j(list).a();
            } else if (z11) {
                x0VarA = mediaItem.a().l(this.f5381l).a();
            } else if (z12) {
                x0VarA = mediaItem.a().j(list).a();
            }
            x0 x0Var = x0VarA;
            f fVar = this.f5370a;
            g gVar2 = this.f5371b;
            d3.d dVar = this.f5374e;
            com.google.android.exoplayer2.drm.r rVarA = this.f5375f.a(x0Var);
            com.google.android.exoplayer2.upstream.i iVar = this.f5376g;
            return new HlsMediaSource(x0Var, fVar, gVar2, dVar, rVarA, iVar, this.f5373d.a(this.f5370a, iVar, cVar), this.f5382m, this.f5377h, this.f5378i, this.f5379j);
        }

        public Factory c(@Nullable g3.e playlistParserFactory) {
            if (playlistParserFactory == null) {
                playlistParserFactory = new g3.a();
            }
            this.f5372c = playlistParserFactory;
            return this;
        }

        public Factory(f hlsDataSourceFactory) {
            this.f5370a = (f) com.google.android.exoplayer2.util.a.e(hlsDataSourceFactory);
            this.f5375f = new com.google.android.exoplayer2.drm.j();
            this.f5372c = new g3.a();
            this.f5373d = com.google.android.exoplayer2.source.hls.playlist.a.f5552w;
            this.f5371b = g.f5434a;
            this.f5376g = new com.google.android.exoplayer2.upstream.g();
            this.f5374e = new d3.f();
            this.f5378i = 1;
            this.f5380k = Collections.emptyList();
            this.f5382m = -9223372036854775807L;
        }
    }

    static {
        t0.a("goog.exo.hls");
    }

    private d3.t A(com.google.android.exoplayer2.source.hls.playlist.d playlist, long presentationStartTimeMs, long windowStartTimeMs, h manifest) {
        long jB = playlist.f5607h - this.f5365p.b();
        long j11 = playlist.f5614o ? jB + playlist.f5620u : -9223372036854775807L;
        long jE = E(playlist);
        long j12 = this.f5368s.f6901a;
        H(s0.r(j12 != -9223372036854775807L ? com.google.android.exoplayer2.i.d(j12) : G(playlist, jE), jE, playlist.f5620u + jE));
        return new d3.t(presentationStartTimeMs, windowStartTimeMs, -9223372036854775807L, j11, playlist.f5620u, jB, F(playlist, jE), true, !playlist.f5614o, playlist.f5603d == 2 && playlist.f5605f, manifest, this.f5367r, this.f5368s);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private d3.t B(com.google.android.exoplayer2.source.hls.playlist.d r25, long r26, long r28, com.google.android.exoplayer2.source.hls.h r30) {
        /*
            r24 = this;
            r0 = r25
            long r1 = r0.f5604e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L2f
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.d$d> r1 = r0.f5617r
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L2f
        L16:
            boolean r1 = r0.f5606g
            if (r1 != 0) goto L2c
            long r1 = r0.f5604e
            long r3 = r0.f5620u
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L23
            goto L2c
        L23:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.d$d> r3 = r0.f5617r
            com.google.android.exoplayer2.source.hls.playlist.d$d r1 = D(r3, r1)
            long r1 = r1.f5633e
            goto L31
        L2c:
            long r1 = r0.f5604e
            goto L31
        L2f:
            r1 = 0
        L31:
            r16 = r1
            d3.t r1 = new d3.t
            r3 = r1
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r10 = r0.f5620u
            r12 = r10
            r14 = 0
            r18 = 1
            r19 = 0
            r20 = 1
            r0 = r24
            com.google.android.exoplayer2.x0 r2 = r0.f5367r
            r22 = r2
            r23 = 0
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaSource.B(com.google.android.exoplayer2.source.hls.playlist.d, long, long, com.google.android.exoplayer2.source.hls.h):d3.t");
    }

    @Nullable
    private static d.b C(List<d.b> parts, long positionUs) {
        d.b bVar = null;
        for (int i11 = 0; i11 < parts.size(); i11++) {
            d.b bVar2 = parts.get(i11);
            long j11 = bVar2.f5633e;
            if (j11 > positionUs || !bVar2.f5622q) {
                if (j11 > positionUs) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static d.C0081d D(List<d.C0081d> segments, long positionUs) {
        return segments.get(s0.g(segments, Long.valueOf(positionUs), true, true));
    }

    private long E(com.google.android.exoplayer2.source.hls.playlist.d playlist) {
        if (playlist.f5615p) {
            return com.google.android.exoplayer2.i.d(s0.U(this.f5366q)) - playlist.e();
        }
        return 0L;
    }

    private long F(com.google.android.exoplayer2.source.hls.playlist.d playlist, long liveEdgeOffsetUs) {
        long jD = playlist.f5604e;
        if (jD == -9223372036854775807L) {
            jD = (playlist.f5620u + liveEdgeOffsetUs) - com.google.android.exoplayer2.i.d(this.f5368s.f6901a);
        }
        if (playlist.f5606g) {
            return jD;
        }
        d.b bVarC = C(playlist.f5618s, jD);
        if (bVarC != null) {
            return bVarC.f5633e;
        }
        if (playlist.f5617r.isEmpty()) {
            return 0L;
        }
        d.C0081d c0081dD = D(playlist.f5617r, jD);
        d.b bVarC2 = C(c0081dD.f5628r, jD);
        return bVarC2 != null ? bVarC2.f5633e : c0081dD.f5633e;
    }

    private static long G(com.google.android.exoplayer2.source.hls.playlist.d playlist, long liveEdgeOffsetUs) {
        long j11;
        d.f fVar = playlist.f5621v;
        long j12 = playlist.f5604e;
        if (j12 != -9223372036854775807L) {
            j11 = playlist.f5620u - j12;
        } else {
            long j13 = fVar.f5643d;
            if (j13 == -9223372036854775807L || playlist.f5613n == -9223372036854775807L) {
                long j14 = fVar.f5642c;
                j11 = j14 != -9223372036854775807L ? j14 : playlist.f5612m * 3;
            } else {
                j11 = j13;
            }
        }
        return j11 + liveEdgeOffsetUs;
    }

    private void H(long targetLiveOffsetUs) {
        long jE = com.google.android.exoplayer2.i.e(targetLiveOffsetUs);
        if (jE != this.f5368s.f6901a) {
            this.f5368s = this.f5367r.a().g(jE).a().f6854c;
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f5367r;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void d() throws IOException {
        this.f5365p.k();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.c
    public void f(com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist) {
        long jE = mediaPlaylist.f5615p ? com.google.android.exoplayer2.i.e(mediaPlaylist.f5607h) : -9223372036854775807L;
        int i11 = mediaPlaylist.f5603d;
        long j11 = (i11 == 2 || i11 == 1) ? jE : -9223372036854775807L;
        h hVar = new h((com.google.android.exoplayer2.source.hls.playlist.c) com.google.android.exoplayer2.util.a.e(this.f5365p.c()), mediaPlaylist);
        y(this.f5365p.i() ? A(mediaPlaylist, j11, jE, hVar) : B(mediaPlaylist, j11, jE, hVar));
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(com.google.android.exoplayer2.source.j mediaPeriod) {
        ((k) mediaPeriod).B();
    }

    @Override // com.google.android.exoplayer2.source.k
    public com.google.android.exoplayer2.source.j j(k.a id2, s3.b allocator, long startPositionUs) {
        l.a aVarT = t(id2);
        return new k(this.f5356g, this.f5365p, this.f5358i, this.f5369t, this.f5360k, r(id2), this.f5361l, aVarT, allocator, this.f5359j, this.f5362m, this.f5363n, this.f5364o);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r mediaTransferListener) {
        this.f5369t = mediaTransferListener;
        this.f5360k.prepare();
        this.f5365p.d(this.f5357h.f6906a, t(null), this);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void z() {
        this.f5365p.stop();
        this.f5360k.release();
    }

    private HlsMediaSource(x0 mediaItem, f dataSourceFactory, g extractorFactory, d3.d compositeSequenceableLoaderFactory, com.google.android.exoplayer2.drm.r drmSessionManager, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, HlsPlaylistTracker playlistTracker, long elapsedRealTimeOffsetMs, boolean allowChunklessPreparation, int metadataType, boolean useSessionKeys) {
        this.f5357h = (x0.g) com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
        this.f5367r = mediaItem;
        this.f5368s = mediaItem.f6854c;
        this.f5358i = dataSourceFactory;
        this.f5356g = extractorFactory;
        this.f5359j = compositeSequenceableLoaderFactory;
        this.f5360k = drmSessionManager;
        this.f5361l = loadErrorHandlingPolicy;
        this.f5365p = playlistTracker;
        this.f5366q = elapsedRealTimeOffsetMs;
        this.f5362m = allowChunklessPreparation;
        this.f5363n = metadataType;
        this.f5364o = useSessionKeys;
    }
}
