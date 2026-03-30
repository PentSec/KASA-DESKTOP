package com.tplinkra.iot.authentication.jwt.impl;

/* JADX INFO: loaded from: classes7.dex */
public class GenerateJwtTokenResponse {
    private String jwtToken;

    public static final class Builder {
        private String jwtToken;

        public GenerateJwtTokenResponse build() {
            GenerateJwtTokenResponse generateJwtTokenResponse = new GenerateJwtTokenResponse();
            generateJwtTokenResponse.setJwtToken(this.jwtToken);
            return generateJwtTokenResponse;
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

    public void setJwtToken(String str) {
        this.jwtToken = str;
    }
}
