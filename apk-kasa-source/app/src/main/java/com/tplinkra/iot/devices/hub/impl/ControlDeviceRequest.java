package com.tplinkra.iot.devices.hub.impl;

import com.google.gson.j;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes7.dex */
public class ControlDeviceRequest extends Request {
    private j requestData;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractHub.controlDevice;
    }

    public j getRequestData() {
        return this.requestData;
    }

    public void setRequestData(j jVar) {
        this.requestData = jVar;
    }
}
