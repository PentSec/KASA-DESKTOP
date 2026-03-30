package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetUpnpInfoRequest extends Request {
    private boolean enabled;
    private String mode;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setUpnpInfo;
    }

    public String getMode() {
        return this.mode;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public void setMode(String str) {
        this.mode = str;
    }
}
