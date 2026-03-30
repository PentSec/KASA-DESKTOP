package com.tplinkra.jwt.auth.actors;

import com.tplinkra.jwt.auth.model.AbstractJwtPayload;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class JwtVideoSharing extends AbstractJwtPayload {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c("aid")
    private Long f73065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c("rgn")
    private String f73066i;

    public static final class Builder {
        private Builder() {
        }
    }

    public Long getAccountId() {
        return this.f73065h;
    }

    public String getRegion() {
        return this.f73066i;
    }

    public void setAccountId(Long l11) {
        this.f73065h = l11;
    }

    public void setRegion(String str) {
        this.f73066i = str;
    }
}
