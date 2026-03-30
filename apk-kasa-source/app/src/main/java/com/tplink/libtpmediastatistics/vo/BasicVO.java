package com.tplink.libtpmediastatistics.vo;

/* JADX INFO: loaded from: classes6.dex */
public class BasicVO {
    private String appID;
    private String clientType;
    private String devID;
    private String devModel;
    private String firmwareVersion;
    private String networkType;
    private String streamType;

    public String getAppID() {
        return this.appID;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getDevID() {
        return this.devID;
    }

    public String getDevModel() {
        return this.devModel;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public String getStreamType() {
        return this.streamType;
    }

    public void setAppID(String appID) {
        this.appID = appID;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public void setDevID(String devID) {
        this.devID = devID;
    }

    public void setDevModel(String devModel) {
        this.devModel = devModel;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public void setStreamType(String streamType) {
        this.streamType = streamType;
    }

    public String toString() {
        return "BasicVO{streamType='" + this.streamType + "', devID='" + this.devID + "', appID='" + this.appID + "', clientType='" + this.clientType + "', networkType='" + this.networkType + "', devModel='" + this.devModel + "', firmwareVersion='" + this.firmwareVersion + "'}";
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BasicVO m107clone() {
        BasicVO basicVO = new BasicVO();
        basicVO.setFirmwareVersion(this.firmwareVersion);
        basicVO.setStreamType(this.streamType);
        basicVO.setNetworkType(this.networkType);
        basicVO.setDevModel(this.devModel);
        basicVO.setAppID(this.appID);
        basicVO.setClientType(this.clientType);
        basicVO.setDevID(this.devID);
        return basicVO;
    }
}
