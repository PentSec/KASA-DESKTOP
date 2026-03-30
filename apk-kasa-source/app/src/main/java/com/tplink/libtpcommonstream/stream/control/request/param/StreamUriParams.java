package com.tplink.libtpcommonstream.stream.control.request.param;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;

/* JADX INFO: loaded from: classes6.dex */
public class StreamUriParams {
    private String audioID;
    private String audioType;
    private String customName;
    private String deviceId;
    private long endTime;
    private int[] eventType;
    private int mediaType;
    private String mode;
    private String playerId;
    private String resolution;
    private long startTime;

    @UriStreamType
    private String type;

    public String getAudioID() {
        return this.audioID;
    }

    public String getAudioType() {
        return this.audioType;
    }

    public String getCustomName() {
        return this.customName;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int[] getEventType() {
        return this.eventType;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public String getMode() {
        return this.mode;
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public String getResolution() {
        return this.resolution;
    }

    public long getStartTime() {
        return this.startTime;
    }

    @UriStreamType
    public String getType() {
        return this.type;
    }

    public void setAudioID(String audioID) {
        this.audioID = audioID;
    }

    public void setAudioType(String audioType) {
        this.audioType = audioType;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setEventType(int[] eventType) {
        this.eventType = eventType;
    }

    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setType(@UriStreamType String type) {
        this.type = type;
    }
}
