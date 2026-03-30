package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.LinkingState;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLinkingStateResponse extends Response {
    private LinkingState linkingState;

    public LinkingState getLinkingState() {
        return this.linkingState;
    }

    public void setLinkingState(LinkingState linkingState) {
        this.linkingState = linkingState;
    }
}
