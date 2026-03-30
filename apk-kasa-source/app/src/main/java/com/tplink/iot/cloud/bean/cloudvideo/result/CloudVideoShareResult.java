package com.tplink.iot.cloud.bean.cloudvideo.result;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoShareResult {

    @c("expireTtlSeconds")
    private long expireTtlSeconds;

    @c("password")
    private String password;

    @c("sharingId")
    private String sharingId;

    @c("url")
    private String shortUrl;

    public long getExpireTtlSeconds() {
        return this.expireTtlSeconds;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSharingId() {
        return this.sharingId;
    }

    public String getShortUrl() {
        return this.shortUrl;
    }

    public void setExpireTtlSeconds(long j11) {
        this.expireTtlSeconds = j11;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSharingId(String str) {
        this.sharingId = str;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }
}
