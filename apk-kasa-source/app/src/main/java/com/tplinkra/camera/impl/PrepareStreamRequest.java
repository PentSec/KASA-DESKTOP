package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.StreamProtocolType;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;

/* JADX INFO: loaded from: classes4.dex */
public class PrepareStreamRequest extends Request {
    private String audioType;
    private String frameType;
    private String playerId;
    private StreamProtocolType protocol;
    private Integer recordPreview;
    private String requestSource;
    private Long startTime;
    private String type;
    private VideoResolution videoResolution;
    private String videoType;

    public String getAudioType() {
        return this.audioType;
    }

    public String getFrameType() {
        return this.frameType;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "prepareStream";
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public StreamProtocolType getProtocol() {
        return this.protocol;
    }

    public Integer getRecordPreview() {
        return this.recordPreview;
    }

    public String getRequestSource() {
        return this.requestSource;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public String getType() {
        return this.type;
    }

    public VideoResolution getVideoResolution() {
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

    public void setPlayerId(String str) {
        this.playerId = str;
    }

    public void setProtocol(StreamProtocolType streamProtocolType) {
        this.protocol = streamProtocolType;
    }

    public void setRecordPreview(Integer num) {
        this.recordPreview = num;
    }

    public void setRequestSource(String str) {
        this.requestSource = str;
    }

    public void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVideoResolution(VideoResolution videoResolution) {
        this.videoResolution = videoResolution;
    }

    public void setVideoType(String str) {
        this.videoType = str;
    }
}
