package com.tplink.libtpmediastatistics.stat;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class BasicConnInfo {
    public static final int DOWNLOAD_IMAGE = 3;
    public static final int DOWNLOAD_VIDEO = 5;
    public static final int LOCAL = 4;
    public static final int P2P = 2;
    public static final int PLAYBACK = 1;
    public static final int PREVIEW = 0;
    public static final int RELAY = 1;
    public static final int TALK = 2;
    public static final int UNKNOWN = 0;
    public static final int UPLOAD_AUDIO = 4;
    public static final int UPNP = 3;

    @c("draw_frame_time")
    private Long drawFrameTime;

    @c("get_data_time")
    private Long getDataTime;

    @c("start_time")
    private Long startTime;

    @c("stop_rsn")
    private String stopReason;

    @c("stop_time")
    private Long stopTime;

    @c("suc_time")
    private Long sucTime;

    @c("suc_type")
    private Integer sucType;

    @c("busi_type")
    private Integer type;

    public Long getDrawFrameTime() {
        return this.drawFrameTime;
    }

    public Long getGetDataTime() {
        return this.getDataTime;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public String getStopReason() {
        return this.stopReason;
    }

    public Long getStopTime() {
        return this.stopTime;
    }

    public Long getSucTime() {
        return this.sucTime;
    }

    public Integer getSucType() {
        return this.sucType;
    }

    public Integer getType() {
        return this.type;
    }

    public void setDrawFrameTime(Long drawFrameTime) {
        this.drawFrameTime = drawFrameTime;
    }

    public void setGetDataTime(Long getDataTime) {
        this.getDataTime = getDataTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public void setStopReason(String stopReason) {
        this.stopReason = stopReason;
    }

    public void setStopTime(Long stopTime) {
        this.stopTime = stopTime;
    }

    public void setSucTime(Long sucTime) {
        this.sucTime = sucTime;
    }

    public void setSucType(Integer sucType) {
        this.sucType = sucType;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String toString() {
        return "BasicConnInfo{\ntype=" + this.type + "\n, startTime=" + this.startTime + "\n, stopTime=" + this.stopTime + "\n, stopReason='" + this.stopReason + "'\n, sucType=" + this.sucType + "\n, sucTime=" + this.sucTime + "\n, getDataTime=" + this.getDataTime + "\n, drawFrameTime=" + this.drawFrameTime + "\n}";
    }
}
