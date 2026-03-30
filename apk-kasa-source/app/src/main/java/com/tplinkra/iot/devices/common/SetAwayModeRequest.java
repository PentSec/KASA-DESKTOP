package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class SetAwayModeRequest extends Request {
    Integer enable;

    public Integer getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "setAwayMode";
    }

    public void setEnable(Integer num) {
        this.enable = num;
    }
}
