package com.tplinkra.iot.authentication.jwt.impl;

/* JADX INFO: loaded from: classes7.dex */
public class ValidateJwtTokenResponse<T> {
    private T payload;

    public static final class Builder<T> {
        private T payload;

        public ValidateJwtTokenResponse<T> build() {
            ValidateJwtTokenResponse<T> validateJwtTokenResponse = new ValidateJwtTokenResponse<>();
            validateJwtTokenResponse.setPayload(this.payload);
            return validateJwtTokenResponse;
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
