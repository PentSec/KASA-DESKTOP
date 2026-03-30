package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;

/* JADX INFO: loaded from: classes7.dex */
public class MoveToPositionRequest extends Request {
    Integer xPosition;
    Integer yPosition;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractPanTiltZoomCamera.moveToPosition;
    }

    public Integer getxPosition() {
        return this.xPosition;
    }

    public Integer getyPosition() {
        return this.yPosition;
    }

    public void setxPosition(Integer num) {
        this.xPosition = num;
    }

    public void setyPosition(Integer num) {
        this.yPosition = num;
    }
}
