package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractVideoOnDemandCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetVideoOnDemandStatusRequest extends Request {
    private String appId;

    public String getAppId() {
        return this.appId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractVideoOnDemandCamera.getVideoOnDemandStatus;
    }

    public void setAppId(String str) {
        this.appId = str;
    }
}
