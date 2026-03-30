package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: RepeatModeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public static int a(int currentMode, int enabledModes) {
        for (int i11 = 1; i11 <= 2; i11++) {
            int i12 = (currentMode + i11) % 3;
            if (b(i12, enabledModes)) {
                return i12;
            }
        }
        return currentMode;
    }

    public static boolean b(int repeatMode, int enabledModes) {
        if (repeatMode != 0) {
            return repeatMode != 1 ? repeatMode == 2 && (enabledModes & 2) != 0 : (enabledModes & 1) != 0;
        }
        return true;
    }
}
