package com.tplinkra.kasacare.v2.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class IsFreeTrialConsumedRequest extends Request {
    private Long accountId;
    private String deviceId;

    public static final class Builder {
        private Long accountId;
        private String deviceId;

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public IsFreeTrialConsumedRequest build() {
            IsFreeTrialConsumedRequest isFreeTrialConsumedRequest = new IsFreeTrialConsumedRequest();
            isFreeTrialConsumedRequest.setAccountId(this.accountId);
            isFreeTrialConsumedRequest.setDeviceId(this.deviceId);
            return isFreeTrialConsumedRequest;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "isFreeTrialConsumed";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
