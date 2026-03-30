package org.libpag;

import java.nio.ByteBuffer;
import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGImageLayer extends PAGLayer {
    static {
        a.d("libpag");
        nativeInit();
    }

    public PAGImageLayer(long j11) {
        super(j11);
    }

    public static PAGImageLayer Make(int i11, int i12, long j11) {
        long jNativeMake = nativeMake(i11, i12, j11);
        if (jNativeMake == 0) {
            return null;
        }
        return new PAGImageLayer(jNativeMake);
    }

    private static native void nativeInit();

    private static native long nativeMake(int i11, int i12, long j11);

    private native void replaceImage(long j11);

    public native long contentDuration();

    public native PAGVideoRange[] getVideoRanges();

    public native ByteBuffer imageBytes();

    public void replaceImage(PAGImage pAGImage) {
        replaceImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }
}
