package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class ExpireSubscriptionRequest extends Request {
    private Long accountId;
    private Long activitySizeLimit;
    private Long activityTimeLimit;
    private String deviceId;
    private String deviceModel;
    private Long snapshotTimeLimit;
    private Long subscriptionEventTime;
    private Boolean updateEligibility;

    public static final class ExpireSubscriptionRequestBuilder {
        private Long accountId;
        private Long activitySizeLimit;
        private Long activityTimeLimit;
        private String deviceId;
        private String deviceModel;
        private Long snapshotTimeLimit;
        private Long subscriptionEventTime;
        private Boolean updateEligibility;

        public static ExpireSubscriptionRequestBuilder anExpireSubscriptionRequest() {
            return new ExpireSubscriptionRequestBuilder();
        }

        public ExpireSubscriptionRequestBuilder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public ExpireSubscriptionRequestBuilder activitySizeLimit(Long l11) {
            this.activitySizeLimit = l11;
            return this;
        }

        public ExpireSubscriptionRequestBuilder activityTimeLimit(Long l11) {
            this.activityTimeLimit = l11;
            return this;
        }

        public ExpireSubscriptionRequest build() {
            ExpireSubscriptionRequest expireSubscriptionRequest = new ExpireSubscriptionRequest();
            expireSubscriptionRequest.setAccountId(this.accountId);
            expireSubscriptionRequest.setDeviceId(this.deviceId);
            expireSubscriptionRequest.setDeviceModel(this.deviceModel);
            expireSubscriptionRequest.setSubscriptionEventTime(this.subscriptionEventTime);
            expireSubscriptionRequest.setSnapshotTimeLimit(this.snapshotTimeLimit);
            expireSubscriptionRequest.setActivityTimeLimit(this.activityTimeLimit);
            expireSubscriptionRequest.setActivitySizeLimit(this.activitySizeLimit);
            expireSubscriptionRequest.setUpdateEligibility(this.updateEligibility);
            return expireSubscriptionRequest;
        }

        public ExpireSubscriptionRequestBuilder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public ExpireSubscriptionRequestBuilder deviceModel(String str) {
            this.deviceModel = str;
            return this;
        }

        public ExpireSubscriptionRequestBuilder snapshotTimeLimit(Long l11) {
            this.snapshotTimeLimit = l11;
            return this;
        }

        public ExpireSubscriptionRequestBuilder subscriptionEventTime(Long l11) {
            this.subscriptionEventTime = l11;
            return this;
        }

        public ExpireSubscriptionRequestBuilder updateEligibility(Boolean bool) {
            this.updateEligibility = bool;
            return this;
        }

        private ExpireSubscriptionRequestBuilder() {
        }
    }

    public static ExpireSubscriptionRequestBuilder builder() {
        return new ExpireSubscriptionRequestBuilder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Long getActivitySizeLimit() {
        return this.activitySizeLimit;
    }

    public Long getActivityTimeLimit() {
        return this.activityTimeLimit;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "expireSubscription";
    }

    public Long getSnapshotTimeLimit() {
        return this.snapshotTimeLimit;
    }

    public Long getSubscriptionEventTime() {
        return this.subscriptionEventTime;
    }

    public Boolean getUpdateEligibility() {
        return this.updateEligibility;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setActivitySizeLimit(Long l11) {
        this.activitySizeLimit = l11;
    }

    public void setActivityTimeLimit(Long l11) {
        this.activityTimeLimit = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setSnapshotTimeLimit(Long l11) {
        this.snapshotTimeLimit = l11;
    }

    public void setSubscriptionEventTime(Long l11) {
        this.subscriptionEventTime = l11;
    }

    public void setUpdateEligibility(Boolean bool) {
        this.updateEligibility = bool;
    }
}
