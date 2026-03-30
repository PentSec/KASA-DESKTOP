package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetDndEnableRequest extends Request {
    private Boolean enabled;

    public Boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setDndEnable;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }
}
