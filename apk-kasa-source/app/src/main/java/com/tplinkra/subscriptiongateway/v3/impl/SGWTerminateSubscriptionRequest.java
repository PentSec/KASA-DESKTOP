package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWRefundType;

/* JADX INFO: loaded from: classes7.dex */
public class SGWTerminateSubscriptionRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73636id;
    private SGWRefundType refundType;

    public String getId() {
        return this.f73636id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "terminateSubscription";
    }

    public SGWRefundType getRefundType() {
        return this.refundType;
    }

    public void setId(String str) {
        this.f73636id = str;
    }

    public void setRefundType(SGWRefundType sGWRefundType) {
        this.refundType = sGWRefundType;
    }
}
