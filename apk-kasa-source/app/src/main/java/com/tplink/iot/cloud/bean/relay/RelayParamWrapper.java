package com.tplink.iot.cloud.bean.relay;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class RelayParamWrapper {

    @c("relayParamsJson")
    private RelayParam relayParamsJson;

    public RelayParamWrapper(RelayParam relayParam) {
        this.relayParamsJson = relayParam;
    }

    public RelayParam getRelayParamsJson() {
        return this.relayParamsJson;
    }

    public void setRelayParamsJson(RelayParam relayParam) {
        this.relayParamsJson = relayParam;
    }
}
