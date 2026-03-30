package com.tplinkra.jwt.auth.actors;

import com.tplinkra.jwt.auth.model.AbstractJwtPayload;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class JwtSubscriber extends AbstractJwtPayload {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("em")
    private String f73064h;

    public String getEmail() {
        return this.f73064h;
    }

    public void setEmail(String str) {
        this.f73064h = str;
    }
}
