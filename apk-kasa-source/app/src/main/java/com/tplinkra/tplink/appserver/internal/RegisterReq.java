package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
class RegisterReq {
    private String cloudPassword;
    private String email;
    private String locale;
    private String nickname;
    private String username;

    RegisterReq() {
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getEmail() {
        return this.email;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
