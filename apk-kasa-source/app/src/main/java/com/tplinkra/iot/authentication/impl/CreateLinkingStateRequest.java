package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.LinkingState;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLinkingStateRequest extends Request {
    private LinkingState linkingState;

    public LinkingState getLinkingState() {
        return this.linkingState;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.createLinkingState;
    }

    public void setLinkingState(LinkingState linkingState) {
        this.linkingState = linkingState;
    }
}
