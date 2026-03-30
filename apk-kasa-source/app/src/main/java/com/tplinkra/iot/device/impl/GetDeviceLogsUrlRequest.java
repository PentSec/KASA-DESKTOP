package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceLogsUrlRequest extends Request {
    private String filename;

    public String getFilename() {
        return this.filename;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.getDeviceLogsUrl;
    }

    public void setFilename(String str) {
        this.filename = str;
    }
}
