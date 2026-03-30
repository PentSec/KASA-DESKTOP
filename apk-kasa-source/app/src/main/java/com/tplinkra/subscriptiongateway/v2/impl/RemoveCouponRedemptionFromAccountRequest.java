package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveCouponRedemptionFromAccountRequest extends SubscriptionGatewayRequest {
    private Long accountId;
    private String couponCode;
    private String redemptionId;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getCouponCode() {
        return this.couponCode;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.removeCouponRedemptionFromAccount;
    }

    public String getRedemptionId() {
        return this.redemptionId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setCouponCode(String str) {
        this.couponCode = str;
    }

    public void setRedemptionId(String str) {
        this.redemptionId = str;
    }
}
