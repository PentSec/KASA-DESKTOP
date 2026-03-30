package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetFrameTypeRequest extends Request {
    private FrameType frameType;

    public FrameType getFrameType() {
        return this.frameType;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setFrameType;
    }

    public void setFrameType(FrameType frameType) {
        this.frameType = frameType;
    }
}
