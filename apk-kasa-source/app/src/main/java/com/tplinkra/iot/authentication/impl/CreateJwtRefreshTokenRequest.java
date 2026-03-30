package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.JwtRefreshToken;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateJwtRefreshTokenRequest extends Request {
    private JwtRefreshToken jwtRefreshToken;

    public JwtRefreshToken getJwtRefreshToken() {
        return this.jwtRefreshToken;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.createJwtRefreshToken;
    }

    public void setJwtRefreshToken(JwtRefreshToken jwtRefreshToken) {
        this.jwtRefreshToken = jwtRefreshToken;
    }
}
