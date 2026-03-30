package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StopStreamRequest extends Request {
    private List<String> deviceIds;

    public List<String> getDeviceIds() {
        return this.deviceIds;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "stopStream";
    }

    public void setDeviceIds(List<String> list) {
        this.deviceIds = list;
    }
}
