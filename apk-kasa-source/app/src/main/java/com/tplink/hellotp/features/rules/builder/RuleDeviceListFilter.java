package com.tplink.hellotp.features.rules.builder;

import com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class RuleDeviceListFilter extends AbstractDeviceListFilter {
    @Override // com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter, com.tplink.hellotp.features.device.filter.DeviceListFilter
    public boolean excludeDevice(DeviceContext deviceContext) {
        return td0.b.y(deviceContext);
    }
}
