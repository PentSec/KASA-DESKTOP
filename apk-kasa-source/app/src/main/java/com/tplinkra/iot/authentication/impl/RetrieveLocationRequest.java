package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLocationRequest extends Request {
    private String externalId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72719id;

    public String getExternalId() {
        return this.externalId;
    }

    public Long getId() {
        return this.f72719id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveLocation;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public void setId(Long l11) {
        this.f72719id = l11;
    }
}
