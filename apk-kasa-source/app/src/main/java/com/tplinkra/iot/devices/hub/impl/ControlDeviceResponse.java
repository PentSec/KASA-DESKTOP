package com.tplinkra.iot.devices.hub.impl;

import com.google.gson.j;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class ControlDeviceResponse extends Response {
    private j responseData;

    public j getResponseData() {
        return this.responseData;
    }

    public void setResponseData(j jVar) {
        this.responseData = jVar;
    }
}
