package com.tplink.iot.Utils.hls.extension;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
import com.google.android.exoplayer2.u0;
import d3.s;
import java.io.IOException;

/* JADX INFO: compiled from: ExoHlsSampleStream.java */
/* JADX INFO: loaded from: classes3.dex */
final class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f23371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23372c = -1;

    public h(l lVar, int i11) {
        this.f23371b = lVar;
        this.f23370a = i11;
    }

    private boolean e() {
        int i11 = this.f23372c;
        return (i11 == -1 || i11 == -3 || i11 == -2) ? false : true;
    }

    @Override // d3.s
    public int a(u0 u0Var, DecoderInputBuffer decoderInputBuffer, int i11) {
        if (this.f23372c == -3) {
            decoderInputBuffer.addFlag(4);
            return -4;
        }
        if (e()) {
            return this.f23371b.d0(this.f23372c, u0Var, decoderInputBuffer, i11);
        }
        return -3;
    }

    @Override // d3.s
    public void b() throws IOException {
        int i11 = this.f23372c;
        if (i11 == -2) {
            throw new SampleQueueMappingException(this.f23371b.n().a(this.f23370a).a(0).f4038q);
        }
        if (i11 == -1) {
            this.f23371b.T();
        } else if (i11 != -3) {
            this.f23371b.U(i11);
        }
    }

    @Override // d3.s
    public int c(long j11) {
        if (e()) {
            return this.f23371b.n0(this.f23372c, j11);
        }
        return 0;
    }

    public void d() {
        com.google.android.exoplayer2.util.a.a(this.f23372c == -1);
        this.f23372c = this.f23371b.y(this.f23370a);
    }

    public void f() {
        if (this.f23372c != -1) {
            this.f23371b.o0(this.f23370a);
            this.f23372c = -1;
        }
    }

    @Override // d3.s
    public boolean isReady() {
        return this.f23372c == -3 || (e() && this.f23371b.Q(this.f23372c));
    }
}
