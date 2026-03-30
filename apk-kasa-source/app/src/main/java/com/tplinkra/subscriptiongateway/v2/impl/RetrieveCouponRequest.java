package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveCouponRequest extends SubscriptionGatewayRequest {
    private String couponCode;

    public String getCouponCode() {
        return this.couponCode;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.retrieveCoupon;
    }

    public void setCouponCode(String str) {
        this.couponCode = str;
    }
}
