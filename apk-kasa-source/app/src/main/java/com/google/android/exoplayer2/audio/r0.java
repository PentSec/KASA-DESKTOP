package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: WavUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public static int a(int type, int bitsPerSample) {
        if (type != 1) {
            if (type == 3) {
                return bitsPerSample == 32 ? 4 : 0;
            }
            if (type != 65534) {
                return 0;
            }
        }
        return s0.V(bitsPerSample);
    }
}
