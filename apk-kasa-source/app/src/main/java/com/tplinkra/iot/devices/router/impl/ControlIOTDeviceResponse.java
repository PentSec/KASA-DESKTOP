package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ControlIOTDeviceResponse extends Response {
    private List<IOTResponse> controlStatus;

    public List<IOTResponse> getControlStatus() {
        return this.controlStatus;
    }

    public void setControlStatus(List<IOTResponse> list) {
        this.controlStatus = list;
    }
}
