package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class ActivateSubscriptionRequest extends Request {
    private Long accountId;
    private Long activitySizeLimit;
    private Long activityTimeLimit;
    private String deviceId;
    private String deviceModel;
    private Long snapshotTimeLimit;
    private Long subscriptionEventTime;
    private Boolean updateEligibility;

    public static final class ActivateSubscriptionRequestBuilder {
        private Long accountId;
        private Long activitySizeLimit;
        private Long activityTimeLimit;
        private String deviceId;
        private String deviceModel;
        private Long snapshotTimeLimit;
        private Long subscriptionEventTime;
        private Boolean updateEligibility;

        public static ActivateSubscriptionRequestBuilder anActivateSubscriptionRequest() {
            return new ActivateSubscriptionRequestBuilder();
        }

        public ActivateSubscriptionRequestBuilder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public ActivateSubscriptionRequestBuilder activitySizeLimit(Long l11) {
            this.activitySizeLimit = l11;
            return this;
        }

        public ActivateSubscriptionRequestBuilder activityTimeLimit(Long l11) {
            this.activityTimeLimit = l11;
            return this;
        }

        public ActivateSubscriptionRequest build() {
            ActivateSubscriptionRequest activateSubscriptionRequest = new ActivateSubscriptionRequest();
            activateSubscriptionRequest.setAccountId(this.accountId);
            activateSubscriptionRequest.setDeviceId(this.deviceId);
            activateSubscriptionRequest.setDeviceModel(this.deviceModel);
            activateSubscriptionRequest.setSubscriptionEventTime(this.subscriptionEventTime);
            activateSubscriptionRequest.setSnapshotTimeLimit(this.snapshotTimeLimit);
            activateSubscriptionRequest.setActivityTimeLimit(this.activityTimeLimit);
            activateSubscriptionRequest.setActivitySizeLimit(this.activitySizeLimit);
            activateSubscriptionRequest.setUpdateEligibility(this.updateEligibility);
            return activateSubscriptionRequest;
        }

        public ActivateSubscriptionRequestBuilder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public ActivateSubscriptionRequestBuilder deviceModel(String str) {
            this.deviceModel = str;
            return this;
        }

        public ActivateSubscriptionRequestBuilder snapshotTimeLimit(Long l11) {
            this.snapshotTimeLimit = l11;
            return this;
        }

        public ActivateSubscriptionRequestBuilder subscriptionEventTime(Long l11) {
            this.subscriptionEventTime = l11;
            return this;
        }

        public ActivateSubscriptionRequestBuilder updateEligibility(Boolean bool) {
            this.updateEligibility = bool;
            return this;
        }

        private ActivateSubscriptionRequestBuilder() {
        }
    }

    public static ActivateSubscriptionRequestBuilder builder() {
        return new ActivateSubscriptionRequestBuilder();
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
        return "activateSubscription";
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
