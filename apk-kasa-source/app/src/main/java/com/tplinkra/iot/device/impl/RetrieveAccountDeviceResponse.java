package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.model.AccountDevice;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountDeviceResponse extends Response {
    private AccountDevice accountDevice;

    public AccountDevice getAccountDevice() {
        return this.accountDevice;
    }

    public void setAccountDevice(AccountDevice accountDevice) {
        this.accountDevice = accountDevice;
    }
}
