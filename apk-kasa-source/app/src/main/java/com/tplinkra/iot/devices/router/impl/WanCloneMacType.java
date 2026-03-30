package com.tplinkra.iot.devices.router.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum WanCloneMacType {
    DEFAULT,
    CUSTOM;

    public static WanCloneMacType fromValue(String str) {
        return valueOf(str);
    }

    public String value() {
        return name();
    }
}
