package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteJwtRefreshTokenRequest extends Request {
    private String clientId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72703id;
    private String subject;
    private Long verifyAccountId;

    public String getClientId() {
        return this.clientId;
    }

    public String getId() {
        return this.f72703id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.deleteJwtRefreshToken;
    }

    public String getSubject() {
        return this.subject;
    }

    public Long getVerifyAccountId() {
        return this.verifyAccountId;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setId(String str) {
        this.f72703id = str;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public void setVerifyAccountId(Long l11) {
        this.verifyAccountId = l11;
    }
}
