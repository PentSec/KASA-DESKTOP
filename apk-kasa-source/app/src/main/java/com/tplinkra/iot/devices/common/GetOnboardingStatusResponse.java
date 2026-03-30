package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetOnboardingStatusResponse extends Response {
    private String status;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
