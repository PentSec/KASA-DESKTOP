package com.tplink.iot.cloud.bean.group.common;

/* JADX INFO: loaded from: classes4.dex */
public class GroupThingsInfo {
    private String deviceType;
    private String hwVer;
    private String model;
    private String thingName;

    public GroupThingsInfo() {
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getModel() {
        return this.model;
    }

    public String getThingName() {
        return this.thingName;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }

    public GroupThingsInfo(String str, String str2, String str3, String str4) {
        this.thingName = str;
        this.deviceType = str2;
        this.model = str3;
        this.hwVer = str4;
    }
}
