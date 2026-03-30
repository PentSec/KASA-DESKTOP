package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final u1 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(u1 timeline, int windowIndex, long positionMs) {
        this.timeline = timeline;
        this.windowIndex = windowIndex;
        this.positionMs = positionMs;
    }
}
