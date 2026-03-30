package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeviceRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72836id;

    public String getId() {
        return this.f72836id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDevice";
    }

    public void setId(String str) {
        this.f72836id = str;
    }
}
