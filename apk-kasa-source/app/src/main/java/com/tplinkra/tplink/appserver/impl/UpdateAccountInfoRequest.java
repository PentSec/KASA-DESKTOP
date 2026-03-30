package com.tplinkra.tplink.appserver.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateAccountInfoRequest extends AppServerRequest {
    private String email;
    private String nickname;
    private String regionCode;

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.updateAccountInfo;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }
}
