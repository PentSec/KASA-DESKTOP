package com.tplinkra.iot.devices.camera.impl;

/* JADX INFO: loaded from: classes7.dex */
public class VideoOnDemandClip {
    private Long endTime;
    private EventTriggerType eventTriggerType;
    private Long startTime;

    public Long getEndTime() {
        return this.endTime;
    }

    public EventTriggerType getEventTriggerType() {
        return this.eventTriggerType;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public void setEndTime(Long l11) {
        this.endTime = l11;
    }

    public void setEventTriggerType(EventTriggerType eventTriggerType) {
        this.eventTriggerType = eventTriggerType;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }
}
