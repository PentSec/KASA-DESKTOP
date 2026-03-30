package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetDetectZoneRangeResponse extends Response {
    private Long endTime;
    private Long startTime;

    public Long getEndTime() {
        return this.endTime;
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
