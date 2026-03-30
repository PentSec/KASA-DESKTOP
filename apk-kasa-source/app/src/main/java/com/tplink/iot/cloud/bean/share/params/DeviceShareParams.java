package com.tplink.iot.cloud.bean.share.params;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareParams {
    private String appCategory;
    private String deviceType;
    private boolean isSubThing;
    private long shareExpires;
    private String sharerUserName;
    private String thingName;

    public DeviceShareParams() {
    }

    public String getAppCategory() {
        return this.appCategory;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public long getShareExpires() {
        return this.shareExpires;
    }

    public String getSharerUserName() {
        return this.sharerUserName;
    }

    public String getThingName() {
        return this.thingName;
    }

    public boolean isSubThing() {
        return this.isSubThing;
    }

    public void setAppCategory(String str) {
        this.appCategory = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setShareExpires(long j11) {
        this.shareExpires = j11;
    }

    public void setSharerUserName(String str) {
        this.sharerUserName = str;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }

    public DeviceShareParams(String str, String str2, long j11, String str3, boolean z11, String str4) {
        this.thingName = str;
        this.sharerUserName = str2;
        this.shareExpires = j11;
        this.appCategory = str3;
        this.isSubThing = z11;
        this.deviceType = str4;
    }
}
