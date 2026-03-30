package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveUserRequest extends Request {
    private Long userId;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.removeUser;
    }

    public Long getUserId() {
        return this.userId;
    }

    public void setUserId(Long l11) {
        this.userId = l11;
    }
}
