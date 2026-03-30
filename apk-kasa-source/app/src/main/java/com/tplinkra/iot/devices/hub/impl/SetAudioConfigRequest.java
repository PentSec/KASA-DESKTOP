package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes7.dex */
public class SetAudioConfigRequest extends Request {
    private Boolean enable;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72859id;
    private Integer volume;

    public Boolean getEnable() {
        return this.enable;
    }

    public String getId() {
        return this.f72859id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractHub.setAudioConfig;
    }

    public Integer getVolume() {
        return this.volume;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setId(String str) {
        this.f72859id = str;
    }

    public void setVolume(Integer num) {
        this.volume = num;
    }
}
