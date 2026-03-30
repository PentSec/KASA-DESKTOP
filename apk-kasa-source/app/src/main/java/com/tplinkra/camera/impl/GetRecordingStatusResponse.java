package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class GetRecordingStatusResponse extends Response {
    private Long duration;
    private String eventId;
    private Boolean isRecording;
    private Long recordingCountdown;
    private Long startTime;
    private Long timeLimit;

    public Long getDuration() {
        return this.duration;
    }

    public String getEventId() {
        return this.eventId;
    }

    public Boolean getRecording() {
        return this.isRecording;
    }

    public Long getRecordingCountdown() {
        return this.recordingCountdown;
    }

    public Long getStartTime() {
        return this.startTime;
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

    public void setRecording(Boolean bool) {
        this.isRecording = bool;
    }

    public void setRecordingCountdown(Long l11) {
        this.recordingCountdown = l11;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setTimeLimit(Long l11) {
        this.timeLimit = l11;
    }
}
