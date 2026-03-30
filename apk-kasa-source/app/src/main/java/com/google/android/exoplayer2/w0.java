package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: classes.dex */
public interface w0 {
    void b();

    boolean c();

    void d(m1[] renderers, TrackGroupArray trackGroups, com.google.android.exoplayer2.trackselection.b[] trackSelections);

    void e();

    boolean f(long playbackPositionUs, long bufferedDurationUs, float playbackSpeed);

    long g();

    s3.b getAllocator();

    boolean h(long bufferedDurationUs, float playbackSpeed, boolean rebuffering, long targetLiveOffsetUs);

    void i();
}
