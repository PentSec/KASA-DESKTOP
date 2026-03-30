package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.model.DeviceRegion;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceRegionResponse extends Response {
    private DeviceRegion deviceRegion;

    public DeviceRegion getDeviceRegion() {
        return this.deviceRegion;
    }

    public void setDeviceRegion(DeviceRegion deviceRegion) {
        this.deviceRegion = deviceRegion;
    }
}
