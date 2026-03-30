package com.google.android.exoplayer2.source.hls;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.o0;
import java.io.IOException;
import k2.v;
import t2.h0;

/* JADX INFO: compiled from: BundledHlsMediaChunkExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v f5396d = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final k2.h f5397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Format f5398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0 f5399c;

    public b(k2.h extractor, Format masterPlaylistFormat, o0 timestampAdjuster) {
        this.f5397a = extractor;
        this.f5398b = masterPlaylistFormat;
        this.f5399c = timestampAdjuster;
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public boolean a(k2.i extractorInput) throws IOException {
        return this.f5397a.f(extractorInput, f5396d) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public void b(k2.j extractorOutput) {
        this.f5397a.b(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public void c() {
        this.f5397a.a(0L, 0L);
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public boolean d() {
        k2.h hVar = this.f5397a;
        return (hVar instanceof h0) || (hVar instanceof r2.g);
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public boolean e() {
        k2.h hVar = this.f5397a;
        return (hVar instanceof t2.h) || (hVar instanceof t2.b) || (hVar instanceof t2.e) || (hVar instanceof q2.f);
    }

    @Override // com.google.android.exoplayer2.source.hls.j
    public j f() {
        k2.h fVar;
        com.google.android.exoplayer2.util.a.g(!d());
        k2.h hVar = this.f5397a;
        if (hVar instanceof r) {
            fVar = new r(this.f5398b.f4028c, this.f5399c);
        } else if (hVar instanceof t2.h) {
            fVar = new t2.h();
        } else if (hVar instanceof t2.b) {
            fVar = new t2.b();
        } else if (hVar instanceof t2.e) {
            fVar = new t2.e();
        } else {
            if (!(hVar instanceof q2.f)) {
                String simpleName = this.f5397a.getClass().getSimpleName();
                throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
            }
            fVar = new q2.f();
        }
        return new b(fVar, this.f5398b, this.f5399c);
    }
}
