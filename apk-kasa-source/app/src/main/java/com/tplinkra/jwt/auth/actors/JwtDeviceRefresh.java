package com.tplinkra.jwt.auth.actors;

import com.tplinkra.jwt.auth.model.AbstractJwtPayload;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class JwtDeviceRefresh extends AbstractJwtPayload {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("did")
    private String f73060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c("aid")
    private Long f73061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @c("rgn")
    private String f73062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @c("em")
    private String f73063k;

    public static final class Builder {
        private Builder() {
        }
    }

    public Long getAccountId() {
        return this.f73061i;
    }

    public String getDeviceId() {
        return this.f73060h;
    }

    public String getEmail() {
        return this.f73063k;
    }

    public String getRegion() {
        return this.f73062j;
    }

    public void setAccountId(Long l11) {
        this.f73061i = l11;
    }

    public void setDeviceId(String str) {
        this.f73060h = str;
    }

    public void setEmail(String str) {
        this.f73063k = str;
    }

    public void setRegion(String str) {
        this.f73062j = str;
    }
}
