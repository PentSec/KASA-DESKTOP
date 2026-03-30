package com.tplinkra.iot.authentication.jwt.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GenerateJwtTokenRequest<T> extends Request {
    private static final String method = "generateJwtToken";
    private T payload;

    public static final class Builder<T> {
        private T payload;

        public GenerateJwtTokenRequest<T> build() {
            GenerateJwtTokenRequest<T> generateJwtTokenRequest = new GenerateJwtTokenRequest<>();
            generateJwtTokenRequest.setPayload(this.payload);
            return generateJwtTokenRequest;
        }

        public Builder<T> payload(T t11) {
            this.payload = t11;
            return this;
        }

        private Builder() {
        }
    }

    public static <T> Builder<T> builder() {
        return new Builder<>();
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return method;
    }

    public T getPayload() {
        return this.payload;
    }

    public void setPayload(T t11) {
        this.payload = t11;
    }
}
