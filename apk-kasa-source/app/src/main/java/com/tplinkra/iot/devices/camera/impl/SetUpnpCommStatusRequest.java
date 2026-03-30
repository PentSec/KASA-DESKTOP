package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpStatus;

/* JADX INFO: loaded from: classes7.dex */
public class SetUpnpCommStatusRequest extends Request {
    private UpnpDesc desc;
    private UpnpStatus status;
    private long timestamp;

    public UpnpDesc getDesc() {
        return this.desc;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setUpnpCommStatus;
    }

    public UpnpStatus getStatus() {
        return this.status;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setDesc(UpnpDesc upnpDesc) {
        this.desc = upnpDesc;
    }

    public void setStatus(UpnpStatus upnpStatus) {
        this.status = upnpStatus;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }
}
