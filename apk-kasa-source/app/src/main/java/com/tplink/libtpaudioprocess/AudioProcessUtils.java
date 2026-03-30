package com.tplink.libtpaudioprocess;

/* JADX INFO: loaded from: classes6.dex */
public class AudioProcessUtils {
    static {
        System.loadLibrary("audio_proc");
    }

    public static short[] a(short[] pcm, int len) {
        return nativeWatermark(pcm, len);
    }

    private static native short[] nativeWatermark(short[] pcm, int len);
}
