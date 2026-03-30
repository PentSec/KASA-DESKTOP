package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;

/* JADX INFO: loaded from: classes7.dex */
public class SGWListPlanAddOnsRequest extends ListingRequest {
    private String planId;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGatewayV3.listPlanAddOns;
    }

    public String getPlanId() {
        return this.planId;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }
}
