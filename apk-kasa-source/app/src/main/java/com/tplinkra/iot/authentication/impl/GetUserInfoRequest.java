package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetUserInfoRequest extends Request {
    private Long clientId;

    public Long getClientId() {
        return this.clientId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.getUserInfo;
    }

    public void setClientId(Long l11) {
        this.clientId = l11;
    }
}
