package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;

/* JADX INFO: loaded from: classes7.dex */
public class RebootRequest extends Request {
    private int delay;

    public int getDelay() {
        return this.delay;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.reboot;
    }

    public void setDelay(int i11) {
        this.delay = i11;
    }
}
