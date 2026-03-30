package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.w;
import java.io.IOException;

/* JADX INFO: compiled from: MediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public interface j extends w {

    /* JADX INFO: compiled from: MediaPeriod.java */
    public interface a extends w.a<j> {
        void o(j mediaPeriod);
    }

    @Override // com.google.android.exoplayer2.source.w
    boolean a();

    @Override // com.google.android.exoplayer2.source.w
    boolean c(long positionUs);

    @Override // com.google.android.exoplayer2.source.w
    long d();

    @Override // com.google.android.exoplayer2.source.w
    void e(long positionUs);

    @Override // com.google.android.exoplayer2.source.w
    long f();

    long h(com.google.android.exoplayer2.trackselection.b[] selections, boolean[] mayRetainStreamFlags, d3.s[] streams, boolean[] streamResetFlags, long positionUs);

    long i(long positionUs);

    long j();

    TrackGroupArray n();

    long q(long positionUs, q1 seekParameters);

    void r(a callback, long positionUs);

    void t() throws IOException;

    void u(long positionUs, boolean toKeyframe);
}
