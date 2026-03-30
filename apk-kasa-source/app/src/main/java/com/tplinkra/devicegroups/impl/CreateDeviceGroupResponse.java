package com.tplinkra.devicegroups.impl;

import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateDeviceGroupResponse extends Response {
    private DeviceGroup deviceGroup;

    public DeviceGroup getDeviceGroup() {
        return this.deviceGroup;
    }

    public void setDeviceGroup(DeviceGroup deviceGroup) {
        this.deviceGroup = deviceGroup;
    }
}
