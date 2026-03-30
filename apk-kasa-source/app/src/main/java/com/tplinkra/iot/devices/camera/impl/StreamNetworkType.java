package com.tplinkra.iot.devices.camera.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum StreamNetworkType {
    INVALID(-1),
    RELAY(0),
    P2P(16),
    UPNP(17),
    PROXY_LOCAL(33),
    LOCAL(256);

    final int value;

    StreamNetworkType(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }
}
