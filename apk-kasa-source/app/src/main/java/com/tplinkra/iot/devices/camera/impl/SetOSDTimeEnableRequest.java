package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetOSDTimeEnableRequest extends Request {
    private boolean enabled;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setOSDTimeEnable;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z11) {
        this.enabled = z11;
    }
}
