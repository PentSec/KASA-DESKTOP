package com.google.android.exoplayer2.util;

import android.media.MediaFormat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MediaFormatUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static void a(MediaFormat format, String key, @Nullable byte[] value) {
        if (value != null) {
            format.setByteBuffer(key, ByteBuffer.wrap(value));
        }
    }

    public static void b(MediaFormat format, @Nullable ColorInfo colorInfo) {
        if (colorInfo != null) {
            d(format, "color-transfer", colorInfo.f6730c);
            d(format, "color-standard", colorInfo.f6728a);
            d(format, "color-range", colorInfo.f6729b);
            a(format, "hdr-static-info", colorInfo.f6731d);
        }
    }

    public static void c(MediaFormat format, String key, float value) {
        if (value != -1.0f) {
            format.setFloat(key, value);
        }
    }

    public static void d(MediaFormat format, String key, int value) {
        if (value != -1) {
            format.setInteger(key, value);
        }
    }

    public static void e(MediaFormat format, List<byte[]> csdBuffers) {
        for (int i11 = 0; i11 < csdBuffers.size(); i11++) {
            StringBuilder sb2 = new StringBuilder(15);
            sb2.append("csd-");
            sb2.append(i11);
            format.setByteBuffer(sb2.toString(), ByteBuffer.wrap(csdBuffers.get(i11)));
        }
    }
}
