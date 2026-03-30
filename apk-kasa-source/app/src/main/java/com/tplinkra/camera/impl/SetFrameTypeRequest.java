package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.impl.FrameType;

/* JADX INFO: loaded from: classes4.dex */
public class SetFrameTypeRequest extends Request {
    FrameType frameType;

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
