package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.Sensitivity;

/* JADX INFO: loaded from: classes7.dex */
public class GetBabyCryDetectionSensitivityLevelResponse extends Response {
    private Sensitivity sensitivity;

    public Sensitivity getSensitivity() {
        return this.sensitivity;
    }

    public void setSensitivity(Sensitivity sensitivity) {
        this.sensitivity = sensitivity;
    }
}
