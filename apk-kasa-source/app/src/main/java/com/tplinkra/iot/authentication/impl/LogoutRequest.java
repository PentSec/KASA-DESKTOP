package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class LogoutRequest extends Request {
    private String clientId;
    private String email;
    private String token;
    private Boolean useAppServerAuthProvider;

    public String getClientId() {
        return this.clientId;
    }

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "logout";
    }

    public String getToken() {
        return this.token;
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

    public void setToken(String str) {
        this.token = str;
    }

    public void setUseAppServerAuthProvider(Boolean bool) {
        this.useAppServerAuthProvider = bool;
    }
}
