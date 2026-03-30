package com.tplinkra.iot.devices.camera;

/* JADX INFO: loaded from: classes7.dex */
public enum Sensitivity {
    HIGH("high"),
    MEDIUM("medium"),
    LOW("low"),
    CUSTOM("custom");

    private String value;

    Sensitivity(String str) {
        this.value = str;
    }

    public static Sensitivity fromValue(String str) {
        for (Sensitivity sensitivity : values()) {
            if (sensitivity.getValue().equalsIgnoreCase(str)) {
                return sensitivity;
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
