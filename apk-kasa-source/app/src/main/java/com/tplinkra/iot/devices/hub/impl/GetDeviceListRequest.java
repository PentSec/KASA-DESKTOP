package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceListRequest extends Request {
    private Boolean verbose;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractHub.getDeviceList;
    }

    public Boolean getVerbose() {
        return this.verbose;
    }

    public void setVerbose(Boolean bool) {
        this.verbose = bool;
    }
}
