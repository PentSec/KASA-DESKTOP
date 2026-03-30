package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements j, j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a f5346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s3.b f5348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f5349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f5350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private j.a f5351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private a f5352g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5353i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f5354k = -9223372036854775807L;

    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(k.a mediaPeriodId, IOException exception);

        void b(k.a mediaPeriodId);
    }

    public h(k.a id2, s3.b allocator, long preparePositionUs) {
        this.f5346a = id2;
        this.f5348c = allocator;
        this.f5347b = preparePositionUs;
    }

    private long s(long preparePositionUs) {
        long j11 = this.f5354k;
        return j11 != -9223372036854775807L ? j11 : preparePositionUs;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        j jVar = this.f5350e;
        return jVar != null && jVar.a();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        j jVar = this.f5350e;
        return jVar != null && jVar.c(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        return ((j) s0.j(this.f5350e)).d();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
        ((j) s0.j(this.f5350e)).e(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        return ((j) s0.j(this.f5350e)).f();
    }

    @Override // com.google.android.exoplayer2.source.j
    public long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs) {
        long j11;
        long j12 = this.f5354k;
        if (j12 == -9223372036854775807L || positionUs != this.f5347b) {
            j11 = positionUs;
        } else {
            this.f5354k = -9223372036854775807L;
            j11 = j12;
        }
        return ((j) s0.j(this.f5350e)).h(selections, mayRetainStreamFlags, streams, streamResetFlags, j11);
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long positionUs) {
        return ((j) s0.j(this.f5350e)).i(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        return ((j) s0.j(this.f5350e)).j();
    }

    public void k(k.a id2) {
        long jS = s(this.f5347b);
        j jVarJ = ((k) com.google.android.exoplayer2.util.a.e(this.f5349d)).j(id2, this.f5348c, jS);
        this.f5350e = jVarJ;
        if (this.f5351f != null) {
            jVarJ.r(this, jS);
        }
    }

    public long l() {
        return this.f5354k;
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return ((j) s0.j(this.f5350e)).n();
    }

    @Override // com.google.android.exoplayer2.source.j.a
    public void o(j mediaPeriod) {
        ((j.a) s0.j(this.f5351f)).o(this);
        a aVar = this.f5352g;
        if (aVar != null) {
            aVar.b(this.f5346a);
        }
    }

    public long p() {
        return this.f5347b;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        return ((j) s0.j(this.f5350e)).q(positionUs, seekParameters);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        this.f5351f = callback;
        j jVar = this.f5350e;
        if (jVar != null) {
            jVar.r(this, s(this.f5347b));
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        try {
            j jVar = this.f5350e;
            if (jVar != null) {
                jVar.t();
            } else {
                k kVar = this.f5349d;
                if (kVar != null) {
                    kVar.d();
                }
            }
        } catch (IOException e11) {
            a aVar = this.f5352g;
            if (aVar == null) {
                throw e11;
            }
            if (this.f5353i) {
                return;
            }
            this.f5353i = true;
            aVar.a(this.f5346a, e11);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
        ((j) s0.j(this.f5350e)).u(positionUs, toKeyframe);
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void m(j source) {
        ((j.a) s0.j(this.f5351f)).m(this);
    }

    public void w(long preparePositionUs) {
        this.f5354k = preparePositionUs;
    }

    public void x() {
        if (this.f5350e != null) {
            ((k) com.google.android.exoplayer2.util.a.e(this.f5349d)).h(this.f5350e);
        }
    }

    public void y(k mediaSource) {
        com.google.android.exoplayer2.util.a.g(this.f5349d == null);
        this.f5349d = mediaSource;
    }
}
