package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.AccessToken;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetAccessTokenResponse extends Response {
    private AccessToken accessToken;

    public AccessToken getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(AccessToken accessToken) {
        this.accessToken = accessToken;
    }
}
