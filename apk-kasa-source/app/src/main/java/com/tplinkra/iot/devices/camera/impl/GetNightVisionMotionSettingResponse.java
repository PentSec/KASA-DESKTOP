package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetNightVisionMotionSettingResponse extends Response {
    private IOTResponse getMotionDetectionResponse;
    private IOTResponse getNightVisionModeResponse;

    public IOTResponse getGetMotionDetectionResponse() {
        return this.getMotionDetectionResponse;
    }

    public IOTResponse getGetNightVisionModeResponse() {
        return this.getNightVisionModeResponse;
    }

    public void setGetMotionDetectionResponse(IOTResponse iOTResponse) {
        this.getMotionDetectionResponse = iOTResponse;
    }

    public void setGetNightVisionModeResponse(IOTResponse iOTResponse) {
        this.getNightVisionModeResponse = iOTResponse;
    }
}
