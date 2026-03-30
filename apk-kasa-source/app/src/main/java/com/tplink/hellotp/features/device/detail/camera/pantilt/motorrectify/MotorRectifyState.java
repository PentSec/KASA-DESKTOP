package com.tplink.hellotp.features.device.detail.camera.pantilt.motorrectify;

/* JADX INFO: loaded from: classes3.dex */
public enum MotorRectifyState {
    RECTIFYING("is rectifyting"),
    NOT_RECTIFYING("not rectifyting");

    private String value;

    MotorRectifyState(String str) {
        this.value = str;
    }

    public static MotorRectifyState fromValue(String str) {
        for (MotorRectifyState motorRectifyState : values()) {
            if (motorRectifyState.getValue().equalsIgnoreCase(str)) {
                return motorRectifyState;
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
