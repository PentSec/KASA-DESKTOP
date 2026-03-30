package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetMotionDetectAreaRequest extends Request {
    private Integer viewPointIndex;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.getMotionDetectArea;
    }

    public Integer getViewPointIndex() {
        return this.viewPointIndex;
    }

    public void setViewPointIndex(Integer num) {
        this.viewPointIndex = num;
    }
}
