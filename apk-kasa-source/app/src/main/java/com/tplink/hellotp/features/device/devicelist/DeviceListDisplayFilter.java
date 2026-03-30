package com.tplink.hellotp.features.device.devicelist;

import com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceListDisplayFilter extends AbstractDeviceListFilter {
    @Override // com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter, com.tplink.hellotp.features.device.filter.DeviceListFilter
    public boolean excludeDevice(DeviceContext deviceContext) {
        return (td0.b.Q(deviceContext) && td0.b.y(deviceContext)) || DeviceType.getDeviceTypeFrom(deviceContext) == DeviceType.UNKNOWN;
    }
}
