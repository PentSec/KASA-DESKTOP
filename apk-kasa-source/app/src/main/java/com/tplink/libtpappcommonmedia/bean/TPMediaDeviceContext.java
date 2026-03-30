package com.tplink.libtpappcommonmedia.bean;

import com.tplink.libtpappcommonmedia.cloud.c;

/* JADX INFO: loaded from: classes6.dex */
public class TPMediaDeviceContext {
    protected c cloudAccountContext;
    protected TPMediaDevice device;
    protected String deviceIdMd5;

    public TPMediaDeviceContext() {
    }

    public c getAccountContext() {
        return this.cloudAccountContext;
    }

    public TPMediaDevice getDevice() {
        return this.device;
    }

    public String getDeviceIdMd5() {
        TPMediaDevice tPMediaDevice = this.device;
        return tPMediaDevice != null ? v70.c.c(tPMediaDevice.getDeviceId()) : this.deviceIdMd5;
    }

    public String getModel() {
        TPMediaDevice tPMediaDevice = this.device;
        return tPMediaDevice != null ? tPMediaDevice.getModel() : "";
    }

    public void setCloudAccountContext(c cloudAccountContext) {
        this.cloudAccountContext = cloudAccountContext;
    }

    public void setDevice(TPMediaDevice device) {
        this.device = device;
    }

    public TPMediaDeviceContext(String deviceIdMd5, c TPCloudAccountContext) {
        this.deviceIdMd5 = deviceIdMd5;
        this.cloudAccountContext = TPCloudAccountContext;
    }

    public TPMediaDeviceContext(TPMediaDevice newDevice, c tcAccountContext) {
        if (newDevice != null) {
            this.deviceIdMd5 = newDevice.getDeviceIdMd5();
        }
        this.device = newDevice;
        this.cloudAccountContext = tcAccountContext;
    }
}
