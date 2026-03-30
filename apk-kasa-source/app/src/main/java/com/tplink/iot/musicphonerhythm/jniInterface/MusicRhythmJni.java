package com.tplink.iot.musicphonerhythm.jniInterface;

import android.content.res.AssetManager;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmJni {
    static {
        System.loadLibrary("musicrhythm_process");
    }

    public static native short[] deinit(int i11);

    public static native float[] getAudioResult(float[] fArr, int i11);

    public static native int init(AssetManager assetManager, int i11);

    public static native int setConfig(int i11, int i12);
}
