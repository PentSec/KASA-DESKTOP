package com.tplinkra.iot.authentication.jwt.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DecodeJwtTokenRequest extends Request {
    private static final String method = "decodeJwtToken";
    private String jwtToken;

    public static final class Builder {
        private String jwtToken;

        public DecodeJwtTokenRequest build() {
            DecodeJwtTokenRequest decodeJwtTokenRequest = new DecodeJwtTokenRequest();
            decodeJwtTokenRequest.setJwtToken(this.jwtToken);
            return decodeJwtTokenRequest;
        }

        public Builder jwtToken(String str) {
            this.jwtToken = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getJwtToken() {
        return this.jwtToken;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return method;
    }

    public void setJwtToken(String str) {
        this.jwtToken = str;
    }
}
