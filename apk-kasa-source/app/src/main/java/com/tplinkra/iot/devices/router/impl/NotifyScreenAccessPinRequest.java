package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class NotifyScreenAccessPinRequest extends Request {
    private Boolean enabled;
    private String pinCode;

    public Boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.notifyScreenAccessPin;
    }

    public String getPinCode() {
        return this.pinCode;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setPinCode(String str) {
        this.pinCode = str;
    }
}
