package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;

/* JADX INFO: loaded from: classes7.dex */
public class SetLinkieOnRequest extends Request {
    private Integer lnk_on;

    public Integer getLnkOn() {
        return this.lnk_on;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.setLinkieOn;
    }

    public void setLnkOn(Integer num) {
        this.lnk_on = num;
    }
}
