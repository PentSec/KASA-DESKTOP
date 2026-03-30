package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public enum ScanType {
    NORMAL("normal"),
    FAST("fast");

    private String value;

    ScanType(String str) {
        this.value = str;
    }

    public static ScanType fromValue(String str) {
        for (ScanType scanType : values()) {
            if (scanType.getValue().equalsIgnoreCase(str)) {
                return scanType;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
