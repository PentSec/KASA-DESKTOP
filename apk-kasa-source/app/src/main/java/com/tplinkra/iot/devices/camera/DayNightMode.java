package com.tplinkra.iot.devices.camera;

import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: loaded from: classes7.dex */
public enum DayNightMode {
    AUTO(CurrentSmartMode.AUTO_MODE),
    DAY("day"),
    NIGHT("night");

    private String value;

    DayNightMode(String str) {
        this.value = str;
    }

    public static DayNightMode fromValue(String str) {
        for (DayNightMode dayNightMode : values()) {
            if (dayNightMode.getValue().equalsIgnoreCase(str)) {
                return dayNightMode;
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
