package com.tplinkra.iot.devices.camera;

/* JADX INFO: loaded from: classes7.dex */
public enum WIFIConnectStatus {
    OBTAINING_IP(2),
    CONNECTING(1),
    SUCCESS(0),
    FAILED(-1),
    INCORRECT_PASSWORD(-2);

    int value;

    WIFIConnectStatus(int i11) {
        this.value = i11;
    }

    public static WIFIConnectStatus fromValue(int i11) {
        for (WIFIConnectStatus wIFIConnectStatus : values()) {
            if (i11 == wIFIConnectStatus.value) {
                return wIFIConnectStatus;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i11) {
        this.value = i11;
    }
}
