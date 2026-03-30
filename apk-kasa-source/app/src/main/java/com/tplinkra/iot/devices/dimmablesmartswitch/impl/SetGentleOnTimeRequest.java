package com.tplinkra.iot.devices.dimmablesmartswitch.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;

/* JADX INFO: loaded from: classes7.dex */
public class SetGentleOnTimeRequest extends Request {
    private Integer gentleOnTime;

    public Integer getGentleOnTime() {
        return this.gentleOnTime;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDimmableSmartSwitch.setGentleOnTime;
    }

    public void setGentleOnTime(Integer num) {
        this.gentleOnTime = num;
    }
}
