package com.tplinkra.iot.devices.camera;

/* JADX INFO: loaded from: classes7.dex */
public enum SpotlightTime {
    FIVE("5min"),
    TEN("10min"),
    FIF("15min"),
    SIXTY("30min");

    private String value;

    SpotlightTime(String str) {
        this.value = str;
    }

    public static SpotlightTime fromValue(String str) {
        if (str == null) {
            return null;
        }
        for (SpotlightTime spotlightTime : values()) {
            if (spotlightTime.getValue().equalsIgnoreCase(str)) {
                return spotlightTime;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
