package com.tplinkra.iot.devices.rangeextender.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ApplyChangesRequest extends Request {
    private Integer delay;

    public Integer getDelay() {
        return this.delay;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "applyChanges";
    }

    public void setDelay(Integer num) {
        this.delay = num;
    }
}
