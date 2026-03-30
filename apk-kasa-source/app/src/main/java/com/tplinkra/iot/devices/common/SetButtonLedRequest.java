package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetButtonLedRequest extends Request {
    private Integer enable;

    public Integer getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setButtonLed;
    }

    public void setEnable(Integer num) {
        this.enable = num;
    }
}
