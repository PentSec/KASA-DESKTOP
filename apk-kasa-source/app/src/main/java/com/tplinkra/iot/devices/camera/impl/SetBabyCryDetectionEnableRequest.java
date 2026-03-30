package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractVideoOnDemandCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetBabyCryDetectionEnableRequest extends Request {
    private boolean enable;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractVideoOnDemandCamera.setBabyCryDetectionEnable;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z11) {
        this.enable = z11;
    }
}
