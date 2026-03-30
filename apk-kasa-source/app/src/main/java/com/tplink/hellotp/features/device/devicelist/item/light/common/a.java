package com.tplink.hellotp.features.device.devicelist.item.light.common;

import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.light.common.b;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: compiled from: LightCommonListItemContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a<V extends b> extends com.tplink.hellotp.ui.mvp.b<V> {
    void G7(DeviceListItemViewModel deviceListItemViewModel, LightState lightState);

    void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11);

    void f3(DeviceListItemViewModel deviceListItemViewModel);

    void r6(DeviceListItemViewModel deviceListItemViewModel);
}
