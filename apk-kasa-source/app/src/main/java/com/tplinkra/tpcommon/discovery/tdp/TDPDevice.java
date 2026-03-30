package com.tplinkra.tpcommon.discovery.tdp;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TDPDevice {

    @c("device_id")
    private String deviceId;

    @c("device_model")
    private String deviceModel;

    @c("device_type")
    private String deviceType;

    @c("factory_default")
    private boolean factoryDefault;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    private String f73659ip;
    private String mac;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getIp() {
        return this.f73659ip;
    }

    public String getMac() {
        return this.mac;
    }

    public boolean isFactoryDefault() {
        return this.factoryDefault;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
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

    public void setIp(String str) {
        this.f73659ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
