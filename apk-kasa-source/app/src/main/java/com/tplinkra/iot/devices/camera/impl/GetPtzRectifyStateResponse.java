package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetPtzRectifyStateResponse extends Response {
    private String rectifyStatus;

    public String getRectifyStatus() {
        return this.rectifyStatus;
    }

    public void setRectifyStatus(String str) {
        this.rectifyStatus = str;
    }
}
