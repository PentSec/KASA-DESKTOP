package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveJwtRefreshTokenRequest extends Request {
    private String clientId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72715id;
    private String subject;

    public String getClientId() {
        return this.clientId;
    }

    public String getId() {
        return this.f72715id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveJwtRefreshToken;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setId(String str) {
        this.f72715id = str;
    }

    public void setSubject(String str) {
        this.subject = str;
    }
}
