package com.tplink.iot.cloud.bean.share;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumDeviceShareStatus {
    READY("ready"),
    ACCEPTED("accepted"),
    REJECTED("rejected");

    private String name;

    EnumDeviceShareStatus(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
