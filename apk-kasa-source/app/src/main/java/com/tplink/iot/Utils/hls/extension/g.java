package com.tplink.iot.Utils.hls.extension;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.r;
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
import d3.q;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ExoHlsMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.google.android.exoplayer2.source.a implements HlsPlaylistTracker.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.g f23343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0.g f23344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.f f23345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d3.d f23346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r f23347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f23349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f23350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f23351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final HlsPlaylistTracker f23352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f23353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final x0 f23354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x0.f f23355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private s3.r f23356t;

    /* JADX INFO: compiled from: ExoHlsMediaSource.java */
    public static final class b implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.hls.f f23357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.source.hls.g f23358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g3.e f23359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HlsPlaylistTracker.a f23360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d3.d f23361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t f23362f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f23363g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f23364h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f23365i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f23366j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<StreamKey> f23367k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        private Object f23368l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f23369m;

        public b(a.InterfaceC0085a interfaceC0085a) {
            this(new com.google.android.exoplayer2.source.hls.c(interfaceC0085a));
        }

        @Override // d3.q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(x0 x0Var) {
            x0 x0VarA = x0Var;
            com.google.android.exoplayer2.util.a.e(x0VarA.f6853b);
            g3.e cVar = this.f23359c;
            List<StreamKey> list = x0VarA.f6853b.f6910e.isEmpty() ? this.f23367k : x0VarA.f6853b.f6910e;
            if (!list.isEmpty()) {
                cVar = new g3.c(cVar, list);
            }
            x0.g gVar = x0VarA.f6853b;
            boolean z11 = gVar.f6913h == null && this.f23368l != null;
            boolean z12 = gVar.f6910e.isEmpty() && !list.isEmpty();
            if (z11 && z12) {
                x0VarA = x0Var.a().l(this.f23368l).j(list).a();
            } else if (z11) {
                x0VarA = x0Var.a().l(this.f23368l).a();
            } else if (z12) {
                x0VarA = x0Var.a().j(list).a();
            }
            x0 x0Var2 = x0VarA;
            com.google.android.exoplayer2.source.hls.f fVar = this.f23357a;
            com.google.android.exoplayer2.source.hls.g gVar2 = this.f23358b;
            d3.d dVar = this.f23361e;
            r rVarA = this.f23362f.a(x0Var2);
            com.google.android.exoplayer2.upstream.i iVar = this.f23363g;
            return new g(x0Var2, fVar, gVar2, dVar, rVarA, iVar, this.f23360d.a(this.f23357a, iVar, cVar), this.f23369m, this.f23364h, this.f23365i, this.f23366j);
        }

        public b c(@Nullable com.google.android.exoplayer2.source.hls.g gVar) {
            if (gVar == null) {
                gVar = com.google.android.exoplayer2.source.hls.g.f5434a;
            }
            this.f23358b = gVar;
            return this;
        }

        public b d(@Nullable g3.e eVar) {
            if (eVar == null) {
                eVar = new g3.a();
            }
            this.f23359c = eVar;
            return this;
        }

        public b(com.google.android.exoplayer2.source.hls.f fVar) {
            this.f23357a = (com.google.android.exoplayer2.source.hls.f) com.google.android.exoplayer2.util.a.e(fVar);
            this.f23362f = new com.google.android.exoplayer2.drm.j();
            this.f23359c = new g3.a();
            this.f23360d = com.google.android.exoplayer2.source.hls.playlist.a.f5552w;
            this.f23358b = com.google.android.exoplayer2.source.hls.g.f5434a;
            this.f23363g = new com.google.android.exoplayer2.upstream.g();
            this.f23361e = new d3.f();
            this.f23365i = 1;
            this.f23367k = Collections.emptyList();
            this.f23369m = -9223372036854775807L;
        }
    }

    static {
        t0.a("goog.exo.hls");
    }

    private d3.t A(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11, long j12, d dVar2) {
        long jB = dVar.f5607h - this.f23352p.b();
        long j13 = dVar.f5614o ? jB + dVar.f5620u : -9223372036854775807L;
        long jE = E(dVar);
        long j14 = this.f23355s.f6901a;
        H(s0.r(j14 != -9223372036854775807L ? com.google.android.exoplayer2.i.d(j14) : G(dVar, jE), jE, dVar.f5620u + jE));
        return new d3.t(j11, j12, -9223372036854775807L, j13, dVar.f5620u, jB, F(dVar, jE), true, !dVar.f5614o, dVar.f5603d == 2 && dVar.f5605f, dVar2, this.f23354r, this.f23355s);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private d3.t B(com.google.android.exoplayer2.source.hls.playlist.d r25, long r26, long r28, com.tplink.iot.Utils.hls.extension.d r30) {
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
            com.google.android.exoplayer2.x0 r2 = r0.f23354r
            r22 = r2
            r23 = 0
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.hls.extension.g.B(com.google.android.exoplayer2.source.hls.playlist.d, long, long, com.tplink.iot.Utils.hls.extension.d):d3.t");
    }

    @Nullable
    private static d.b C(List<d.b> list, long j11) {
        d.b bVar = null;
        for (int i11 = 0; i11 < list.size(); i11++) {
            d.b bVar2 = list.get(i11);
            long j12 = bVar2.f5633e;
            if (j12 > j11 || !bVar2.f5622q) {
                if (j12 > j11) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static d.C0081d D(List<d.C0081d> list, long j11) {
        return list.get(s0.g(list, Long.valueOf(j11), true, true));
    }

    private long E(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        if (dVar.f5615p) {
            return com.google.android.exoplayer2.i.d(s0.U(this.f23353q)) - dVar.e();
        }
        return 0L;
    }

    private long F(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11) {
        long jD = dVar.f5604e;
        if (jD == -9223372036854775807L) {
            jD = (dVar.f5620u + j11) - com.google.android.exoplayer2.i.d(this.f23355s.f6901a);
        }
        if (dVar.f5606g) {
            return jD;
        }
        d.b bVarC = C(dVar.f5618s, jD);
        if (bVarC != null) {
            return bVarC.f5633e;
        }
        if (dVar.f5617r.isEmpty()) {
            return 0L;
        }
        d.C0081d c0081dD = D(dVar.f5617r, jD);
        d.b bVarC2 = C(c0081dD.f5628r, jD);
        return bVarC2 != null ? bVarC2.f5633e : c0081dD.f5633e;
    }

    private static long G(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11) {
        long j12;
        d.f fVar = dVar.f5621v;
        long j13 = dVar.f5604e;
        if (j13 != -9223372036854775807L) {
            j12 = dVar.f5620u - j13;
        } else {
            long j14 = fVar.f5643d;
            if (j14 == -9223372036854775807L || dVar.f5613n == -9223372036854775807L) {
                long j15 = fVar.f5642c;
                j12 = j15 != -9223372036854775807L ? j15 : dVar.f5612m * 3;
            } else {
                j12 = j14;
            }
        }
        return j12 + j11;
    }

    private void H(long j11) {
        long jE = com.google.android.exoplayer2.i.e(j11);
        if (jE != this.f23355s.f6901a) {
            this.f23355s = this.f23354r.a().g(jE).a().f6854c;
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f23354r;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void d() throws IOException {
        this.f23352p.k();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.c
    public void f(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        long jE = dVar.f5615p ? com.google.android.exoplayer2.i.e(dVar.f5607h) : -9223372036854775807L;
        int i11 = dVar.f5603d;
        long j11 = (i11 == 2 || i11 == 1) ? jE : -9223372036854775807L;
        d dVar2 = new d((com.google.android.exoplayer2.source.hls.playlist.c) com.google.android.exoplayer2.util.a.e(this.f23352p.c()), dVar);
        y(this.f23352p.i() ? A(dVar, j11, jE, dVar2) : B(dVar, j11, jE, dVar2));
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(com.google.android.exoplayer2.source.j jVar) {
        ((f) jVar).B();
    }

    @Override // com.google.android.exoplayer2.source.k
    public com.google.android.exoplayer2.source.j j(k.a aVar, s3.b bVar, long j11) {
        l.a aVarT = t(aVar);
        return new f(this.f23343g, this.f23352p, this.f23345i, this.f23356t, this.f23347k, r(aVar), this.f23348l, aVarT, bVar, this.f23346j, this.f23349m, this.f23350n, this.f23351o);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r rVar) {
        this.f23356t = rVar;
        this.f23347k.prepare();
        this.f23352p.d(this.f23344h.f6906a, t(null), this);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void z() {
        this.f23352p.stop();
        this.f23347k.release();
    }

    private g(x0 x0Var, com.google.android.exoplayer2.source.hls.f fVar, com.google.android.exoplayer2.source.hls.g gVar, d3.d dVar, r rVar, com.google.android.exoplayer2.upstream.i iVar, HlsPlaylistTracker hlsPlaylistTracker, long j11, boolean z11, int i11, boolean z12) {
        this.f23344h = (x0.g) com.google.android.exoplayer2.util.a.e(x0Var.f6853b);
        this.f23354r = x0Var;
        this.f23355s = x0Var.f6854c;
        this.f23345i = fVar;
        this.f23343g = gVar;
        this.f23346j = dVar;
        this.f23347k = rVar;
        this.f23348l = iVar;
        this.f23352p = hlsPlaylistTracker;
        this.f23353q = j11;
        this.f23349m = z11;
        this.f23350n = i11;
        this.f23351o = z12;
    }
}
