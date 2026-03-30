package com.tplink.libtpaudioprocess.module;

import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class NS<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f68073n;

    public NS(b config) {
        super(config, 2);
        this.f1673d = (config.f1655a / 1000) * 10;
        g("sampleNumPerProcess:" + this.f1673d);
        nativeSetAecStatus(this.f68073n, q());
    }

    private native void nativeNotifyMotorStatus(boolean motorRunning, long pointer);

    private native void nativeSetAecStatus(boolean enabled, long pointer);

    @Override // c50.d
    protected boolean j() {
        boolean z11 = this.f1671b.a(0) || this.f1671b.a(1);
        if (this.f68073n != z11) {
            this.f68073n = z11;
            nativeSetAecStatus(z11, q());
        }
        return super.j();
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();

    public void t(boolean motorRunning) {
        nativeNotifyMotorStatus(motorRunning, q());
    }
}
