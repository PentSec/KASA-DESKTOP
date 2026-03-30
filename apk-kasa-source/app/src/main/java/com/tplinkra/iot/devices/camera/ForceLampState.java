package com.tplinkra.iot.devices.camera;

/* JADX INFO: loaded from: classes7.dex */
public enum ForceLampState {
    ON("on"),
    OFF("off"),
    FOF("fof");

    private String value;

    ForceLampState(String str) {
        this.value = str;
    }

    public static ForceLampState fromValue(String str) {
        if (str == null) {
            return null;
        }
        for (ForceLampState forceLampState : values()) {
            if (forceLampState.getValue().equalsIgnoreCase(str)) {
                return forceLampState;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
