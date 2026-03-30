package com.tplinkra.jwt.auth.actors;

import com.tplinkra.jwt.auth.model.AbstractJwtPayload;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class JwtDevice extends AbstractJwtPayload {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("did")
    private String f73054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c("aid")
    private Long f73055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @c("rgn")
    private String f73056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @c("em")
    private String f73057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @c("loc")
    private String f73058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @c("cc")
    private String f73059m;

    public static final class Builder {
        private Builder() {
        }
    }

    public Long getAccountId() {
        return this.f73055i;
    }

    public String getCountry() {
        return this.f73059m;
    }

    public String getDeviceId() {
        return this.f73054h;
    }

    public String getEmail() {
        return this.f73057k;
    }

    public String getLocale() {
        return this.f73058l;
    }

    public String getRegion() {
        return this.f73056j;
    }

    public void setAccountId(Long l11) {
        this.f73055i = l11;
    }

    public void setCountry(String str) {
        this.f73059m = str;
    }

    public void setDeviceId(String str) {
        this.f73054h = str;
    }

    public void setEmail(String str) {
        this.f73057k = str;
    }

    public void setLocale(String str) {
        this.f73058l = str;
    }

    public void setRegion(String str) {
        this.f73056j = str;
    }
}
