package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveAccessTokenRequest extends Request {
    Long accessTokenId;

    public Long getAccessTokenId() {
        return this.accessTokenId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.removeAccessToken;
    }

    public void setAccessTokenId(Long l11) {
        this.accessTokenId = this.accessTokenId;
    }
}
