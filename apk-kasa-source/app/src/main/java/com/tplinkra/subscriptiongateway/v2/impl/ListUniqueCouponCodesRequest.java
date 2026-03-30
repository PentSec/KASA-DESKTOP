package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class ListUniqueCouponCodesRequest extends SubscriptionGatewayListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.listUniqueCouponCodes;
    }
}
