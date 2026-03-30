package com.google.android.exoplayer2;

import com.google.android.exoplayer2.x0;

/* JADX INFO: compiled from: LivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: classes.dex */
public interface v0 {
    void a(x0.f liveConfiguration);

    float b(long liveOffsetUs, long bufferedDurationUs);

    long c();

    void d();

    void e(long liveOffsetUs);
}
