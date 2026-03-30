package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class PreAuthorizeRequest extends Request {
    private Authorization authorization;

    public Authorization getAuthorization() {
        return this.authorization;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.preAuthorize;
    }

    public void setAuthorization(Authorization authorization) {
        this.authorization = authorization;
    }
}
