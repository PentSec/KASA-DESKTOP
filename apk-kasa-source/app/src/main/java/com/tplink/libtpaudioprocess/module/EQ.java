package com.tplink.libtpaudioprocess.module;

import androidx.databinding.library.baseAdapters.BR;
import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class EQ<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {
    public EQ(b config) {
        super(config, 4);
        if (config.f1655a == 8000) {
            this.f1673d = 80;
        } else {
            this.f1673d = BR.playbackViewModel;
        }
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();
}
