package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetEnableRequest extends Request {
    private Boolean enable;

    public Boolean getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setEnable;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
