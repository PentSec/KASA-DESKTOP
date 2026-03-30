package com.tplink.libtpmediastatistics.stat;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraConnInfo {
    public static final int CIPC = 1;
    public static final int MQTT = 2;
    public static final int OLD = 0;

    @c("fail_rsn")
    private String failReason;

    @c("fail_time")
    private Long failTime;

    @c("get_url_time")
    private Long getUrlTime;

    @c("prepared_time")
    private Long preparedTime;

    @c("relay_mode")
    private Integer relayMode;

    @c("start_time")
    private Long startTime;

    @c("suc_time")
    private Long sucTime;

    @c("using_pre")
    private Integer usingPreConnect;

    public String getFailReason() {
        return this.failReason;
    }

    public Long getFailTime() {
        return this.failTime;
    }

    public Long getGetUrlTime() {
        return this.getUrlTime;
    }

    public Long getPreparedTime() {
        return this.preparedTime;
    }

    public Integer getRelayMode() {
        return this.relayMode;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public Long getSucTime() {
        return this.sucTime;
    }

    public Integer getUsingPreConnect() {
        return this.usingPreConnect;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason;
    }

    public void setFailTime(Long failTime) {
        this.failTime = failTime;
    }

    public void setGetUrlTime(Long getUrlTime) {
        this.getUrlTime = getUrlTime;
    }

    public void setPreparedTime(Long preparedTime) {
        this.preparedTime = preparedTime;
    }

    public void setRelayMode(Integer relayMode) {
        this.relayMode = relayMode;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public void setSucTime(Long sucTime) {
        this.sucTime = sucTime;
    }

    public void setUsingPreConnect(Integer usingPreConnect) {
        this.usingPreConnect = usingPreConnect;
    }

    public String toString() {
        return "CameraConnInfo{\nstartTime=" + this.startTime + "\n, preparedTime=" + this.preparedTime + "\n, sucTime=" + this.sucTime + "\n, failTime=" + this.failTime + "\n, failReason='" + this.failReason + "'\n, usingPreConnect=" + this.usingPreConnect + "\n, relayMode=" + this.relayMode + "\n, getUrlTime=" + this.getUrlTime + "\n}";
    }
}
