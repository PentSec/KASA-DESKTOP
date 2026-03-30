package com.tplink.iot.cloud.bean.relay;

/* JADX INFO: loaded from: classes4.dex */
public class RelayParam {
    private Integer cloudType;
    private String customParams;
    private String deviceId;
    private String localReqUrl;
    private String playerId;
    private Integer preConnection;
    private String relayService;
    private String resolution;
    private Integer streamType;

    public RelayParam() {
    }

    public int getCloudType() {
        return this.cloudType.intValue();
    }

    public String getCustomParams() {
        return this.customParams;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getLocalReqUrl() {
        return this.localReqUrl;
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public int getPreConnection() {
        return this.preConnection.intValue();
    }

    public String getRelayService() {
        return this.relayService;
    }

    public String getResolution() {
        return this.resolution;
    }

    public Integer getStreamType() {
        return this.streamType;
    }

    public void setCloudType(int i11) {
        this.cloudType = Integer.valueOf(i11);
    }

    public void setCustomParams(String str) {
        this.customParams = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setLocalReqUrl(String str) {
        this.localReqUrl = str;
    }

    public void setPlayerId(String str) {
        this.playerId = str;
    }

    public void setPreConnection(int i11) {
        this.preConnection = Integer.valueOf(i11);
    }

    public void setRelayService(String str) {
        this.relayService = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setStreamType(Integer num) {
        this.streamType = num;
    }

    public RelayParam(String str, int i11, Integer num, String str2, int i12, String str3, String str4, String str5, String str6) {
        this.deviceId = str;
        this.cloudType = Integer.valueOf(i11);
        this.streamType = num;
        this.resolution = str2;
        this.preConnection = Integer.valueOf(i12);
        this.relayService = str3;
        this.localReqUrl = str4;
        this.playerId = str5;
        this.customParams = str6;
    }
}
