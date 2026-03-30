package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetRunToPresetRequest extends Request {
    private Integer index;

    public Integer getIndex() {
        return this.index;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractPanTiltZoomCamera.setRunToPreset;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }
}
