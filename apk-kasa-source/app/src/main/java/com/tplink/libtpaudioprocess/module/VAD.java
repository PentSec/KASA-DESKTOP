package com.tplink.libtpaudioprocess.module;

import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class VAD<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {
    public VAD(b config) {
        super(config, 3);
        this.f1673d = (config.f1655a / 1000) * 10;
        g("sampleNumPerProcess:" + this.f1673d);
    }

    @Override // c50.d
    protected void i(int processRet, T inputFrame, T outputFrame) {
        super.i(processRet, inputFrame, outputFrame);
        outputFrame.setVad(processRet == 1);
        byte[] bArrArray = inputFrame.getByteBuffer().array();
        System.arraycopy(bArrArray, 0, outputFrame.getByteBuffer().array(), 0, bArrArray.length);
        h("voiceDet", "Voice:" + processRet);
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();
}
