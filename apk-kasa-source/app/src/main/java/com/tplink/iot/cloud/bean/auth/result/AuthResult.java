package com.tplink.iot.cloud.bean.auth.result;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class AuthResult {
    private long expireTimeMillis;

    @c("jwtExpiresIn")
    private long expires;

    @c("jwt")
    private String jsonWebToken;

    public long getExpireTimeMillis() {
        return this.expireTimeMillis;
    }

    public long getExpires() {
        return this.expires;
    }

    public String getJsonWebToken() {
        return this.jsonWebToken;
    }

    public boolean isExpired() {
        return this.expireTimeMillis < System.currentTimeMillis();
    }

    public void setExpireTimeMillis(long j11) {
        this.expireTimeMillis = j11;
    }

    public void setExpires(long j11) {
        this.expires = j11;
    }

    public void setJsonWebToken(String str) {
        this.jsonWebToken = str;
    }
}
