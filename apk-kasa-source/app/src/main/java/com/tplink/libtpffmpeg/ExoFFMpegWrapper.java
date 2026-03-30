package com.tplink.libtpffmpeg;

import android.view.Surface;

/* JADX INFO: loaded from: classes6.dex */
public class ExoFFMpegWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f69631a = 0;

    static {
        System.loadLibrary("avcodec");
        System.loadLibrary("avutil");
        System.loadLibrary("swresample");
        System.loadLibrary("swscale");
        System.loadLibrary("ffmpeg-lib");
    }

    private native long createCodecNative(String mimeType, int width, int height, byte[] extraInfo, int extraInfoSize);

    private native long decodeDrainNative(Object outputBuffer, long pointer);

    private native long decodeFrameNative(byte[] frame, int length, long pts, Object outputBuffer, long pointer);

    private native void decoderFlushNative(long pointer);

    public static void e(String className, String methodName, String methodSigName, String fieldName, String fieldType) {
        initOutsideCodecDescriptionNative(className, methodName, methodSigName, fieldName, fieldType);
    }

    private static native void initOutsideCodecDescriptionNative(String className, String methodName, String methodSigName, String fieldName, String fieldType);

    private native void releaseCodecNative(long pointer);

    private native void renderToSurfaceNative(Object outputBuffer, int width, int height, int yStrides, int uvStrides, int format, Surface surface, long pointer);

    public boolean a(String mimeType, int width, int height, byte[] extraInfo, int extraInfoSize) {
        if (this.f69631a != 0) {
            return false;
        }
        this.f69631a = createCodecNative(mimeType, width, height, extraInfo, extraInfoSize);
        return this.f69631a != 0;
    }

    public long b(byte[] frame, int length, long pts, Object outputBuffer) {
        if (this.f69631a != 0) {
            return decodeFrameNative(frame, length, pts, outputBuffer, this.f69631a);
        }
        return -1L;
    }

    public void c() {
        if (this.f69631a != 0) {
            decoderFlushNative(this.f69631a);
        }
    }

    public long d(Object outputBuffer) {
        if (this.f69631a != 0) {
            return decodeDrainNative(outputBuffer, this.f69631a);
        }
        return -1L;
    }

    public void f() {
        if (this.f69631a != 0) {
            releaseCodecNative(this.f69631a);
        }
    }

    public void g(Object outputBuffer, int width, int height, int yStrides, int uvStrides, int format, Surface surface) {
        if (this.f69631a != 0) {
            renderToSurfaceNative(outputBuffer, width, height, yStrides, uvStrides, format, surface, this.f69631a);
        }
    }
}
