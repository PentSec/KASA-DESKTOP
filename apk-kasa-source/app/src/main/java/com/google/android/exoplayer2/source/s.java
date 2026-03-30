package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.x0;

/* JADX INFO: compiled from: ProgressiveMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends com.google.android.exoplayer2.source.a implements r.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x0 f5739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0.g f5740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a.InterfaceC0085a f5741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n.a f5742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f5743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f5747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private s3.r f5750r;

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    class a extends f {
        a(final s this$0, u1 timeline) {
            super(timeline);
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.b g(int periodIndex, u1.b period, boolean setIds) {
            super.g(periodIndex, period, setIds);
            period.f5981f = true;
            return period;
        }

        @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.u1
        public u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
            super.o(windowIndex, window, defaultPositionProjectionUs);
            window.f5998l = true;
            return window;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    public static final class b implements d3.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0085a f5751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n.a f5752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.t f5753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f5754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private String f5756f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private Object f5757g;

        public b(a.InterfaceC0085a dataSourceFactory, final k2.m extractorsFactory) {
            this(dataSourceFactory, new n.a() { // from class: d3.r
                @Override // com.google.android.exoplayer2.source.n.a
                public final com.google.android.exoplayer2.source.n a() {
                    return s.b.d(extractorsFactory);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n d(k2.m mVar) {
            return new d3.a(mVar);
        }

        @Override // d3.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public s a(x0 mediaItem) {
            com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
            x0.g gVar = mediaItem.f6853b;
            boolean z11 = gVar.f6913h == null && this.f5757g != null;
            boolean z12 = gVar.f6911f == null && this.f5756f != null;
            if (z11 && z12) {
                mediaItem = mediaItem.a().l(this.f5757g).b(this.f5756f).a();
            } else if (z11) {
                mediaItem = mediaItem.a().l(this.f5757g).a();
            } else if (z12) {
                mediaItem = mediaItem.a().b(this.f5756f).a();
            }
            x0 x0Var = mediaItem;
            return new s(x0Var, this.f5751a, this.f5752b, this.f5753c.a(x0Var), this.f5754d, this.f5755e, null);
        }

        public b(a.InterfaceC0085a dataSourceFactory, n.a progressiveMediaExtractorFactory) {
            this.f5751a = dataSourceFactory;
            this.f5752b = progressiveMediaExtractorFactory;
            this.f5753c = new com.google.android.exoplayer2.drm.j();
            this.f5754d = new com.google.android.exoplayer2.upstream.g();
            this.f5755e = 1048576;
        }
    }

    /* synthetic */ s(x0 x0Var, a.InterfaceC0085a interfaceC0085a, n.a aVar, com.google.android.exoplayer2.drm.r rVar, com.google.android.exoplayer2.upstream.i iVar, int i11, a aVar2) {
        this(x0Var, interfaceC0085a, aVar, rVar, iVar, i11);
    }

    private void A() {
        u1 tVar = new d3.t(this.f5747o, this.f5748p, false, this.f5749q, null, this.f5739g);
        if (this.f5746n) {
            tVar = new a(this, tVar);
        }
        y(tVar);
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f5739g;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        ((r) mediaPeriod).c0();
    }

    @Override // com.google.android.exoplayer2.source.k
    public j j(k.a id2, s3.b allocator, long startPositionUs) {
        com.google.android.exoplayer2.upstream.a aVarA = this.f5741i.a();
        s3.r rVar = this.f5750r;
        if (rVar != null) {
            aVarA.f(rVar);
        }
        return new r(this.f5740h.f6906a, aVarA, this.f5742j.a(), this.f5743k, r(id2), this.f5744l, t(id2), this, allocator, this.f5740h.f6911f, this.f5745m);
    }

    @Override // com.google.android.exoplayer2.source.r.b
    public void l(long durationUs, boolean isSeekable, boolean isLive) {
        if (durationUs == -9223372036854775807L) {
            durationUs = this.f5747o;
        }
        if (!this.f5746n && this.f5747o == durationUs && this.f5748p == isSeekable && this.f5749q == isLive) {
            return;
        }
        this.f5747o = durationUs;
        this.f5748p = isSeekable;
        this.f5749q = isLive;
        this.f5746n = false;
        A();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r mediaTransferListener) {
        this.f5750r = mediaTransferListener;
        this.f5743k.prepare();
        A();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void z() {
        this.f5743k.release();
    }

    private s(x0 mediaItem, a.InterfaceC0085a dataSourceFactory, n.a progressiveMediaExtractorFactory, com.google.android.exoplayer2.drm.r drmSessionManager, com.google.android.exoplayer2.upstream.i loadableLoadErrorHandlingPolicy, int continueLoadingCheckIntervalBytes) {
        this.f5740h = (x0.g) com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
        this.f5739g = mediaItem;
        this.f5741i = dataSourceFactory;
        this.f5742j = progressiveMediaExtractorFactory;
        this.f5743k = drmSessionManager;
        this.f5744l = loadableLoadErrorHandlingPolicy;
        this.f5745m = continueLoadingCheckIntervalBytes;
        this.f5746n = true;
        this.f5747o = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void d() {
    }
}
