package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.i;

/* JADX INFO: compiled from: TrackSelectionUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static i.a a(b trackSelection) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = trackSelection.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (trackSelection.e(i12, jElapsedRealtime)) {
                i11++;
            }
        }
        return new i.a(1, 0, length, i11);
    }
}
