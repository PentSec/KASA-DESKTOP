package com.tplink.libtpaudioprocess.module;

import androidx.databinding.library.baseAdapters.BR;
import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class AGC<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    b.a f68065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68066o;

    public AGC(b config) {
        int i11;
        super(config, 5);
        this.f68066o = false;
        if (config.f1655a == 8000) {
            this.f1673d = 80;
        } else {
            this.f1673d = BR.playbackViewModel;
        }
        b.a aVar = config.f1661g;
        this.f68065n = aVar;
        if (aVar != null && (i11 = aVar.f1667d) != -1) {
            nativeReInit(i11, this.f1671b.f1655a, q());
        }
        b.a aVar2 = this.f68065n;
        if (aVar2 != null) {
            nativeConfigGain(aVar2.f1664a, aVar2.f1665b, aVar2.f1666c, q());
        }
    }

    private native void nativeConfigGain(boolean enable, int targetLevel, int compressionGain, long pointer);

    private native void nativeReInit(int mode, int sampleRate, long pointer);

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor, c50.d
    protected int l(byte[] input, byte[] output) {
        if (!this.f68066o) {
            return super.l(input, output);
        }
        System.arraycopy(input, 0, output, 0, input.length);
        return 0;
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();

    public void t(boolean disable) {
        this.f68066o = disable;
    }
}
