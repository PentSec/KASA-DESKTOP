package com.tplinkra.iot.authentication.jwt.impl;

/* JADX INFO: loaded from: classes7.dex */
public class DecodeJwtTokenResponse<T> {
    private T payload;

    public static final class Builder<T> {
        private T payload;

        public DecodeJwtTokenResponse<T> build() {
            DecodeJwtTokenResponse<T> decodeJwtTokenResponse = new DecodeJwtTokenResponse<>();
            decodeJwtTokenResponse.setPayload(this.payload);
            return decodeJwtTokenResponse;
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

    public T getPayload() {
        return this.payload;
    }

    public void setPayload(T t11) {
        this.payload = t11;
    }
}
