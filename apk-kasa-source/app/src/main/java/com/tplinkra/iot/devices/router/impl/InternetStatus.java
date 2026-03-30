package com.tplinkra.iot.devices.router.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum InternetStatus {
    CONNECTED,
    NOT_CONNECTED,
    POORLY_CONNECTED,
    CONNECTING,
    UNPLUGGED;

    public static InternetStatus fromValue(String str) {
        return valueOf(str);
    }

    public String value() {
        return name();
    }
}
