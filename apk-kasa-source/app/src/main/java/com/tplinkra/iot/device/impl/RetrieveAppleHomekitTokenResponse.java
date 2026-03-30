package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.model.HomekitToken;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAppleHomekitTokenResponse extends Response {
    private HomekitToken token;

    public HomekitToken getToken() {
        return this.token;
    }

    public void setToken(HomekitToken homekitToken) {
        this.token = homekitToken;
    }
}
