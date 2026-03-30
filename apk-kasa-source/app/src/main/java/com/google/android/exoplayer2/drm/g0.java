package com.google.android.exoplayer2.drm;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: WidevineUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    private static long a(Map<String, String> keyStatus, String property) {
        if (keyStatus == null) {
            return -9223372036854775807L;
        }
        try {
            String str = keyStatus.get(property);
            if (str != null) {
                return Long.parseLong(str);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    @Nullable
    public static Pair<Long, Long> b(DrmSession drmSession) {
        Map<String, String> mapE = drmSession.e();
        if (mapE == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapE, "LicenseDurationRemaining")), Long.valueOf(a(mapE, "PlaybackDurationRemaining")));
    }
}
