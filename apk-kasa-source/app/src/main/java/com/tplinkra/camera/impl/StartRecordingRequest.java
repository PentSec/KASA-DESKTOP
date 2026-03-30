package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class StartRecordingRequest extends Request {
    private Boolean audio;
    private String cookie;
    private String streamUrl;

    public Boolean getAudio() {
        return this.audio;
    }

    public String getCookie() {
        return this.cookie;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "startRecording";
    }

    public String getStreamUrl() {
        return this.streamUrl;
    }

    public void setAudio(Boolean bool) {
        this.audio = bool;
    }

    public void setCookie(String str) {
        this.cookie = str;
    }

    public void setStreamUrl(String str) {
        this.streamUrl = str;
    }
}
