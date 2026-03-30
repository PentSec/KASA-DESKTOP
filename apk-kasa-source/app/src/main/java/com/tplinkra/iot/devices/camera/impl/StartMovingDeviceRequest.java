package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;

/* JADX INFO: loaded from: classes7.dex */
public class StartMovingDeviceRequest extends Request {
    PanTiltZoomMoveControl control;

    public PanTiltZoomMoveControl getControl() {
        return this.control;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractPanTiltZoomCamera.startMovingDevice;
    }

    public void setControl(PanTiltZoomMoveControl panTiltZoomMoveControl) {
        this.control = panTiltZoomMoveControl;
    }
}
