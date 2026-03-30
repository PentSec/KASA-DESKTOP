package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrievePlanRequest extends SubscriptionGatewayRequest {
    private Boolean forceRefresh;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73609id;

    public Boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public String getId() {
        return this.f73609id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrievePlan";
    }

    public void setForceRefresh(Boolean bool) {
        this.forceRefresh = bool;
    }

    public void setId(String str) {
        this.f73609id = str;
    }
}
