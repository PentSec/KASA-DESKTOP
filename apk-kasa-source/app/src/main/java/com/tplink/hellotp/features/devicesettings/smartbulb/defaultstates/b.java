package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartBulbSelectDefaultStateContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/b;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "isHardState", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Lpf0/j;", "I1", "l", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void I1(DeviceContext deviceContext, boolean z11, LightState lightState);

    void l(DeviceContext deviceContext);
}
