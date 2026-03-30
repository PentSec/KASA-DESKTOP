package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class DeletePlanRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73600id;

    public String getId() {
        return this.f73600id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deletePlan";
    }

    public void setId(String str) {
        this.f73600id = str;
    }
}
