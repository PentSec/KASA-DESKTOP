package com.tplink.hellotp.domain.device.camera.multisetting;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import kotlin.Metadata;
import v8.b;

/* JADX INFO: compiled from: GetMultiCameraSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/camera/multisetting/a;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetDoorbellCameraSettingsResponse;", "n0", "Lcom/tplinkra/iot/devices/camera/impl/GetOutdoorCameraSettingsResponse;", "g0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends b {
    p000do.b<IOTResponse<GetOutdoorCameraSettingsResponse>> g0(DeviceContext deviceContext);

    p000do.b<IOTResponse<GetDoorbellCameraSettingsResponse>> n0(DeviceContext deviceContext);
}
