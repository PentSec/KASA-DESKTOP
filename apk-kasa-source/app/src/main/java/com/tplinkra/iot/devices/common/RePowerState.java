package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public enum RePowerState {
    ALWAYS_ON("always_on"),
    LAST_STATES("last_states");

    private String value;

    RePowerState(String str) {
        this.value = str;
    }

    public static RePowerState fromValue(String str) {
        for (RePowerState rePowerState : values()) {
            if (rePowerState.getValue().equalsIgnoreCase(str)) {
                return rePowerState;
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
