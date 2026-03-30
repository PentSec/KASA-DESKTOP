package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.common.schema.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MediaData {

    @Nullable
    private Long currentFrameTimeMs;
    private Integer currentPresetId;
    private List<DetectArea> detectAreas;
    private Integer frameRate;
    private boolean isIFrame;
    private boolean isKeepAliveFrame;
    private Boolean isPatrolOn;
    private boolean isRecording;
    private Boolean isTracking;
    private boolean isTwoWayAudioActive;
    private MediaDataFormat mediaDataFormat;
    private boolean mute;
    private long ptsUs;
    private byte[] rawData;
    private Integer recorderTimeLeft;
    private Integer sirenTimeLeft;
    private StreamNetworkType streamNetworkType;
    private StreamType streamType;
    private Integer timeLeft;

    @Nullable
    private String usersId;
    private long utcTimestamp;

    @Nullable
    public Long getCurrentFrameTimeMs() {
        return this.currentFrameTimeMs;
    }

    public Integer getCurrentPresetId() {
        return this.currentPresetId;
    }

    public List<DetectArea> getDetectAreas() {
        return this.detectAreas;
    }

    public Integer getFrameRate() {
        return this.frameRate;
    }

    public MediaDataFormat getMediaDataFormat() {
        return this.mediaDataFormat;
    }

    public Boolean getPatrolOn() {
        return this.isPatrolOn;
    }

    public long getPtsUs() {
        return this.ptsUs;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public Integer getRecorderTimeLeft() {
        return this.recorderTimeLeft;
    }

    public Integer getSirenTimeLeft() {
        return this.sirenTimeLeft;
    }

    public StreamNetworkType getStreamNetworkType() {
        return this.streamNetworkType;
    }

    public StreamType getStreamType() {
        return this.streamType;
    }

    public Integer getTimeLeft() {
        return this.timeLeft;
    }

    public Boolean getTracking() {
        return this.isTracking;
    }

    @Nullable
    public String getUsersId() {
        return this.usersId;
    }

    public long getUtcTimestamp() {
        return this.utcTimestamp;
    }

    public boolean isIFrame() {
        return this.isIFrame;
    }

    public boolean isKeepAliveFrame() {
        return this.isKeepAliveFrame;
    }

    public boolean isMute() {
        return this.mute;
    }

    public boolean isRecording() {
        return this.isRecording;
    }

    public boolean isTwoWayAudioActive() {
        return this.isTwoWayAudioActive;
    }

    public void setCurrentFrameTimeMs(Long l11) {
        this.currentFrameTimeMs = l11;
    }

    public void setCurrentPresetId(Integer num) {
        this.currentPresetId = num;
    }

    public void setDetectAreas(List<DetectArea> list) {
        this.detectAreas = list;
    }

    public void setFrameRate(Integer num) {
        this.frameRate = num;
    }

    public void setIFrame(boolean z11) {
        this.isIFrame = z11;
    }

    public void setIsIFrame(boolean z11) {
        this.isIFrame = z11;
    }

    public void setKeepAliveFrame(boolean z11) {
        this.isKeepAliveFrame = z11;
    }

    public void setMediaDataFormat(MediaDataFormat mediaDataFormat) {
        this.mediaDataFormat = mediaDataFormat;
    }

    public void setMute(boolean z11) {
        this.mute = z11;
    }

    public void setPatrolOn(Boolean bool) {
        this.isPatrolOn = bool;
    }

    public void setPtsUs(long j11) {
        this.ptsUs = j11;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setRecorderTimeLeft(Integer num) {
        this.recorderTimeLeft = num;
    }

    public void setRecording(boolean z11) {
        this.isRecording = z11;
    }

    public void setSirenTimeLeft(Integer num) {
        this.sirenTimeLeft = num;
    }

    public void setStreamNetworkType(StreamNetworkType streamNetworkType) {
        this.streamNetworkType = streamNetworkType;
    }

    public void setStreamType(StreamType streamType) {
        this.streamType = streamType;
    }

    public void setTimeLeft(Integer num) {
        this.timeLeft = num;
    }

    public void setTracking(Boolean bool) {
        this.isTracking = bool;
    }

    public void setTwoWayAudioActive(boolean z11) {
        this.isTwoWayAudioActive = z11;
    }

    public void setUsersId(String str) {
        this.usersId = str;
    }

    public void setUtcTimestamp(long j11) {
        this.utcTimestamp = j11;
    }

    public String toString() {
        return "MediaData{streamType=" + this.streamType + ", isIFrame=" + this.isIFrame + ", isPatrolOn=" + this.isPatrolOn + ", isTracking=" + this.isTracking + ", utcTimestamp=" + this.utcTimestamp + ", isTwoWayAudioActive=" + this.isTwoWayAudioActive + ", timeLeft=" + this.timeLeft + ", sirenTimeLeft=" + this.sirenTimeLeft + ", currentPresetId=" + this.currentPresetId + ", usersId='" + this.usersId + "', currentFrameTimeMs=" + this.currentFrameTimeMs + ", frameRate=" + this.frameRate + ", isKeepAliveFrame=" + this.isKeepAliveFrame + ", streamNetworkType=" + this.streamNetworkType + ", mediaDataFormat=" + this.mediaDataFormat + ", ptsUs=" + this.ptsUs + ", mute=" + this.mute + '}';
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MediaData m133clone() {
        MediaData mediaData = new MediaData();
        byte[] bArr = this.rawData;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            mediaData.rawData = bArr2;
        }
        mediaData.streamType = this.streamType;
        mediaData.isIFrame = this.isIFrame;
        mediaData.isPatrolOn = this.isPatrolOn;
        mediaData.isTracking = this.isTracking;
        mediaData.utcTimestamp = this.utcTimestamp;
        mediaData.isTwoWayAudioActive = this.isTwoWayAudioActive;
        mediaData.timeLeft = this.timeLeft;
        mediaData.sirenTimeLeft = this.sirenTimeLeft;
        mediaData.currentPresetId = this.currentPresetId;
        mediaData.detectAreas = this.detectAreas;
        mediaData.usersId = this.usersId;
        mediaData.currentFrameTimeMs = this.currentFrameTimeMs;
        mediaData.frameRate = this.frameRate;
        mediaData.isKeepAliveFrame = this.isKeepAliveFrame;
        mediaData.streamNetworkType = this.streamNetworkType;
        mediaData.mediaDataFormat = this.mediaDataFormat;
        mediaData.ptsUs = this.ptsUs;
        mediaData.mute = this.mute;
        return mediaData;
    }
}
