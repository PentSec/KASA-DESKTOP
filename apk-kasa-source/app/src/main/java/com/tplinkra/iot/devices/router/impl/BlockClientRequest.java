package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class BlockClientRequest extends Request {
    String macAddress;

    public String getMacAddress() {
        return this.macAddress;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.blockClient;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }
}
