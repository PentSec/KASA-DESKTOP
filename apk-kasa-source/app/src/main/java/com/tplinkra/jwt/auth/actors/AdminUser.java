package com.tplinkra.jwt.auth.actors;

import com.tplinkra.jwt.auth.model.AbstractJwtPayload;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class AdminUser extends AbstractJwtPayload {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f73051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c("cognito:username")
    private String f73052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @c("custom:role")
    private String f73053j;

    public String getEmail() {
        return this.f73051h;
    }

    public String getExtId() {
        return this.f73052i;
    }

    public String getRole() {
        return this.f73053j;
    }

    public void setEmail(String str) {
        this.f73051h = str;
    }

    public void setExtId(String str) {
        this.f73052i = str;
    }

    public void setRole(String str) {
        this.f73053j = str;
    }
}
