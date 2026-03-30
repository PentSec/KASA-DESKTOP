package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class GetIOTDeviceInfoRequest extends Request {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.getIOTDeviceInfo;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
