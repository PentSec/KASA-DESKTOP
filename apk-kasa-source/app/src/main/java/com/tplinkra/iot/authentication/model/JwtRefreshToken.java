package com.tplinkra.iot.authentication.model;

/* JADX INFO: loaded from: classes7.dex */
public class JwtRefreshToken {
    private String clientId;
    private Long createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72729id;
    private String refreshToken;
    private String subject;
    private Long updatedOn;

    public static final class Builder {
        private String clientId;
        private Long createdOn;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72730id;
        private String refreshToken;
        private String subject;
        private Long updatedOn;

        public JwtRefreshToken build() {
            JwtRefreshToken jwtRefreshToken = new JwtRefreshToken();
            jwtRefreshToken.setId(this.f72730id);
            jwtRefreshToken.setSubject(this.subject);
            jwtRefreshToken.setClientId(this.clientId);
            jwtRefreshToken.setRefreshToken(this.refreshToken);
            jwtRefreshToken.setCreatedOn(this.createdOn);
            jwtRefreshToken.setUpdatedOn(this.updatedOn);
            return jwtRefreshToken;
        }

        public Builder clientId(String str) {
            this.clientId = str;
            return this;
        }

        public Builder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public Builder id(String str) {
            this.f72730id = str;
            return this;
        }

        public Builder refreshToken(String str) {
            this.refreshToken = str;
            return this;
        }

        public Builder subject(String str) {
            this.subject = str;
            return this;
        }

        public Builder updatedOn(Long l11) {
            this.updatedOn = l11;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getClientId() {
        return this.clientId;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getId() {
        return this.f72729id;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getSubject() {
        return this.subject;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setId(String str) {
        this.f72729id = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
