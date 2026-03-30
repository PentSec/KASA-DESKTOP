package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveClientRequest extends Request {
    private String clientId;

    public String getClientId() {
        return this.clientId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.removeClient;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }
}
