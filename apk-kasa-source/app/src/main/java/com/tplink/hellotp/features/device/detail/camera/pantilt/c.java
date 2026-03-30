package com.tplink.hellotp.features.device.detail.camera.pantilt;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: PanTiltCameraDetailContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/c;", "Lvb/i;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", PreviewAudio.AUDIO_ENABLE, "", "triggeredBy", "Lpf0/j;", "c6", "showMsg", "X7", "J3", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends vb.i<d> {
    void J3(DeviceContext deviceContext);

    void X7(DeviceContext deviceContext, boolean z11);

    void c6(DeviceContext deviceContext, boolean z11, String str);
}
