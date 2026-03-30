package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k2.w;

/* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class r implements j, k2.j, Loader.b<a>, Loader.f, v.d {
    private static final Map<String, String> M1 = K();
    private static final Format V1 = new Format.b().S("icy").e0("application/x-icy").E();
    private boolean B;
    private boolean H;
    private boolean I;
    private e L;
    private k2.w M;
    private boolean Q;
    private boolean X;
    private boolean Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f5691b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private long f5692b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f5693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l.a f5695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.a f5696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f5697g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s3.b f5698i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final String f5700k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f5701o;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f5704p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f5705q;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f5709v1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private j.a f5711x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f5712x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private IcyHeaders f5713y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f5714y1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Loader f5702p = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.f f5706r = new com.google.android.exoplayer2.util.f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f5707s = new Runnable() { // from class: com.google.android.exoplayer2.source.o
        @Override // java.lang.Runnable
        public final void run() {
            this.f5686a.S();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f5708v = new Runnable() { // from class: com.google.android.exoplayer2.source.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f5687a.Q();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Handler f5710w = s0.w();
    private d[] A = new d[0];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private v[] f5715z = new v[0];

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f5699i1 = -9223372036854775807L;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f5703p0 = -1;
    private long P = -9223372036854775807L;
    private int W = 1;

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    final class a implements Loader.e, g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f5717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s3.p f5718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n f5719d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k2.j f5720e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.f f5721f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f5723h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f5725j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        private k2.y f5728m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f5729n;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final k2.v f5722g = new k2.v();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f5724i = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f5727l = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f5716a = d3.h.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.b f5726k = j(0);

        public a(Uri uri, com.google.android.exoplayer2.upstream.a dataSource, n progressiveMediaExtractor, k2.j extractorOutput, com.google.android.exoplayer2.util.f loadCondition) {
            this.f5717b = uri;
            this.f5718c = new s3.p(dataSource);
            this.f5719d = progressiveMediaExtractor;
            this.f5720e = extractorOutput;
            this.f5721f = loadCondition;
        }

        private com.google.android.exoplayer2.upstream.b j(long position) {
            return new b.C0086b().i(this.f5717b).h(position).f(r.this.f5700k).b(6).e(r.M1).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(long position, long timeUs) {
            this.f5722g.f80553a = position;
            this.f5725j = timeUs;
            this.f5724i = true;
            this.f5729n = false;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException {
            int iC = 0;
            while (iC == 0 && !this.f5723h) {
                try {
                    long j11 = this.f5722g.f80553a;
                    com.google.android.exoplayer2.upstream.b bVarJ = j(j11);
                    this.f5726k = bVarJ;
                    long jA = this.f5718c.a(bVarJ);
                    this.f5727l = jA;
                    if (jA != -1) {
                        this.f5727l = jA + j11;
                    }
                    r.this.f5713y = IcyHeaders.a(this.f5718c.b());
                    s3.f gVar = this.f5718c;
                    if (r.this.f5713y != null && r.this.f5713y.f4916f != -1) {
                        gVar = new g(this.f5718c, r.this.f5713y.f4916f, this);
                        k2.y yVarN = r.this.N();
                        this.f5728m = yVarN;
                        yVarN.d(r.V1);
                    }
                    long jB = j11;
                    this.f5719d.d(gVar, this.f5717b, this.f5718c.b(), j11, this.f5727l, this.f5720e);
                    if (r.this.f5713y != null) {
                        this.f5719d.e();
                    }
                    if (this.f5724i) {
                        this.f5719d.a(jB, this.f5725j);
                        this.f5724i = false;
                    }
                    while (true) {
                        long j12 = jB;
                        while (iC == 0 && !this.f5723h) {
                            try {
                                this.f5721f.a();
                                iC = this.f5719d.c(this.f5722g);
                                jB = this.f5719d.b();
                                if (jB > r.this.f5701o + j12) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f5721f.c();
                        r.this.f5710w.post(r.this.f5708v);
                    }
                    if (iC == 1) {
                        iC = 0;
                    } else if (this.f5719d.b() != -1) {
                        this.f5722g.f80553a = this.f5719d.b();
                    }
                    s0.m(this.f5718c);
                } catch (Throwable th2) {
                    if (iC != 1 && this.f5719d.b() != -1) {
                        this.f5722g.f80553a = this.f5719d.b();
                    }
                    s0.m(this.f5718c);
                    throw th2;
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.g.a
        public void b(d0 metadata) {
            long jMax = !this.f5729n ? this.f5725j : Math.max(r.this.M(), this.f5725j);
            int iA = metadata.a();
            k2.y yVar = (k2.y) com.google.android.exoplayer2.util.a.e(this.f5728m);
            yVar.b(metadata, iA);
            yVar.a(jMax, 1, iA, 0, null);
            this.f5729n = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void c() {
            this.f5723h = true;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    interface b {
        void l(long durationUs, boolean isSeekable, boolean isLive);
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private final class c implements d3.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5731a;

        public c(int track) {
            this.f5731a = track;
        }

        @Override // d3.s
        public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
            return r.this.b0(this.f5731a, formatHolder, buffer, readFlags);
        }

        @Override // d3.s
        public void b() throws IOException {
            r.this.W(this.f5731a);
        }

        @Override // d3.s
        public int c(long positionUs) {
            return r.this.f0(this.f5731a, positionUs);
        }

        @Override // d3.s
        public boolean isReady() {
            return r.this.P(this.f5731a);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5734b;

        public d(int id2, boolean isIcyTrack) {
            this.f5733a = id2;
            this.f5734b = isIcyTrack;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f5733a == dVar.f5733a && this.f5734b == dVar.f5734b;
        }

        public int hashCode() {
            return (this.f5733a * 31) + (this.f5734b ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TrackGroupArray f5735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f5736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f5737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f5738d;

        public e(TrackGroupArray tracks, boolean[] trackIsAudioVideoFlags) {
            this.f5735a = tracks;
            this.f5736b = trackIsAudioVideoFlags;
            int i11 = tracks.f5269a;
            this.f5737c = new boolean[i11];
            this.f5738d = new boolean[i11];
        }
    }

    public r(Uri uri, com.google.android.exoplayer2.upstream.a dataSource, n progressiveMediaExtractor, com.google.android.exoplayer2.drm.r drmSessionManager, q.a drmEventDispatcher, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, l.a mediaSourceEventDispatcher, b listener, s3.b allocator, @Nullable String customCacheKey, int continueLoadingCheckIntervalBytes) {
        this.f5690a = uri;
        this.f5691b = dataSource;
        this.f5693c = drmSessionManager;
        this.f5696f = drmEventDispatcher;
        this.f5694d = loadErrorHandlingPolicy;
        this.f5695e = mediaSourceEventDispatcher;
        this.f5697g = listener;
        this.f5698i = allocator;
        this.f5700k = customCacheKey;
        this.f5701o = continueLoadingCheckIntervalBytes;
        this.f5705q = progressiveMediaExtractor;
    }

    private void H() {
        com.google.android.exoplayer2.util.a.g(this.H);
        com.google.android.exoplayer2.util.a.e(this.L);
        com.google.android.exoplayer2.util.a.e(this.M);
    }

    private boolean I(a loadable, int currentExtractedSampleCount) {
        k2.w wVar;
        if (this.f5703p0 != -1 || ((wVar = this.M) != null && wVar.i() != -9223372036854775807L)) {
            this.f5709v1 = currentExtractedSampleCount;
            return true;
        }
        if (this.H && !h0()) {
            this.f5704p1 = true;
            return false;
        }
        this.Y = this.H;
        this.f5692b1 = 0L;
        this.f5709v1 = 0;
        for (v vVar : this.f5715z) {
            vVar.Q();
        }
        loadable.k(0L, 0L);
        return true;
    }

    private void J(a loadable) {
        if (this.f5703p0 == -1) {
            this.f5703p0 = loadable.f5727l;
        }
    }

    private static Map<String, String> K() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int L() {
        int iB = 0;
        for (v vVar : this.f5715z) {
            iB += vVar.B();
        }
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long M() {
        long jMax = Long.MIN_VALUE;
        for (v vVar : this.f5715z) {
            jMax = Math.max(jMax, vVar.u());
        }
        return jMax;
    }

    private boolean O() {
        return this.f5699i1 != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        if (this.f5714y1) {
            return;
        }
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5711x)).m(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.f5714y1 || this.H || !this.B || this.M == null) {
            return;
        }
        for (v vVar : this.f5715z) {
            if (vVar.A() == null) {
                return;
            }
        }
        this.f5706r.c();
        int length = this.f5715z.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 < length; i11++) {
            Format formatE = (Format) com.google.android.exoplayer2.util.a.e(this.f5715z[i11].A());
            String str = formatE.f4038q;
            boolean zO = com.google.android.exoplayer2.util.w.o(str);
            boolean z11 = zO || com.google.android.exoplayer2.util.w.q(str);
            zArr[i11] = z11;
            this.I = z11 | this.I;
            IcyHeaders icyHeaders = this.f5713y;
            if (icyHeaders != null) {
                if (zO || this.A[i11].f5734b) {
                    Metadata metadata = formatE.f4035o;
                    formatE = formatE.a().X(metadata == null ? new Metadata(icyHeaders) : metadata.a(icyHeaders)).E();
                }
                if (zO && formatE.f4031f == -1 && formatE.f4032g == -1 && icyHeaders.f4911a != -1) {
                    formatE = formatE.a().G(icyHeaders.f4911a).E();
                }
            }
            trackGroupArr[i11] = new TrackGroup(formatE.b(this.f5693c.c(formatE)));
        }
        this.L = new e(new TrackGroupArray(trackGroupArr), zArr);
        this.H = true;
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5711x)).o(this);
    }

    private void T(int track) {
        H();
        e eVar = this.L;
        boolean[] zArr = eVar.f5738d;
        if (zArr[track]) {
            return;
        }
        Format formatA = eVar.f5735a.a(track).a(0);
        this.f5695e.i(com.google.android.exoplayer2.util.w.k(formatA.f4038q), formatA, 0, null, this.f5692b1);
        zArr[track] = true;
    }

    private void U(int track) {
        H();
        boolean[] zArr = this.L.f5736b;
        if (this.f5704p1 && zArr[track]) {
            if (this.f5715z[track].F(false)) {
                return;
            }
            this.f5699i1 = 0L;
            this.f5704p1 = false;
            this.Y = true;
            this.f5692b1 = 0L;
            this.f5709v1 = 0;
            for (v vVar : this.f5715z) {
                vVar.Q();
            }
            ((j.a) com.google.android.exoplayer2.util.a.e(this.f5711x)).m(this);
        }
    }

    private k2.y a0(d id2) {
        int length = this.f5715z.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (id2.equals(this.A[i11])) {
                return this.f5715z[i11];
            }
        }
        v vVarK = v.k(this.f5698i, this.f5710w.getLooper(), this.f5693c, this.f5696f);
        vVarK.X(this);
        int i12 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.A, i12);
        dVarArr[length] = id2;
        this.A = (d[]) s0.k(dVarArr);
        v[] vVarArr = (v[]) Arrays.copyOf(this.f5715z, i12);
        vVarArr[length] = vVarK;
        this.f5715z = (v[]) s0.k(vVarArr);
        return vVarK;
    }

    private boolean d0(boolean[] trackIsAudioVideoFlags, long positionUs) {
        int length = this.f5715z.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!this.f5715z[i11].T(positionUs, false) && (trackIsAudioVideoFlags[i11] || !this.I)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void R(k2.w seekMap) {
        this.M = this.f5713y == null ? seekMap : new w.b(-9223372036854775807L);
        this.P = seekMap.i();
        boolean z11 = this.f5703p0 == -1 && seekMap.i() == -9223372036854775807L;
        this.Q = z11;
        this.W = z11 ? 7 : 1;
        this.f5697g.l(this.P, seekMap.e(), this.Q);
        if (this.H) {
            return;
        }
        S();
    }

    private void g0() {
        a aVar = new a(this.f5690a, this.f5691b, this.f5705q, this, this.f5706r);
        if (this.H) {
            com.google.android.exoplayer2.util.a.g(O());
            long j11 = this.P;
            if (j11 != -9223372036854775807L && this.f5699i1 > j11) {
                this.f5712x1 = true;
                this.f5699i1 = -9223372036854775807L;
                return;
            }
            aVar.k(((k2.w) com.google.android.exoplayer2.util.a.e(this.M)).d(this.f5699i1).f80554a.f80560b, this.f5699i1);
            for (v vVar : this.f5715z) {
                vVar.V(this.f5699i1);
            }
            this.f5699i1 = -9223372036854775807L;
        }
        this.f5709v1 = L();
        this.f5695e.A(new d3.h(aVar.f5716a, aVar.f5726k, this.f5702p.n(aVar, this, this.f5694d.d(this.W))), 1, -1, null, 0, null, aVar.f5725j, this.P);
    }

    private boolean h0() {
        return this.Y || O();
    }

    k2.y N() {
        return a0(new d(0, true));
    }

    boolean P(int track) {
        return !h0() && this.f5715z[track].F(this.f5712x1);
    }

    void V() throws IOException {
        this.f5702p.k(this.f5694d.d(this.W));
    }

    void W(int sampleQueueIndex) throws IOException {
        this.f5715z[sampleQueueIndex].I();
        V();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public void o(a loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released) {
        s3.p pVar = loadable.f5718c;
        d3.h hVar = new d3.h(loadable.f5716a, loadable.f5726k, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, pVar.n());
        this.f5694d.c(loadable.f5716a);
        this.f5695e.r(hVar, 1, -1, null, 0, null, loadable.f5725j, this.P);
        if (released) {
            return;
        }
        J(loadable);
        for (v vVar : this.f5715z) {
            vVar.Q();
        }
        if (this.Z > 0) {
            ((j.a) com.google.android.exoplayer2.util.a.e(this.f5711x)).m(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void p(a loadable, long elapsedRealtimeMs, long loadDurationMs) {
        k2.w wVar;
        if (this.P == -9223372036854775807L && (wVar = this.M) != null) {
            boolean zE = wVar.e();
            long jM = M();
            long j11 = jM == Long.MIN_VALUE ? 0L : jM + WorkRequest.MIN_BACKOFF_MILLIS;
            this.P = j11;
            this.f5697g.l(j11, zE, this.Q);
        }
        s3.p pVar = loadable.f5718c;
        d3.h hVar = new d3.h(loadable.f5716a, loadable.f5726k, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, pVar.n());
        this.f5694d.c(loadable.f5716a);
        this.f5695e.u(hVar, 1, -1, null, 0, null, loadable.f5725j, this.P);
        J(loadable);
        this.f5712x1 = true;
        ((j.a) com.google.android.exoplayer2.util.a.e(this.f5711x)).m(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public Loader.c s(a loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount) {
        boolean z11;
        a aVar;
        Loader.c cVarG;
        J(loadable);
        s3.p pVar = loadable.f5718c;
        d3.h hVar = new d3.h(loadable.f5716a, loadable.f5726k, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, pVar.n());
        long jA = this.f5694d.a(new i.c(hVar, new d3.i(1, -1, null, 0, null, com.google.android.exoplayer2.i.e(loadable.f5725j), com.google.android.exoplayer2.i.e(this.P)), error, errorCount));
        if (jA == -9223372036854775807L) {
            cVarG = Loader.f6378g;
        } else {
            int iL = L();
            if (iL > this.f5709v1) {
                aVar = loadable;
                z11 = true;
            } else {
                z11 = false;
                aVar = loadable;
            }
            cVarG = I(aVar, iL) ? Loader.g(z11, jA) : Loader.f6377f;
        }
        boolean z12 = !cVarG.c();
        this.f5695e.w(hVar, 1, -1, null, 0, null, loadable.f5725j, this.P, error, z12);
        if (z12) {
            this.f5694d.c(loadable.f5716a);
        }
        return cVarG;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f5702p.i() && this.f5706r.d();
    }

    @Override // com.google.android.exoplayer2.source.v.d
    public void b(Format format) {
        this.f5710w.post(this.f5707s);
    }

    int b0(int sampleQueueIndex, u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
        if (h0()) {
            return -3;
        }
        T(sampleQueueIndex);
        int iN = this.f5715z[sampleQueueIndex].N(formatHolder, buffer, readFlags, this.f5712x1);
        if (iN == -3) {
            U(sampleQueueIndex);
        }
        return iN;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long playbackPositionUs) {
        if (this.f5712x1 || this.f5702p.h() || this.f5704p1) {
            return false;
        }
        if (this.H && this.Z == 0) {
            return false;
        }
        boolean zE = this.f5706r.e();
        if (this.f5702p.i()) {
            return zE;
        }
        g0();
        return true;
    }

    public void c0() {
        if (this.H) {
            for (v vVar : this.f5715z) {
                vVar.M();
            }
        }
        this.f5702p.m(this);
        this.f5710w.removeCallbacksAndMessages(null);
        this.f5711x = null;
        this.f5714y1 = true;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        long jM;
        H();
        boolean[] zArr = this.L.f5736b;
        if (this.f5712x1) {
            return Long.MIN_VALUE;
        }
        if (O()) {
            return this.f5699i1;
        }
        if (this.I) {
            int length = this.f5715z.length;
            jM = Long.MAX_VALUE;
            for (int i11 = 0; i11 < length; i11++) {
                if (zArr[i11] && !this.f5715z[i11].E()) {
                    jM = Math.min(jM, this.f5715z[i11].u());
                }
            }
        } else {
            jM = Long.MAX_VALUE;
        }
        if (jM == LocationRequestCompat.PASSIVE_INTERVAL) {
            jM = M();
        }
        return jM == Long.MIN_VALUE ? this.f5692b1 : jM;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        if (this.Z == 0) {
            return Long.MIN_VALUE;
        }
        return d();
    }

    int f0(int track, long positionUs) {
        if (h0()) {
            return 0;
        }
        T(track);
        v vVar = this.f5715z[track];
        int iZ = vVar.z(positionUs, this.f5712x1);
        vVar.Y(iZ);
        if (iZ == 0) {
            U(track);
        }
        return iZ;
    }

    @Override // k2.j
    public void g(final k2.w seekMap) {
        this.f5710w.post(new Runnable() { // from class: com.google.android.exoplayer2.source.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f5688a.R(seekMap);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.j
    public long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs) {
        com.google.android.exoplayer2.trackselection.b bVar;
        H();
        e eVar = this.L;
        TrackGroupArray trackGroupArray = eVar.f5735a;
        boolean[] zArr = eVar.f5737c;
        int i11 = this.Z;
        int i12 = 0;
        for (int i13 = 0; i13 < selections.length; i13++) {
            d3.s sVar = streams[i13];
            if (sVar != null && (selections[i13] == null || !mayRetainStreamFlags[i13])) {
                int i14 = ((c) sVar).f5731a;
                com.google.android.exoplayer2.util.a.g(zArr[i14]);
                this.Z--;
                zArr[i14] = false;
                streams[i13] = null;
            }
        }
        boolean z11 = !this.X ? positionUs == 0 : i11 != 0;
        for (int i15 = 0; i15 < selections.length; i15++) {
            if (streams[i15] == null && (bVar = selections[i15]) != null) {
                com.google.android.exoplayer2.util.a.g(bVar.length() == 1);
                com.google.android.exoplayer2.util.a.g(bVar.a(0) == 0);
                int iB = trackGroupArray.b(bVar.h());
                com.google.android.exoplayer2.util.a.g(!zArr[iB]);
                this.Z++;
                zArr[iB] = true;
                streams[i15] = new c(iB);
                streamResetFlags[i15] = true;
                if (!z11) {
                    v vVar = this.f5715z[iB];
                    z11 = (vVar.T(positionUs, true) || vVar.x() == 0) ? false : true;
                }
            }
        }
        if (this.Z == 0) {
            this.f5704p1 = false;
            this.Y = false;
            if (this.f5702p.i()) {
                v[] vVarArr = this.f5715z;
                int length = vVarArr.length;
                while (i12 < length) {
                    vVarArr[i12].p();
                    i12++;
                }
                this.f5702p.e();
            } else {
                v[] vVarArr2 = this.f5715z;
                int length2 = vVarArr2.length;
                while (i12 < length2) {
                    vVarArr2[i12].Q();
                    i12++;
                }
            }
        } else if (z11) {
            positionUs = i(positionUs);
            while (i12 < streams.length) {
                if (streams[i12] != null) {
                    streamResetFlags[i12] = true;
                }
                i12++;
            }
        }
        this.X = true;
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long positionUs) {
        H();
        boolean[] zArr = this.L.f5736b;
        if (!this.M.e()) {
            positionUs = 0;
        }
        int i11 = 0;
        this.Y = false;
        this.f5692b1 = positionUs;
        if (O()) {
            this.f5699i1 = positionUs;
            return positionUs;
        }
        if (this.W != 7 && d0(zArr, positionUs)) {
            return positionUs;
        }
        this.f5704p1 = false;
        this.f5699i1 = positionUs;
        this.f5712x1 = false;
        if (this.f5702p.i()) {
            v[] vVarArr = this.f5715z;
            int length = vVarArr.length;
            while (i11 < length) {
                vVarArr[i11].p();
                i11++;
            }
            this.f5702p.e();
        } else {
            this.f5702p.f();
            v[] vVarArr2 = this.f5715z;
            int length2 = vVarArr2.length;
            while (i11 < length2) {
                vVarArr2[i11].Q();
                i11++;
            }
        }
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        if (!this.Y) {
            return -9223372036854775807L;
        }
        if (!this.f5712x1 && L() <= this.f5709v1) {
            return -9223372036854775807L;
        }
        this.Y = false;
        return this.f5692b1;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void k() {
        for (v vVar : this.f5715z) {
            vVar.O();
        }
        this.f5705q.release();
    }

    @Override // k2.j
    public void l() {
        this.B = true;
        this.f5710w.post(this.f5707s);
    }

    @Override // k2.j
    public k2.y m(int id2, int type) {
        return a0(new d(id2, false));
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        H();
        return this.L.f5735a;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        H();
        if (!this.M.e()) {
            return 0L;
        }
        w.a aVarD = this.M.d(positionUs);
        return seekParameters.a(positionUs, aVarD.f80554a.f80559a, aVarD.f80555b.f80559a);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        this.f5711x = callback;
        this.f5706r.e();
        g0();
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        V();
        if (this.f5712x1 && !this.H) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
        H();
        if (O()) {
            return;
        }
        boolean[] zArr = this.L.f5737c;
        int length = this.f5715z.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f5715z[i11].o(positionUs, toKeyframe, zArr[i11]);
        }
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
    }
}
