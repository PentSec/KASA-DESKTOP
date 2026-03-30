package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPanTiltMotionTrackingEnabledRequest extends Request {
    Boolean enable;

    public Boolean getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractPanTiltZoomCamera.setPanTiltMotionTrackingEnabled;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
