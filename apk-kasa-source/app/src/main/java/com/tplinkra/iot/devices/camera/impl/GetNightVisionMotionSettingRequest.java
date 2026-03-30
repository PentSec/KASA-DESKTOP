package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetNightVisionMotionSettingRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.getNightVisionModeAndMotionDetectSettings;
    }
}
