package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class GetRecordingStatusRequest extends Request {
    private String cookie;
    private String streamUrl;

    public String getCookie() {
        return this.cookie;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getRecordingStatus";
    }

    public String getStreamUrl() {
        return this.streamUrl;
    }

    public void setCookie(String str) {
        this.cookie = str;
    }

    public void setStreamUrl(String str) {
        this.streamUrl = str;
    }
}
