package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetAuthorizationResponse extends Response {
    private Authorization authorization;

    public Authorization getAuthorization() {
        return this.authorization;
    }

    public void setAuthorization(Authorization authorization) {
        this.authorization = authorization;
    }
}
