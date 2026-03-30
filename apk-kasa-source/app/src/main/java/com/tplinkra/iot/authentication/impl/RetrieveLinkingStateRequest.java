package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLinkingStateRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72718id;

    public Long getId() {
        return this.f72718id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveLinkingState;
    }

    public void setId(Long l11) {
        this.f72718id = l11;
    }
}
