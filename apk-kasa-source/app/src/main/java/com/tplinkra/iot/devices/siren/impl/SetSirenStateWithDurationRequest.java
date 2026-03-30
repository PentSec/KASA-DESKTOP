package com.tplinkra.iot.devices.siren.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.siren.AbstractSiren;

/* JADX INFO: loaded from: classes7.dex */
public class SetSirenStateWithDurationRequest extends Request {
    private Integer duration;
    private Integer state;

    public Integer getDuration() {
        return this.duration;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSiren.setStateWithDuration;
    }

    public Integer getState() {
        return this.state;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setState(Integer num) {
        this.state = num;
    }
}
