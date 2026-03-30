package com.tplink.hellotp.domain.device.common;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetDeviceContextInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/b;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "updateValueInStorage", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/common/GetDeviceContextResponse;", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends v8.b {
    p000do.b<IOTResponse<GetDeviceContextResponse>> b(DeviceContext deviceContext, boolean updateValueInStorage);
}
