package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupInfoResult implements Serializable {

    @c("device_id")
    private String deviceId;

    @c("inherit_status")
    private boolean inheritStatus;

    public QuickSetupInfoResult() {
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public boolean isInheritStatus() {
        return this.inheritStatus;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setInheritStatus(boolean z11) {
        this.inheritStatus = z11;
    }

    public QuickSetupInfoResult(String str) {
        this.deviceId = str;
    }
}
