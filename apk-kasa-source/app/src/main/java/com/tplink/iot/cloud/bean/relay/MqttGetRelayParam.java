package com.tplink.iot.cloud.bean.relay;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MqttGetRelayParam {

    @c("clientToken")
    private String clientToken;

    @c("requestRelayParams")
    private RelayParamWrapper requestRelayParams;

    @c("timestamp")
    private Long timestamp;

    @c("userToken")
    private String userToken;

    public MqttGetRelayParam(String str, Long l11, RelayParamWrapper relayParamWrapper, String str2) {
        this.userToken = str;
        this.timestamp = l11;
        this.requestRelayParams = relayParamWrapper;
        this.clientToken = str2;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public RelayParamWrapper getRequestRelayParams() {
        return this.requestRelayParams;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public String getUserToken() {
        return this.userToken;
    }

    public void setClientToken(String str) {
        this.clientToken = str;
    }

    public void setRequestRelayParams(RelayParamWrapper relayParamWrapper) {
        this.requestRelayParams = relayParamWrapper;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public void setUserToken(String str) {
        this.userToken = str;
    }
}
