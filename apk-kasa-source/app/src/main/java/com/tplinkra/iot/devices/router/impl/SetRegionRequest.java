package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class SetRegionRequest extends Request {
    private String region;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "setRegion";
    }

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String str) {
        this.region = str;
    }
}
