package com.tplink.iot.cloud.bean.share.params;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceUserRoleParams {
    private boolean isSubThing;
    private String thingName;

    public DeviceUserRoleParams() {
    }

    public String getThingName() {
        return this.thingName;
    }

    public boolean isSubThing() {
        return this.isSubThing;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }

    public DeviceUserRoleParams(String str, boolean z11) {
        this.thingName = str;
        this.isSubThing = z11;
    }
}
