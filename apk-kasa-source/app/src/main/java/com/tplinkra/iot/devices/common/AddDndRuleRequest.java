package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class AddDndRuleRequest extends CreateScheduledEventRequest {
    @Override // com.tplinkra.iot.devices.common.CreateScheduledEventRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.addDndRule;
    }
}
