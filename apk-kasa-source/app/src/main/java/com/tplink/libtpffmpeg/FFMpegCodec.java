package com.tplink.libtpffmpeg;

import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class FFMpegCodec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f69632a = 0;

    static {
        System.loadLibrary("avcodec");
        System.loadLibrary("avutil");
        System.loadLibrary("swresample");
        System.loadLibrary("swscale");
        System.loadLibrary("ffmpeg-lib");
    }

    private native long createCodecNative(String mimeType, int width, int height, byte[] extraInfo, int extraInfoSize);

    private native void decodeDrainNative(long pointer);

    private native int decodeInNative(byte[] frame, int length, long pts, long pointer);

    private native int decodeOutNative(long pointer);

    private native void decoderFlushNative(long pointer);

    private native boolean getOutputBufferNative(long pointer, YUVBuffer dst, int index);

    private native void releaseBufferNative(long pointer, int index);

    private native void releaseCodecNative(long pointer);

    public int a(byte[] frame, int length, long pts) {
        if (this.f69632a != 0) {
            return decodeInNative(frame, length, pts, this.f69632a);
        }
        return -1;
    }

    public int b() {
        if (this.f69632a != 0) {
            return decodeOutNative(this.f69632a);
        }
        return -1;
    }

    public void c() {
        if (this.f69632a != 0) {
            decodeDrainNative(this.f69632a);
        }
    }

    public void d() {
        if (this.f69632a != 0) {
            decoderFlushNative(this.f69632a);
        }
    }

    public boolean e(YUVBuffer dst, int index) {
        if (this.f69632a != 0) {
            return getOutputBufferNative(this.f69632a, dst, index);
        }
        return false;
    }

    public boolean f(String mimeType, int width, int height, byte[] extraInfo, int extraInfoSize) {
        if (this.f69632a != 0) {
            return false;
        }
        this.f69632a = createCodecNative(mimeType, width, height, extraInfo, extraInfoSize);
        return this.f69632a != 0;
    }

    public void g() {
        if (this.f69632a != 0) {
            releaseCodecNative(this.f69632a);
            this.f69632a = 0L;
        }
    }

    public void h(int index) {
        if (this.f69632a != 0) {
            releaseBufferNative(this.f69632a, index);
        }
    }
}
