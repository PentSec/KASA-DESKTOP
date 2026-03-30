package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.u0;
import d3.s;
import java.io.IOException;

/* JADX INFO: compiled from: HlsSampleStream.java */
/* JADX INFO: loaded from: classes.dex */
final class l implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f5473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5474c = -1;

    public l(p sampleStreamWrapper, int trackGroupIndex) {
        this.f5473b = sampleStreamWrapper;
        this.f5472a = trackGroupIndex;
    }

    private boolean e() {
        int i11 = this.f5474c;
        return (i11 == -1 || i11 == -3 || i11 == -2) ? false : true;
    }

    @Override // d3.s
    public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
        if (this.f5474c == -3) {
            buffer.addFlag(4);
            return -4;
        }
        if (e()) {
            return this.f5473b.d0(this.f5474c, formatHolder, buffer, readFlags);
        }
        return -3;
    }

    @Override // d3.s
    public void b() throws IOException {
        int i11 = this.f5474c;
        if (i11 == -2) {
            throw new SampleQueueMappingException(this.f5473b.n().a(this.f5472a).a(0).f4038q);
        }
        if (i11 == -1) {
            this.f5473b.T();
        } else if (i11 != -3) {
            this.f5473b.U(i11);
        }
    }

    @Override // d3.s
    public int c(long positionUs) {
        if (e()) {
            return this.f5473b.n0(this.f5474c, positionUs);
        }
        return 0;
    }

    public void d() {
        com.google.android.exoplayer2.util.a.a(this.f5474c == -1);
        this.f5474c = this.f5473b.y(this.f5472a);
    }

    public void f() {
        if (this.f5474c != -1) {
            this.f5473b.o0(this.f5472a);
            this.f5474c = -1;
        }
    }

    @Override // d3.s
    public boolean isReady() {
        return this.f5474c == -3 || (e() && this.f5473b.Q(this.f5474c));
    }
}
