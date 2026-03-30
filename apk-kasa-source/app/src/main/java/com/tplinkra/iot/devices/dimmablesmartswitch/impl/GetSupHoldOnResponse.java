package com.tplinkra.iot.devices.dimmablesmartswitch.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetSupHoldOnResponse extends Response {
    Integer hoTime;
    Integer supHoldOn;

    public Integer getHoTime() {
        return this.hoTime;
    }

    public Integer getSupHoldOn() {
        return this.supHoldOn;
    }

    public void setHoTime(Integer num) {
        this.hoTime = num;
    }

    public void setSupHoldOn(Integer num) {
        this.supHoldOn = num;
    }
}
