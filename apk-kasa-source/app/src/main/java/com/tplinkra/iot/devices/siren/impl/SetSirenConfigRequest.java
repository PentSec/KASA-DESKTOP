package com.tplinkra.iot.devices.siren.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.siren.AbstractSiren;

/* JADX INFO: loaded from: classes7.dex */
public class SetSirenConfigRequest extends Request {
    private Integer duration;
    private Boolean enable;
    private Integer volume;

    public Integer getDuration() {
        return this.duration;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSiren.setSirenConfig;
    }

    public Integer getVolume() {
        return this.volume;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setVolume(Integer num) {
        this.volume = num;
    }
}
