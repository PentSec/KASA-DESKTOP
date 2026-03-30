package com.tplink.libtapoiotnetwork.transport.http.bean.login;

/* JADX INFO: loaded from: classes6.dex */
public class LoginDeviceRequest {
    private String password;
    private String password2;
    private String username;

    public String getPassword() {
        return this.password;
    }

    public String getPassword2() {
        return this.password2;
    }

    public String getUsername() {
        return this.username;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPassword2(String str) {
        this.password2 = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
