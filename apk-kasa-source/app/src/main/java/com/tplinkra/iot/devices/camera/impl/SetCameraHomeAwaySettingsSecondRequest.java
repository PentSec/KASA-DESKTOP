package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetCameraHomeAwaySettingsSecondRequest extends Request {
    private boolean babyCryDetection;
    private int motionDetectionSensitivity;
    private String soundSensitivity;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setCameraHomeAwaySecondSettings;
    }

    public int getMotionDetectionSensitivity() {
        return this.motionDetectionSensitivity;
    }

    public String getSoundSensitivity() {
        return this.soundSensitivity;
    }

    public boolean isBabyCryDetection() {
        return this.babyCryDetection;
    }

    public void setBabyCryDetection(boolean z11) {
        this.babyCryDetection = z11;
    }

    public void setMotionDetectionSensitivity(int i11) {
        this.motionDetectionSensitivity = i11;
    }

    public void setSoundSensitivity(String str) {
        this.soundSensitivity = str;
    }
}
