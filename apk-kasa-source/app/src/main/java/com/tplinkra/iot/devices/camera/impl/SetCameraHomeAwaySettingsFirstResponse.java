package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class SetCameraHomeAwaySettingsFirstResponse extends Response {
    private IOTResponse setMotionDetectionResponse;
    private IOTResponse setMotionTrackResponse;
    private IOTResponse setPersonDetectionResponse;
    private IOTResponse setSoundListenEnableResponse;

    public IOTResponse getSetMotionDetectionResponse() {
        return this.setMotionDetectionResponse;
    }

    public IOTResponse getSetMotionTrackResponse() {
        return this.setMotionTrackResponse;
    }

    public IOTResponse getSetPersonDetectionResponse() {
        return this.setPersonDetectionResponse;
    }

    public IOTResponse getSetSoundListenEnableResponse() {
        return this.setSoundListenEnableResponse;
    }

    public void setSetMotionDetectionResponse(IOTResponse iOTResponse) {
        this.setMotionDetectionResponse = iOTResponse;
    }

    public void setSetMotionTrackResponse(IOTResponse iOTResponse) {
        this.setMotionTrackResponse = iOTResponse;
    }

    public void setSetPersonDetectionResponse(IOTResponse iOTResponse) {
        this.setPersonDetectionResponse = iOTResponse;
    }

    public void setSetSoundListenEnableResponse(IOTResponse iOTResponse) {
        this.setSoundListenEnableResponse = iOTResponse;
    }
}
