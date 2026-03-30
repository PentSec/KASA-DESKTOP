package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class EditDndRuleRequest extends UpdateScheduledEventRequest {
    @Override // com.tplinkra.iot.devices.common.UpdateScheduledEventRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.editDndRule;
    }
}
