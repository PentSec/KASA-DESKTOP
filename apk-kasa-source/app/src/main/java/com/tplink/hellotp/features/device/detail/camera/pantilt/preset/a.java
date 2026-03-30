package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPresetSelectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\"\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&J\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH&J\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/a;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "v4", "", "position", "", "defaultName", "j0", "y", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a<V extends b> extends com.tplink.hellotp.ui.mvp.b<V> {
    void h(DeviceContext deviceContext, int i11);

    void j0(DeviceContext deviceContext, int i11, String str);

    void v4(DeviceContext deviceContext);

    void y(DeviceContext deviceContext, int i11);
}
