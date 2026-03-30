package com.tplink.libtapocameranetwork.bean;

/* JADX INFO: loaded from: classes6.dex */
public enum DeviceModeType {
    HOME_MODE("HomeMode"),
    AWAY_MODE("AwayMode"),
    SCHEDULE_MODE("ScheduleMode");

    private String value;

    DeviceModeType(String str) {
        this.value = str;
    }

    public static DeviceModeType fromValue(String str) {
        for (DeviceModeType deviceModeType : values()) {
            if (deviceModeType.value.equals(str)) {
                return deviceModeType;
            }
        }
        throw new IllegalArgumentException(String.valueOf(str));
    }

    public String value() {
        return this.value;
    }
}
