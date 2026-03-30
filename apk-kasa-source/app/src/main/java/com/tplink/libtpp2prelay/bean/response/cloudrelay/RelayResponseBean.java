package com.tplink.libtpp2prelay.bean.response.cloudrelay;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RelayResponseBean {

    @c("elb_cookie")
    private String cookie;

    @c("dev_imp_version")
    private int devImpVersion;

    @c("is_encrypted")
    private int encrypted;

    @c("is_prepared")
    private int prepared;

    @c("sid")
    private String sid;

    public String getCookie() {
        return this.cookie;
    }

    public int getDevImpVersion() {
        return this.devImpVersion;
    }

    public int getEncrypted() {
        return this.encrypted;
    }

    public int getPrepared() {
        return this.prepared;
    }

    public String getSid() {
        return this.sid;
    }

    public void setCookie(String cookie) {
        this.cookie = cookie;
    }

    public void setDevImpVersion(int devImpVersion) {
        this.devImpVersion = devImpVersion;
    }

    public void setEncrypted(int encrypted) {
        this.encrypted = encrypted;
    }

    public void setPrepared(int prepared) {
        this.prepared = prepared;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }
}
