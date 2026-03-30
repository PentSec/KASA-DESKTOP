package com.tplinkra.tplink.appserver.impl;

import com.tplinkra.common.pii.PII;

/* JADX INFO: loaded from: classes7.dex */
public class GetAccountInfoResponse extends AppServerResponse {

    @PII
    private String email;
    private String nickname;

    @PII
    private String phone;
    private String regTime;

    @PII
    private String username;

    public String getEmail() {
        return this.email;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public String getUsername() {
        return this.username;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
