package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPrepareRelayRequest extends Request {
    private String audioType;
    private String frameType;
    private String maxVideoResolution;
    private String playerId;
    private Integer recordPreview;
    private Long startTime;
    private String type;
    private String videoResolution;
    private String videoType;

    public String getAudioType() {
        return this.audioType;
    }

    public String getFrameType() {
        return this.frameType;
    }

    public String getMaxVideoResolution() {
        return this.maxVideoResolution;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setPrepareRelay;
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public Integer getRecordPreview() {
        return this.recordPreview;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public String getType() {
        return this.type;
    }

    public String getVideoResolution() {
        return this.videoResolution;
    }

    public String getVideoType() {
        return this.videoType;
    }

    public void setAudioType(String str) {
        this.audioType = str;
    }

    public void setFrameType(String str) {
        this.frameType = str;
    }

    public void setMaxVideoResolution(String str) {
        this.maxVideoResolution = str;
    }

    public void setPlayerId(String str) {
        this.playerId = str;
    }

    public void setRecordPreview(Integer num) {
        this.recordPreview = num;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVideoResolution(String str) {
        this.videoResolution = str;
    }

    public void setVideoType(String str) {
        this.videoType = str;
    }
}
