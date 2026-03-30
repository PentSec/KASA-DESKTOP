package com.tplinkra.iot.authentication.model;

import com.tplinkra.iot.authentication.enumeration.IntegrationStatus;

/* JADX INFO: loaded from: classes7.dex */
public class IntegrationState {
    private Long authorizationId;
    private Long createdOn;
    private String errorCode;
    private String errorDescription;
    private String integrationId;
    private String region;
    private String state;
    private IntegrationStatus status;
    private Long ttl;
    private Long updatedOn;

    public static final class Builder {
        private Long authorizationId;
        private Long createdOn;
        private String errorCode;
        private String errorDescription;
        private String integrationId;
        private String region;
        private String state;
        private IntegrationStatus status;
        private Long ttl;
        private Long updatedOn;

        public static Builder anIntegrationState() {
            return new Builder();
        }

        public Builder authorizationId(Long l11) {
            this.authorizationId = l11;
            return this;
        }

        public IntegrationState build() {
            IntegrationState integrationState = new IntegrationState();
            integrationState.setState(this.state);
            integrationState.setIntegrationId(this.integrationId);
            integrationState.setStatus(this.status);
            integrationState.setErrorCode(this.errorCode);
            integrationState.setErrorDescription(this.errorDescription);
            integrationState.setAuthorizationId(this.authorizationId);
            integrationState.setCreatedOn(this.createdOn);
            integrationState.setUpdatedOn(this.updatedOn);
            integrationState.setTtl(this.ttl);
            integrationState.setRegion(this.region);
            return integrationState;
        }

        public Builder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public Builder errorCode(String str) {
            this.errorCode = str;
            return this;
        }

        public Builder errorDescription(String str) {
            this.errorDescription = str;
            return this;
        }

        public Builder integrationId(String str) {
            this.integrationId = str;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder state(String str) {
            this.state = str;
            return this;
        }

        public Builder status(IntegrationStatus integrationStatus) {
            this.status = integrationStatus;
            return this;
        }

        public Builder ttl(Long l11) {
            this.ttl = l11;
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

    public Long getAuthorizationId() {
        return this.authorizationId;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public String getIntegrationId() {
        return this.integrationId;
    }

    public String getRegion() {
        return this.region;
    }

    public String getState() {
        return this.state;
    }

    public IntegrationStatus getStatus() {
        return this.status;
    }

    public Long getTtl() {
        return this.ttl;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAuthorizationId(Long l11) {
        this.authorizationId = l11;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public void setIntegrationId(String str) {
        this.integrationId = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setStatus(IntegrationStatus integrationStatus) {
        this.status = integrationStatus;
    }

    public void setTtl(Long l11) {
        this.ttl = l11;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
