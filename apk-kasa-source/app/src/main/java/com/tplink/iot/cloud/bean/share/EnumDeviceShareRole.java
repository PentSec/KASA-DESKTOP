package com.tplink.iot.cloud.bean.share;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumDeviceShareRole {
    OWNER("owner"),
    SHARER("sharer");

    private String name;

    EnumDeviceShareRole(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
