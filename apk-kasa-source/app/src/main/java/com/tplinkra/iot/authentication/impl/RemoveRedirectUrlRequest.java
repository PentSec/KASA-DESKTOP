package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveRedirectUrlRequest extends Request {
    private String clientId;
    private String clientSecret;
    private String redirectUrl;

    public String getClientId() {
        return this.clientId;
    }

    public String getClientSecret() {
        return this.clientSecret;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.removeRedirectUrl;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientSecret(String str) {
        this.clientSecret = str;
    }

    public void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }
}
