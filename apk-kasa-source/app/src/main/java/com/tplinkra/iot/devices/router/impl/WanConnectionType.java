package com.tplinkra.iot.devices.router.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum WanConnectionType {
    DHCP,
    STATIC,
    PPPOE,
    L2TP,
    PPTP,
    NONE,
    UNPLUGGED;

    public static WanConnectionType fromValue(String str) {
        return valueOf(str);
    }

    public String value() {
        return name();
    }
}
