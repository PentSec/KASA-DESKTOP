package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class y implements j, Loader.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f5804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.InterfaceC0085a f5805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final s3.r f5806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l.a f5808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TrackGroupArray f5809f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5811i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Format f5813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f5814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f5815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    byte[] f5816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f5817s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f5810g = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Loader f5812k = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    private final class b implements d3.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5819b;

        private b() {
        }

        private void d() {
            if (this.f5819b) {
                return;
            }
            y.this.f5808e.i(com.google.android.exoplayer2.util.w.k(y.this.f5813o.f4038q), y.this.f5813o, 0, null, 0L);
            this.f5819b = true;
        }

        @Override // d3.s
        public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
            d();
            y yVar = y.this;
            boolean z11 = yVar.f5815q;
            if (z11 && yVar.f5816r == null) {
                this.f5818a = 2;
            }
            int i11 = this.f5818a;
            if (i11 == 2) {
                buffer.addFlag(4);
                return -4;
            }
            if ((readFlags & 2) != 0 || i11 == 0) {
                formatHolder.f5972b = yVar.f5813o;
                this.f5818a = 1;
                return -5;
            }
            if (!z11) {
                return -3;
            }
            com.google.android.exoplayer2.util.a.e(yVar.f5816r);
            buffer.addFlag(1);
            buffer.f4385d = 0L;
            if ((readFlags & 4) == 0) {
                buffer.g(y.this.f5817s);
                ByteBuffer byteBuffer = buffer.f4383b;
                y yVar2 = y.this;
                byteBuffer.put(yVar2.f5816r, 0, yVar2.f5817s);
            }
            if ((readFlags & 1) == 0) {
                this.f5818a = 2;
            }
            return -4;
        }

        @Override // d3.s
        public void b() throws IOException {
            y yVar = y.this;
            if (yVar.f5814p) {
                return;
            }
            yVar.f5812k.j();
        }

        @Override // d3.s
        public int c(long positionUs) {
            d();
            if (positionUs <= 0 || this.f5818a == 2) {
                return 0;
            }
            this.f5818a = 2;
            return 1;
        }

        public void e() {
            if (this.f5818a == 2) {
                this.f5818a = 1;
            }
        }

        @Override // d3.s
        public boolean isReady() {
            return y.this.f5815q;
        }
    }

    public y(com.google.android.exoplayer2.upstream.b dataSpec, a.InterfaceC0085a dataSourceFactory, @Nullable s3.r transferListener, Format format, long durationUs, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, l.a eventDispatcher, boolean treatLoadErrorsAsEndOfStream) {
        this.f5804a = dataSpec;
        this.f5805b = dataSourceFactory;
        this.f5806c = transferListener;
        this.f5813o = format;
        this.f5811i = durationUs;
        this.f5807d = loadErrorHandlingPolicy;
        this.f5808e = eventDispatcher;
        this.f5814p = treatLoadErrorsAsEndOfStream;
        this.f5809f = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f5812k.i();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        if (this.f5815q || this.f5812k.i() || this.f5812k.h()) {
            return false;
        }
        com.google.android.exoplayer2.upstream.a aVarA = this.f5805b.a();
        s3.r rVar = this.f5806c;
        if (rVar != null) {
            aVarA.f(rVar);
        }
        c cVar = new c(this.f5804a, aVarA);
        this.f5808e.A(new d3.h(cVar.f5821a, this.f5804a, this.f5812k.n(cVar, this, this.f5807d.d(1))), 1, -1, this.f5813o, 0, null, 0L, this.f5811i);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        return this.f5815q ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        return (this.f5815q || this.f5812k.i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void o(c loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released) {
        s3.p pVar = loadable.f5823c;
        d3.h hVar = new d3.h(loadable.f5821a, loadable.f5822b, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, pVar.n());
        this.f5807d.c(loadable.f5821a);
        this.f5808e.r(hVar, 1, -1, null, 0, null, 0L, this.f5811i);
    }

    @Override // com.google.android.exoplayer2.source.j
    public long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs) {
        for (int i11 = 0; i11 < selections.length; i11++) {
            d3.s sVar = streams[i11];
            if (sVar != null && (selections[i11] == null || !mayRetainStreamFlags[i11])) {
                this.f5810g.remove(sVar);
                streams[i11] = null;
            }
            if (streams[i11] == null && selections[i11] != null) {
                b bVar = new b();
                this.f5810g.add(bVar);
                streams[i11] = bVar;
                streamResetFlags[i11] = true;
            }
        }
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long positionUs) {
        for (int i11 = 0; i11 < this.f5810g.size(); i11++) {
            this.f5810g.get(i11).e();
        }
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void p(c loadable, long elapsedRealtimeMs, long loadDurationMs) {
        this.f5817s = (int) loadable.f5823c.n();
        this.f5816r = (byte[]) com.google.android.exoplayer2.util.a.e(loadable.f5824d);
        this.f5815q = true;
        s3.p pVar = loadable.f5823c;
        d3.h hVar = new d3.h(loadable.f5821a, loadable.f5822b, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, this.f5817s);
        this.f5807d.c(loadable.f5821a);
        this.f5808e.u(hVar, 1, -1, this.f5813o, 0, null, 0L, this.f5811i);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Loader.c s(c loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount) {
        Loader.c cVarG;
        s3.p pVar = loadable.f5823c;
        d3.h hVar = new d3.h(loadable.f5821a, loadable.f5822b, pVar.o(), pVar.p(), elapsedRealtimeMs, loadDurationMs, pVar.n());
        long jA = this.f5807d.a(new i.c(hVar, new d3.i(1, -1, this.f5813o, 0, null, 0L, com.google.android.exoplayer2.i.e(this.f5811i)), error, errorCount));
        boolean z11 = jA == -9223372036854775807L || errorCount >= this.f5807d.d(1);
        if (this.f5814p && z11) {
            com.google.android.exoplayer2.util.s.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", error);
            this.f5815q = true;
            cVarG = Loader.f6377f;
        } else {
            cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f6378g;
        }
        Loader.c cVar = cVarG;
        boolean z12 = !cVar.c();
        this.f5808e.w(hVar, 1, -1, this.f5813o, 0, null, 0L, this.f5811i, error, z12);
        if (z12) {
            this.f5807d.c(loadable.f5821a);
        }
        return cVar;
    }

    public void m() {
        this.f5812k.l();
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return this.f5809f;
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        callback.o(this);
    }

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5821a = d3.h.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.upstream.b f5822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s3.p f5823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private byte[] f5824d;

        public c(com.google.android.exoplayer2.upstream.b dataSpec, com.google.android.exoplayer2.upstream.a dataSource) {
            this.f5822b = dataSpec;
            this.f5823c = new s3.p(dataSource);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException {
            this.f5823c.q();
            try {
                this.f5823c.a(this.f5822b);
                int i11 = 0;
                while (i11 != -1) {
                    int iN = (int) this.f5823c.n();
                    byte[] bArr = this.f5824d;
                    if (bArr == null) {
                        this.f5824d = new byte[1024];
                    } else if (iN == bArr.length) {
                        this.f5824d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    s3.p pVar = this.f5823c;
                    byte[] bArr2 = this.f5824d;
                    i11 = pVar.read(bArr2, iN, bArr2.length - iN);
                }
            } finally {
                s0.m(this.f5823c);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void c() {
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() {
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
    }
}
