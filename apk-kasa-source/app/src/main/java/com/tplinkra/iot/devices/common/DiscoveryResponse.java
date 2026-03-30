package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryResponse extends Response {
    private List<DeviceContextImpl> devices;

    public List<DeviceContextImpl> getDevices() {
        return this.devices;
    }

    public void setDevices(List<DeviceContextImpl> list) {
        this.devices = list;
    }
}
