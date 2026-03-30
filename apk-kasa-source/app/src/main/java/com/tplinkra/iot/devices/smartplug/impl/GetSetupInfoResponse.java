package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetSetupInfoResponse extends Response {
    private String setupCode;
    private String setupPayload;

    public String getSetupCode() {
        return this.setupCode;
    }

    public String getSetupPayload() {
        return this.setupPayload;
    }

    public void setSetupCode(String str) {
        this.setupCode = str;
    }

    public void setSetupPayload(String str) {
        this.setupPayload = str;
    }
}
