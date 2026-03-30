package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.model.DeviceHelloIotCloud;

/* JADX INFO: loaded from: classes7.dex */
public class CreateHelloIotCloudConfigRequest extends Request {
    private DeviceHelloIotCloud helloIotCloud;

    public DeviceHelloIotCloud getHelloIotCloud() {
        return this.helloIotCloud;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createHelloIotCloudConfig";
    }

    public void setHelloIotCloud(DeviceHelloIotCloud deviceHelloIotCloud) {
        this.helloIotCloud = deviceHelloIotCloud;
    }
}
