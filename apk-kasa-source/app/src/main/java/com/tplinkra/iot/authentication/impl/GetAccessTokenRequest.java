package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetAccessTokenRequest extends Request {
    private String accessToken;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72708id;

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getId() {
        return this.f72708id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.getAccessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setId(Long l11) {
        this.f72708id = l11;
    }
}
