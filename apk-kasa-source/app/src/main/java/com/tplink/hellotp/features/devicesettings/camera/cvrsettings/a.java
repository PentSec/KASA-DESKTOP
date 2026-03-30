package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraCVRSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "d3", "", PreviewAudio.AUDIO_ENABLE, "I2", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void I2(DeviceContext deviceContext, boolean z11);

    void d3(DeviceContext deviceContext);
}
