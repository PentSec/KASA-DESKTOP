package com.tplink.libtpappcommonmedia.bean;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class MediaConnectionParam {
    private int cloudType;
    private String cookie;
    private String customParams;
    private String localReqUrl;
    private String playerId;
    private long preConnectionSuccessTime = 0;
    private String relayBussinessUrl;
    private String relayHost;
    private String relayIp;
    private String relayReqUrl;
    private String relayToken;
    private int resolution;
    private String session;
    private int streamType;

    public int getCloudType() {
        return this.cloudType;
    }

    public String getCookie() {
        return this.cookie;
    }

    public String getCustomParams() {
        return this.customParams;
    }

    public String getLocalReqUrl() {
        return this.localReqUrl;
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public long getPreConnectionSuccessTime() {
        return this.preConnectionSuccessTime;
    }

    public String getRelayBussinessUrl() {
        return this.relayBussinessUrl;
    }

    public String getRelayHost() {
        return this.relayHost;
    }

    public String getRelayIp() {
        return this.relayIp;
    }

    public String getRelayReqUrl() {
        return this.relayReqUrl;
    }

    public String getRelayToken() {
        return this.relayToken;
    }

    public int getResolution() {
        return this.resolution;
    }

    public String getSession() {
        return this.session;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public boolean isExpire() {
        return System.currentTimeMillis() - this.preConnectionSuccessTime > 120000;
    }

    public void setCloudType(int cloudType) {
        this.cloudType = cloudType;
    }

    public void setCookie(String cookie) {
        this.cookie = cookie;
    }

    public void setCustomParams(String customParams) {
        this.customParams = customParams;
    }

    public void setLocalReqUrl(String localReqUrl) {
        this.localReqUrl = localReqUrl;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public void setPreConnectionSuccessTime(long preConnectionSuccessTime) {
        this.preConnectionSuccessTime = preConnectionSuccessTime;
    }

    public void setRelayBussinessUrl(String relayBussinessUrl) {
        this.relayBussinessUrl = relayBussinessUrl;
    }

    public void setRelayHost(String relayHost) {
        this.relayHost = relayHost;
    }

    public void setRelayIp(String relayIp) {
        this.relayIp = relayIp;
    }

    public void setRelayReqUrl(String relayReqUrl) {
        this.relayReqUrl = relayReqUrl;
    }

    public void setRelayToken(String relayToken) {
        this.relayToken = relayToken;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public void setStreamType(int streamType) {
        this.streamType = streamType;
    }

    @NonNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MediaConnectionParam m103clone() {
        MediaConnectionParam mediaConnectionParam = new MediaConnectionParam();
        mediaConnectionParam.setResolution(this.resolution);
        mediaConnectionParam.setStreamType(this.streamType);
        mediaConnectionParam.setCookie(this.cookie);
        mediaConnectionParam.setSession(this.session);
        mediaConnectionParam.setPlayerId(this.playerId);
        mediaConnectionParam.setRelayToken(this.relayToken);
        mediaConnectionParam.setRelayIp(this.relayIp);
        mediaConnectionParam.setRelayHost(this.relayHost);
        mediaConnectionParam.setRelayBussinessUrl(this.relayBussinessUrl);
        mediaConnectionParam.setLocalReqUrl(this.localReqUrl);
        mediaConnectionParam.setRelayReqUrl(this.relayReqUrl);
        mediaConnectionParam.setPreConnectionSuccessTime(this.preConnectionSuccessTime);
        return mediaConnectionParam;
    }
}
