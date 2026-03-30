package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveAuthorizationRequest extends Request {
    private Long authorizationId;

    public Long getAuthorizationId() {
        return this.authorizationId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.removeAuthorization;
    }

    public void setAuthorizationId(Long l11) {
        this.authorizationId = l11;
    }
}
