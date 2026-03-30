package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class StopRecordingResponse extends Response {
    private Long duration;
    private String eventId;
    private Long startTime;
    private Long stopTime;
    private Long timeLimit;

    public Long getDuration() {
        return this.duration;
    }

    public String getEventId() {
        return this.eventId;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public Long getStopTime() {
        return this.stopTime;
    }

    public Long getTimeLimit() {
        return this.timeLimit;
    }

    public void setDuration(Long l11) {
        this.duration = l11;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setStopTime(Long l11) {
        this.stopTime = l11;
    }

    public void setTimeLimit(Long l11) {
        this.timeLimit = l11;
    }
}
