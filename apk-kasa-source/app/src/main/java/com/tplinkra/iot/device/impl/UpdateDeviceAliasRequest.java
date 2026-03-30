package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceAliasRequest extends Request {
    private Long syncedOn;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.updateDeviceAlias;
    }

    public Long getSyncedOn() {
        return this.syncedOn;
    }

    public void setSyncedOn(Long l11) {
        this.syncedOn = l11;
    }
}
