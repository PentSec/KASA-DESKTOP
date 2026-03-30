package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteAccountDeviceRequest extends Request {
    private Long accountId;
    private String deviceId;
    private Long syncedOn;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.deleteAccountDevice;
    }

    public Long getSyncedOn() {
        return this.syncedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSyncedOn(Long l11) {
        this.syncedOn = l11;
    }
}
