package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDndRuleRequest extends DeleteScheduledEventRequest {
    @Override // com.tplinkra.iot.devices.common.DeleteScheduledEventRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.deleteDndRule;
    }
}
