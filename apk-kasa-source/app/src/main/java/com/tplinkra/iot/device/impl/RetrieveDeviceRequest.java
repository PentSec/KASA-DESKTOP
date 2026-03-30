package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeviceRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72837id;

    public String getId() {
        return this.f72837id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.retrieveDevice;
    }

    public void setId(String str) {
        this.f72837id = str;
    }
}
