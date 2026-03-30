package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.model.DeviceHelloIotCloud;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateHelloIotCloudConfigResponse extends Response {
    private DeviceHelloIotCloud helloIotCloud;

    public DeviceHelloIotCloud getHelloIotCloud() {
        return this.helloIotCloud;
    }

    public void setHelloIotCloud(DeviceHelloIotCloud deviceHelloIotCloud) {
        this.helloIotCloud = deviceHelloIotCloud;
    }
}
