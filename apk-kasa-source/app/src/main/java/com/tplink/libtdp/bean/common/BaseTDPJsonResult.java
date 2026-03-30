package com.tplink.libtdp.bean.common;

import com.tplink.tdp.bean.BaseTDPDevice;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseTDPJsonResult extends BaseTDPDevice {

    @c("device_model")
    private String deviceModel;

    @c("device_type")
    private String deviceType;

    @c("factory_default")
    private boolean factoryDefault;

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public boolean isFactoryDefault() {
        return this.factoryDefault;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setFactoryDefault(boolean z11) {
        this.factoryDefault = z11;
    }

    public String toString() {
        return b.g(this);
    }
}
