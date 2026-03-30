package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupComponentExtraInfoBean implements Serializable {

    @c("device_model")
    private String deviceModel;

    @c("device_type")
    private String deviceType;

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }
}
