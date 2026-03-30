package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveSubscriptionRequest extends SubscriptionGatewayRequest {
    private Long accountId;
    private String deviceId;
    private Boolean expandPlan;
    private Boolean forceRefresh;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73611id;
    private Boolean realtime;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public Boolean getExpandPlan() {
        return this.expandPlan;
    }

    public Boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public String getId() {
        return this.f73611id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveSubscription";
    }

    public Boolean getRealtime() {
        return this.realtime;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setExpandPlan(Boolean bool) {
        this.expandPlan = bool;
    }

    public void setForceRefresh(Boolean bool) {
        this.forceRefresh = bool;
    }

    public void setId(String str) {
        this.f73611id = str;
    }

    public void setRealtime(Boolean bool) {
        this.realtime = bool;
    }
}
