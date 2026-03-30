package com.tplink.libtpcommonstream.stream.control.notification;

/* JADX INFO: loaded from: classes6.dex */
public enum MotorStatus {
    IDLE("idle"),
    MOVING(com.tplink.libtpcommonstream.stream.control.common.MotorStatus.MOVING);

    private String value;

    MotorStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
