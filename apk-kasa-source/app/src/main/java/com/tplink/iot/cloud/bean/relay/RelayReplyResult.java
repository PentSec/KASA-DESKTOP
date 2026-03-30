package com.tplink.iot.cloud.bean.relay;

/* JADX INFO: loaded from: classes4.dex */
public class RelayReplyResult {
    private String clientToken;
    private CommonResult commonResult;
    private String elbCookie;
    private String relayBussinessUrl;
    private String relayIp;
    private String relayToken;
    private String relayUrl;

    public String getClientToken() {
        return this.clientToken;
    }

    public CommonResult getCommonResult() {
        return this.commonResult;
    }

    public String getElbCookie() {
        return this.elbCookie;
    }

    public String getRelayBussinessUrl() {
        return this.relayBussinessUrl;
    }

    public String getRelayIp() {
        return this.relayIp;
    }

    public String getRelayToken() {
        return this.relayToken;
    }

    public String getRelayUrl() {
        return this.relayUrl;
    }

    public void setClientToken(String str) {
        this.clientToken = str;
    }

    public void setCommonResult(CommonResult commonResult) {
        this.commonResult = commonResult;
    }

    public void setElbCookie(String str) {
        this.elbCookie = str;
    }

    public void setRelayBussinessUrl(String str) {
        this.relayBussinessUrl = str;
    }

    public void setRelayIp(String str) {
        this.relayIp = str;
    }

    public void setRelayToken(String str) {
        this.relayToken = str;
    }

    public void setRelayUrl(String str) {
        this.relayUrl = str;
    }
}
