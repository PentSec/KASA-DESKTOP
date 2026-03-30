package com.tplink.iot.view.group.create;

/* JADX INFO: loaded from: classes5.dex */
public enum GroupDeviceTitle {
    PLUG("Plugs"),
    BULB("Bulbs"),
    LIGHT_STRIP("Light Strips"),
    SWITCH("Swtiches"),
    LOCAL("Local"),
    UNSUPPORTED("unSupported");

    private String value;

    GroupDeviceTitle(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
