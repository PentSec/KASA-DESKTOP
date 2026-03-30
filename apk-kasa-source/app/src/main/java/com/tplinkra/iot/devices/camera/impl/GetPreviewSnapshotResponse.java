package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetPreviewSnapshotResponse extends Response {
    private String apiServerURL;
    private String path;
    private Long timeStamp;

    public String getApiServerURL() {
        return this.apiServerURL;
    }

    public String getPath() {
        return this.path;
    }

    public Long getTimeStamp() {
        return this.timeStamp;
    }

    public void setApiServerURL(String str) {
        this.apiServerURL = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setTimeStamp(Long l11) {
        this.timeStamp = l11;
    }
}
