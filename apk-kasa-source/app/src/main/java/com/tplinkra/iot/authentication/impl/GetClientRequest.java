package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetClientRequest extends Request {
    private String clientId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72712id;

    public String getClientId() {
        return this.clientId;
    }

    public Long getId() {
        return this.f72712id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.getClient;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setId(Long l11) {
        this.f72712id = l11;
    }
}
