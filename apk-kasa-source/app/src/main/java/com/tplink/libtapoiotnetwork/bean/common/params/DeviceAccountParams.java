package com.tplink.libtapoiotnetwork.bean.common.params;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceAccountParams {

    @c("cloud_account")
    private DeviceAccountBean deviceAccount;

    public DeviceAccountParams() {
    }

    public DeviceAccountBean getDeviceAccount() {
        return this.deviceAccount;
    }

    public void setDeviceAccount(DeviceAccountBean deviceAccountBean) {
        this.deviceAccount = deviceAccountBean;
    }

    public DeviceAccountParams(DeviceAccountBean deviceAccountBean) {
        this.deviceAccount = deviceAccountBean;
    }
}
