package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetAudioConfigResponse extends Response {
    private Boolean enable;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72858id;
    private Integer volume;

    public Boolean getEnable() {
        return this.enable;
    }

    public String getId() {
        return this.f72858id;
    }

    public Integer getVolume() {
        return this.volume;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setId(String str) {
        this.f72858id = str;
    }

    public void setVolume(Integer num) {
        this.volume = num;
    }
}
