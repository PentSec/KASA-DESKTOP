package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateAuthorizationRequest extends Request {
    private Authorization authorization;
    private boolean implicitAuth;

    public Authorization getAuthorization() {
        return this.authorization;
    }

    public boolean getImplicitAuth() {
        return this.implicitAuth;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.createAuthorization;
    }

    public void setAuthorization(Authorization authorization) {
        this.authorization = authorization;
    }

    public void setImplicitAuth(boolean z11) {
        this.implicitAuth = z11;
    }
}
