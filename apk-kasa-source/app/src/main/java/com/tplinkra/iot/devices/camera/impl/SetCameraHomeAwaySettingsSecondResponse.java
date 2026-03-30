package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class SetCameraHomeAwaySettingsSecondResponse extends Response {
    private IOTResponse setBabyCryDetectionResponse;
    private IOTResponse setMotionDetectionSensitivityResponse;
    private IOTResponse setSoundSensitivityResponse;

    public IOTResponse getSetBabyCryDetectionResponse() {
        return this.setBabyCryDetectionResponse;
    }

    public IOTResponse getSetMotionDetectionSensitivityResponse() {
        return this.setMotionDetectionSensitivityResponse;
    }

    public IOTResponse getSetSoundSensitivityResponse() {
        return this.setSoundSensitivityResponse;
    }

    public void setSetBabyCryDetectionResponse(IOTResponse iOTResponse) {
        this.setBabyCryDetectionResponse = iOTResponse;
    }

    public void setSetMotionDetectionSensitivityResponse(IOTResponse iOTResponse) {
        this.setMotionDetectionSensitivityResponse = iOTResponse;
    }

    public void setSetSoundSensitivityResponse(IOTResponse iOTResponse) {
        this.setSoundSensitivityResponse = iOTResponse;
    }
}
