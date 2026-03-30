package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetDndRulesRequest extends GetScheduleRequest {
    @Override // com.tplinkra.iot.devices.common.GetScheduleRequest, com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.getDndRules;
    }
}
