package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPatrolIsEnableRequest extends Request {
    private Boolean enable;

    public Boolean getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractPanTiltZoomCamera.setPatrolIsEnable;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
