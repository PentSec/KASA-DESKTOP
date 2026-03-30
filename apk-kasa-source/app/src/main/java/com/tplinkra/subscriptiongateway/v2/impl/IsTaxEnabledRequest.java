package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class IsTaxEnabledRequest extends SubscriptionGatewayRequest {
    private String country;

    public String getCountry() {
        return this.country;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.isTaxEnabled;
    }

    public void setCountry(String str) {
        this.country = str;
    }
}
