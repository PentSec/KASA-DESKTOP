package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractVideoOnDemandCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetDetectZoneListRequest extends Request {
    private Long endTime;
    private Long startTime;

    public Long getEndTime() {
        return this.endTime;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractVideoOnDemandCamera.getDetectZoneList;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public void setEndTime(Long l11) {
        this.endTime = l11;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }
}
