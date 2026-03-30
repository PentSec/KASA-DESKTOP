package com.tplink.libtpmediastatistics.bean;

/* JADX INFO: loaded from: classes6.dex */
public class StatisticsCameraDevice {
    private String deviceId;
    private String deviceIdMD5;
    private boolean localOnly;
    private String model;
    private String softwareVersion;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public String getModel() {
        return this.model;
    }

    public String getSoftwareVersion() {
        return this.softwareVersion;
    }

    public boolean isLocalOnly() {
        return this.localOnly;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setDeviceIdMD5(String deviceIdMD5) {
        this.deviceIdMD5 = deviceIdMD5;
    }

    public void setLocalOnly(boolean localOnly) {
        this.localOnly = localOnly;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setSoftwareVersion(String softwareVersion) {
        this.softwareVersion = softwareVersion;
    }
}
