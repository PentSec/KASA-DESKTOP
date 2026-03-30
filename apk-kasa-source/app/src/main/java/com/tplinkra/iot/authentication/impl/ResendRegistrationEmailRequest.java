package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ResendRegistrationEmailRequest extends Request {
    private String clientId;
    private String email;
    private Boolean useAppServerAuthProvider;

    public String getClientId() {
        return this.clientId;
    }

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.resendRegistrationEmail;
    }

    public Boolean getUseAppServerAuthProvider() {
        return this.useAppServerAuthProvider;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setUseAppServerAuthProvider(Boolean bool) {
        this.useAppServerAuthProvider = bool;
    }
}
