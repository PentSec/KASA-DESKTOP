package com.tplink.libtpaudioprocess;

import c50.b;
import c50.d;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NativeAudioProcessor<T extends AudioProcessFrame> extends d<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final String f68054l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f68055m;

    static {
        System.loadLibrary("audio_proc");
    }

    public NativeAudioProcessor(b config, int code) {
        super(config, code);
        this.f68054l = getClass().getSimpleName();
        this.f68055m = r();
    }

    private long r() {
        long jNativeConstruct = nativeConstruct();
        nativeInit(jNativeConstruct, this.f1671b.f1655a);
        return jNativeConstruct;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        s();
    }

    @Override // c50.d
    protected int l(byte[] input, byte[] output) {
        return nativeProcess(input, this.f1673d, output, q());
    }

    protected abstract long nativeConstruct();

    protected native void nativeDestroy(long pointer);

    protected native void nativeInit(long pointer, int sampleRate);

    protected native int nativeProcess(byte[] input, int sampleNum, byte[] output, long pointer);

    protected native void nativeStop(long pointer);

    @Override // c50.d
    protected boolean p() {
        return false;
    }

    protected long q() {
        return this.f68055m;
    }

    public void s() {
        nativeStop(this.f68055m);
        nativeDestroy(this.f68055m);
        this.f68055m = 0L;
    }
}
