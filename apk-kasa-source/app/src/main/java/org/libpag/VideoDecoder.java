package org.libpag;

import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class VideoDecoder {
    static {
        a.d("libpag");
    }

    public static native void RegisterSoftwareDecoderFactory(long j11);

    public static native void SetMaxHardwareDecoderCount(int i11);

    public static native void SetSoftwareToHardwareEnabled(boolean z11);
}
