package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteLinkedTerminalRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72705id;

    public Long getId() {
        return this.f72705id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.deleteLinkedTerminal;
    }

    public void setId(Long l11) {
        this.f72705id = l11;
    }
}
