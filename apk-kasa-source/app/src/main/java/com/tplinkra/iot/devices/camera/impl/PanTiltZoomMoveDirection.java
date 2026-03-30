package com.tplinkra.iot.devices.camera.impl;

import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;

/* JADX INFO: loaded from: classes7.dex */
public enum PanTiltZoomMoveDirection {
    TOP("top"),
    BOTTOM("bottom"),
    LEFT(MotorDirection.LEFT),
    RIGHT(MotorDirection.RIGHT),
    TOP_LEFT("top left"),
    TOP_RIGHT("top right"),
    BOTTOM_LEFT("bottom left"),
    BOTTOM_RIGHT("bottom right");

    private String value;

    PanTiltZoomMoveDirection(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
