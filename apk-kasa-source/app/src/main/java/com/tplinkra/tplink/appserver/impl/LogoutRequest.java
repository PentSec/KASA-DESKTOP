package com.tplinkra.tplink.appserver.impl;

/* JADX INFO: loaded from: classes7.dex */
public class LogoutRequest extends AppServerRequest {
    private String email;

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "logout";
    }

    public void setEmail(String str) {
        this.email = str;
    }
}
