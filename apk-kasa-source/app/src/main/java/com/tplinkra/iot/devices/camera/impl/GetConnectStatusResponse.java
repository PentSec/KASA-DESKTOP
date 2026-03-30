package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.WIFIConnectStatus;

/* JADX INFO: loaded from: classes7.dex */
public class GetConnectStatusResponse extends Response {
    private WIFIConnectStatus status;

    public WIFIConnectStatus getStatus() {
        return this.status;
    }

    public void setStatus(WIFIConnectStatus wIFIConnectStatus) {
        this.status = wIFIConnectStatus;
    }
}
