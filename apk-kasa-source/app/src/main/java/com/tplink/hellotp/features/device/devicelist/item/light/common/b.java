package com.tplink.hellotp.features.device.devicelist.item.light.common;

import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.ui.mvp.c;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;

/* JADX INFO: compiled from: LightCommonListItemContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends c {
    void K4(DeviceListItemViewModel deviceListItemViewModel, LightState lightState);

    void q(IOTResponse iOTResponse);

    void setLightStatusView(DeviceListItemViewModel deviceListItemViewModel, LightState lightState);

    void setPowerButtonView(boolean z11, boolean z12, boolean z13);

    void setPreferredStateView(DeviceListItemViewModel deviceListItemViewModel, List<LightState> list);

    void za();
}
