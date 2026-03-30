package com.tplink.libtppanorama;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class PanoramaWrapper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f71184b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f71183a = constructNative();

    static {
        System.loadLibrary("opencv_java3");
        System.loadLibrary("panorama_core");
    }

    public static void a(String srcPath, int dstHeight, String dstPath) {
        compressImageNative(srcPath, dstHeight, dstPath);
    }

    public static boolean b(ByteBuffer srcBuffer, ByteBuffer dstBuffer) {
        if (srcBuffer != null && srcBuffer.isDirect() && dstBuffer != null && dstBuffer.isDirect() && srcBuffer.capacity() == dstBuffer.capacity()) {
            return copyDirectByteBufferNative(srcBuffer, dstBuffer, dstBuffer.capacity());
        }
        return false;
    }

    private static native void compressImageNative(String srcPath, int dstHeight, String dstPath);

    private native long constructNative();

    private static native boolean copyDirectByteBufferNative(ByteBuffer srcBuffer, ByteBuffer dstBuffer, int capacity);

    public static float e(int angle, int x11, int width) {
        return locateNative(angle, x11, width) / 180.0f;
    }

    private native void finalizeNative(long pointer);

    private native boolean initPanoramaNative(boolean legacyMode, int width, int height, int stride, int format, int numberOfIndex, int angle, float fov, double[] k11, int sizeOfK, double[] d11, int sizeOfD, long pointer);

    private static native float locateNative(int angle, int x11, int width);

    private native int[] processNative(ByteBuffer byteBuffer, int index, String snapPath, long pointer);

    private native void releaseNative(long pointer);

    private native boolean saveImageNative(String imagePath, long pointer);

    public boolean c(float fov, double[] k11, double[] d11, int angle, int numberOfIndex, int width, int height, int stride, int format, boolean legacyMode) {
        this.f71184b.set(initPanoramaNative(legacyMode, width, height, stride, format, numberOfIndex, angle, fov, k11, k11.length, d11, d11.length, this.f71183a));
        return this.f71184b.get();
    }

    public boolean d() {
        return this.f71184b.get();
    }

    public int[] f(ByteBuffer byteBuffer, int index, String snapPath) {
        if (this.f71184b.get()) {
            return processNative(byteBuffer, index, snapPath, this.f71183a);
        }
        return null;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        finalizeNative(this.f71183a);
    }

    public void g() {
        if (this.f71184b.get()) {
            releaseNative(this.f71183a);
        }
        this.f71184b.set(false);
    }

    public boolean h(String imagePath) {
        if (this.f71184b.get()) {
            return saveImageNative(imagePath, this.f71183a);
        }
        return false;
    }
}
