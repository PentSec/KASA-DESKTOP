package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractVideoOnDemandCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetDownloadPlaybackRequest extends Request {
    private String appId;
    private Long startTime;
    private String userId;

    public String getAppId() {
        return this.appId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractVideoOnDemandCamera.setDownloadPlayback;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
